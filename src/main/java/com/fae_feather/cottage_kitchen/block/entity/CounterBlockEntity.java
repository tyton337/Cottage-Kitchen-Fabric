package com.fae_feather.cottage_kitchen.block.entity;

import com.fae_feather.cottage_kitchen.screen.CounterScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ViewerCountManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;


public class CounterBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  public static final int SIZE = 15;

  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(SIZE, ItemStack.EMPTY);

  private boolean lockedOpen = false;

  private final ViewerCountManager viewerManager = new ViewerCountManager() {
    @Override
    protected void onContainerOpen(World world, BlockPos pos, BlockState state) {
      setDrawerOpen(true);
    }

    @Override
    protected void onContainerClose(World world, BlockPos pos, BlockState state) {
      if (!lockedOpen) setDrawerOpen(false);
    }

    @Override
    protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount,
                                       int newViewerCount) {
    }

    @Override
    protected boolean isPlayerViewing(PlayerEntity player) {
      return player.currentScreenHandler instanceof CounterScreenHandler handler && handler.blockEntity == CounterBlockEntity.this;
    }
  };

  public CounterBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.COUNTER_BLOCK_ENTITY, pos, state);
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("container.cottage_kitchen.kitchen_counter");
  }

  private static final double DRAWER_ANIMATION_TICKS = 10.0;

  private boolean drawerStateKnown = false;
  private double drawerFrom;
  private double drawerTo;
  private double drawerAnimStart;

  public float getDrawerProgress(double time, boolean open) {
    double target = open ? 1.0 : 0.0;
    if (!drawerStateKnown) {
      drawerStateKnown = true;
      drawerFrom = target;
      drawerTo = target;
      drawerAnimStart = time;
    } else if (target != drawerTo) {
      drawerFrom = drawerProgressAt(time);
      drawerTo = target;
      drawerAnimStart = time;
    }
    return (float) drawerProgressAt(time);
  }

  private double drawerProgressAt(double time) {
    double t = (time - drawerAnimStart) / DRAWER_ANIMATION_TICKS;
    if (t >= 1.0) return drawerTo;
    if (t <= 0.0) return drawerFrom;
    double eased = t * t * (3.0 - 2.0 * t);
    return drawerFrom + (drawerTo - drawerFrom) * eased;
  }

  @Override
  public void onOpen(PlayerEntity player) {
    if (world != null && !world.isClient && !isRemoved() && !player.isSpectator()) {
      viewerManager.openContainer(player, world, pos, getCachedState());
    }
  }

  @Override
  public void onClose(PlayerEntity player) {
    if (world != null && !world.isClient && !isRemoved() && !player.isSpectator()) {
      viewerManager.closeContainer(player, world, pos, getCachedState());
    }
  }

  public void tick() {
    if (world != null && !isRemoved()) {
      viewerManager.updateViewerCount(world, pos, getCachedState());
    }
  }

  public void toggleDrawer() {
    if (world == null || world.isClient || !getCachedState().contains(Properties.OPEN)) return;
    if (getCachedState().get(Properties.OPEN)) {
      lockedOpen = false;
      if (viewerManager.getViewerCount() == 0) setDrawerOpen(false);
    } else {
      lockedOpen = true;
      setDrawerOpen(true);
    }
    markDirty();
  }

  private void setDrawerOpen(boolean open) {
    if (world == null || world.isClient) return;
    BlockState state = getCachedState();
    if (!state.contains(Properties.OPEN) || state.get(Properties.OPEN) == open) return;
    world.setBlockState(pos, state.with(Properties.OPEN, open), Block.NOTIFY_ALL);
    world.playSound(null, pos,
        open ? SoundEvents.BLOCK_BARREL_OPEN : SoundEvents.BLOCK_BARREL_CLOSE,
        SoundCategory.BLOCKS, 0.5f, world.random.nextFloat() * 0.1f + 0.9f);
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  public boolean canPlayerUse(PlayerEntity player) {
    return Inventory.canPlayerUse(this, player);
  }

  @Override
  protected void writeNbt(NbtCompound nbt) {
    super.writeNbt(nbt);
    Inventories.writeNbt(nbt, inventory);
    nbt.putBoolean("LockedOpen", lockedOpen);
  }

  @Override
  public void readNbt(NbtCompound nbt) {
    super.readNbt(nbt);
    inventory.replaceAll(ignored -> ItemStack.EMPTY);
    Inventories.readNbt(nbt, inventory);
    lockedOpen = nbt.getBoolean("LockedOpen");
  }

  @Nullable
  @Override
  public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new CounterScreenHandler(syncId, playerInventory, this);
  }
}
