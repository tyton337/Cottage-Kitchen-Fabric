package com.fae_feather.cottage_kitchen.block.entity;

import com.fae_feather.cottage_kitchen.block.custom.StoveBlock;
import com.fae_feather.cottage_kitchen.screen.StoveScreenHandler;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.AbstractCookingRecipe;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.SmeltingRecipe;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class StoveBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(9, ItemStack.EMPTY);

  public static final int LANES = 4;
  public static final int FUEL_SLOT = 4;
  public static final int OUTPUT_OFFSET = 5;
  private static final int COOK_TIME_MULTIPLIER = 2;
  private static final int[] ALL_SLOTS = {0, 1, 2, 3, 4, 5, 6, 7, 8};

  private final int[] progress = new int[LANES];
  private final Item[] lastInput = new Item[LANES];
  private final int[] maxProgress = {400, 400, 400, 400};
  private int burnTime = 0;
  private int fuelTime = 0;

  private final Object2IntOpenHashMap<Identifier> recipesUsed = new Object2IntOpenHashMap<>();

  private final List<RecipeManager.MatchGetter<Inventory, SmeltingRecipe>> recipeCheckers =
      List.of(newRecipeChecker(), newRecipeChecker(), newRecipeChecker(), newRecipeChecker());
  private final SimpleInventory recipeInput = new SimpleInventory(1);

  private static RecipeManager.MatchGetter<Inventory, SmeltingRecipe> newRecipeChecker() {
    return RecipeManager.createCachedMatchGetter(RecipeType.SMELTING);
  }

  protected final PropertyDelegate propertyDelegate = new PropertyDelegate() {
    @Override
    public int get(int index) {
      if (index < 4) return progress[index];
      if (index < 8) return maxProgress[index - 4];
      if (index == 8) return burnTime;
      if (index == 9) return fuelTime;
      return 0;
    }

    @Override
    public void set(int index, int value) {
      if (index < 4) progress[index] = value;
      else if (index < 8) maxProgress[index - 4] = value;
      else if (index == 8) burnTime = value;
      else if (index == 9) fuelTime = value;
    }

    @Override
    public int size() {
      return 10;
    }
  };

  public StoveBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.STOVE_BLOCK_ENTITY, pos, state);
  }

  private boolean hasProgress() {
    for (int p : progress) {
      if (p > 0) return true;
    }
    return false;
  }

  public static void tick(World world, BlockPos pos, BlockState state, StoveBlockEntity be) {
    if (be.burnTime <= 0 && be.inventory.get(FUEL_SLOT).isEmpty() && !be.hasProgress()) {
      if (state.get(StoveBlock.LIT)) {
        state = state.with(StoveBlock.LIT, false);
        world.setBlockState(pos, state, Block.NOTIFY_ALL);
        markDirty(world, pos, state);
      }
      return;
    }

    boolean dirty = false;

    if (be.burnTime > 0) {
      be.burnTime--;
      dirty = true;
    }

    SmeltingRecipe[] recipes = new SmeltingRecipe[LANES];
    ItemStack[] results = new ItemStack[LANES];
    int[] cookTimes = new int[LANES];
    boolean anyCanCook = false;

    for (int i = 0; i < LANES; i++) {
      results[i] = ItemStack.EMPTY;
      ItemStack input = be.inventory.get(i);
      if (!input.isEmpty()) {
        Item item = input.getItem();
        if (be.lastInput[i] != null && be.lastInput[i] != item && be.progress[i] > 0) {
          be.progress[i] = 0;
          dirty = true;
        }
        be.lastInput[i] = item;
      }
      if (input.isEmpty() || !input.isFood()) continue;

      be.recipeInput.setStack(0, input);
      Optional<SmeltingRecipe> match = be.recipeCheckers.get(i).getFirstMatch(be.recipeInput, world);
      if (match.isEmpty()) continue;

      ItemStack result = match.get().getOutput(world.getRegistryManager());
      if (result.isEmpty() || !canAcceptOutput(be.inventory.get(OUTPUT_OFFSET + i), result)) continue;

      recipes[i] = match.get();
      results[i] = result;
      cookTimes[i] = match.get().getCookTime() * COOK_TIME_MULTIPLIER;
      anyCanCook = true;
    }

    ItemStack fuel = be.inventory.get(FUEL_SLOT);
    if (be.burnTime <= 0 && anyCanCook && !fuel.isEmpty()) {
      int value = getFuelTime(fuel);
      if (value > 0) {
        be.burnTime = value;
        be.fuelTime = value;
        Item item = fuel.getItem();
        fuel.decrement(1);
        if (fuel.isEmpty()) {
          Item remainder = item.getRecipeRemainder();
          be.inventory.set(FUEL_SLOT, remainder == null ? ItemStack.EMPTY : new ItemStack(remainder));
        }
        dirty = true;
      }
    }

    boolean burning = be.burnTime > 0;
    for (int i = 0; i < LANES; i++) {
      if (burning && recipes[i] != null) {
        be.maxProgress[i] = cookTimes[i];
        be.progress[i]++;
        dirty = true;
        if (be.progress[i] >= cookTimes[i]) {
          be.progress[i] = 0;
          ItemStack out = be.inventory.get(OUTPUT_OFFSET + i);
          if (out.isEmpty()) {
            be.inventory.set(OUTPUT_OFFSET + i, results[i].copy());
          } else {
            out.increment(results[i].getCount());
          }
          be.inventory.get(i).decrement(1);
          be.recipesUsed.addTo(recipes[i].getId(), 1);
        }
      } else if (be.progress[i] > 0) {
        be.progress[i] = Math.max(0, be.progress[i] - 2);
        dirty = true;
      }
    }

    if (state.get(StoveBlock.LIT) != burning) {
      state = state.with(StoveBlock.LIT, burning);
      world.setBlockState(pos, state, Block.NOTIFY_ALL);
      dirty = true;
    }

    if (dirty) markDirty(world, pos, state);
  }

  private static boolean canAcceptOutput(ItemStack current, ItemStack result) {
    if (current.isEmpty()) return true;
    if (!ItemStack.canCombine(current, result)) return false;
    return current.getCount() + result.getCount() <= current.getMaxCount();
  }

  private static int getFuelTime(ItemStack stack) {
    if (stack.isEmpty()) return 0;
    Integer time = FuelRegistry.INSTANCE.get(stack.getItem());
    return time == null ? 0 : time;
  }

  public void dropExperienceForRecipesUsed(ServerPlayerEntity player) {
    dropExperience(player.getServerWorld(), player.getPos());
  }

  public void dropExperience(ServerWorld world, Vec3d pos) {
    for (Object2IntMap.Entry<Identifier> entry : recipesUsed.object2IntEntrySet()) {
      world.getRecipeManager().get(entry.getKey()).ifPresent(recipe -> {
        if (recipe instanceof AbstractCookingRecipe cooking) {
          float total = entry.getIntValue() * cooking.getExperience();
          int amount = MathHelper.floor(total);
          float fraction = MathHelper.fractionalPart(total);
          if (fraction != 0.0f && Math.random() < fraction) amount++;
          ExperienceOrbEntity.spawn(world, pos, amount);
        }
      });
    }
    recipesUsed.clear();
  }

  @Override
  public boolean isValid(int slot, ItemStack stack) {
    if (slot < LANES) return stack.isFood() && isCookable(stack);
    if (slot == FUEL_SLOT) return getFuelTime(stack) > 0;
    return false;
  }

  // Server-side cache of "does this item have a smelting recipe". Hoppers call isValid every tick while
  // they are blocked, so an uncached lookup would scan every smelting recipe repeatedly. The cache is
  // tied to the RecipeManager instance, which is replaced on /reload and on world load.
  private static final Object2BooleanOpenHashMap<Item> COOKABLE_CACHE = new Object2BooleanOpenHashMap<>();
  private static final SimpleInventory COOKABLE_PROBE = new SimpleInventory(1);
  @Nullable
  private static RecipeManager cookableCacheOwner;

  private boolean isCookable(ItemStack stack) {
    if (world == null) return true;
    RecipeManager recipes = world.getRecipeManager();
    if (world.isClient) {
      return recipes.getFirstMatch(RecipeType.SMELTING, new SimpleInventory(stack), world).isPresent();
    }

    if (cookableCacheOwner != recipes) {
      COOKABLE_CACHE.clear();
      cookableCacheOwner = recipes;
    }
    Item item = stack.getItem();
    if (COOKABLE_CACHE.containsKey(item)) return COOKABLE_CACHE.getBoolean(item);

    COOKABLE_PROBE.setStack(0, stack);
    boolean cookable = recipes.getFirstMatch(RecipeType.SMELTING, COOKABLE_PROBE, world).isPresent();
    COOKABLE_PROBE.setStack(0, ItemStack.EMPTY);
    COOKABLE_CACHE.put(item, cookable);
    return cookable;
  }

  @Override
  public int[] getAvailableSlots(Direction side) {
    return ALL_SLOTS;
  }

  @Override
  public boolean canInsert(int slot, ItemStack stack, @Nullable Direction side) {
    return isValid(slot, stack);
  }

  @Override
  public boolean canExtract(int slot, ItemStack stack, Direction side) {
    return slot >= OUTPUT_OFFSET || (slot == FUEL_SLOT && stack.isOf(Items.BUCKET));
  }

  @Override
  public boolean canPlayerUse(PlayerEntity player) {
    return Inventory.canPlayerUse(this, player);
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("container.cottage_kitchen.kitchen_stove");
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    for (int i = 0; i < LANES; i++) nbt.putInt("stove.progress" + i, progress[i]);
    nbt.putInt("stove.burnTime", burnTime);
    nbt.putInt("stove.fuelTime", fuelTime);
    NbtCompound used = new NbtCompound();
    recipesUsed.forEach((id, count) -> used.putInt(id.toString(), count));
    nbt.put("stove.recipesUsed", used);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    Inventories.readNbt(nbt, inventory);
    for (int i = 0; i < LANES; i++) progress[i] = nbt.getInt("stove.progress" + i);
    burnTime = nbt.getInt("stove.burnTime");
    fuelTime = nbt.getInt("stove.fuelTime");
    recipesUsed.clear();
    NbtCompound used = nbt.getCompound("stove.recipesUsed");
    for (String key : used.getKeys()) {
      recipesUsed.put(new Identifier(key), used.getInt(key));
    }
  }

  @Nullable
  @Override
  public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new StoveScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }
}