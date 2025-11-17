package com.faefeather.cottagekitchen.block.entity;

import com.faefeather.cottagekitchen.screen.StoveScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

public class StoveBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(9, ItemStack.EMPTY);

  private static final int INPUT_SLOT0 = 0;
  private static final int INPUT_SLOT1 = 1;
  private static final int INPUT_SLOT2 = 2;
  private static final int INPUT_SLOT3 = 3;
  private static final int FUEL_SLOT = 4;
  private static final int OUTPUT_SLOT5 = 5;
  private static final int OUTPUT_SLOT6 = 6;
  private static final int OUTPUT_SLOT7 = 7;
  private static final int OUTPUT_SLOT8 = 8;

    protected final PropertyDelegate propertyDelegate;
  private int progress0 = 0;
  private int progress1 = 0;
  private int progress2 = 0;
  private int progress3 = 0;
  private int maxProgress5 = 72;
  private int maxProgress6 = 72;
  private int maxProgress7 = 72;
  private int maxProgress8 = 72;

    public StoveBlockEntity(BlockPos pos, BlockState state) {
      super(ModBlockEntities.STOVE_BLOCK_ENTITY, pos, state);
      this.propertyDelegate = new PropertyDelegate() {
        @Override
        public int get(int index) {
          return switch (index) {
            case 0 -> StoveBlockEntity.this.progress0;
            case 1 -> StoveBlockEntity.this.progress1;
            case 2 -> StoveBlockEntity.this.progress2;
            case 3 -> StoveBlockEntity.this.progress3;
            case 5 -> StoveBlockEntity.this.maxProgress5;
            case 6 -> StoveBlockEntity.this.maxProgress6;
            case 7 -> StoveBlockEntity.this.maxProgress7;
            case 8 -> StoveBlockEntity.this.maxProgress8;
            default -> 0;
          };
        }

        @Override
        public void set(int index, int value) {
          switch (index) {
            case 0 -> StoveBlockEntity.this.progress0 = value;
            case 1 -> StoveBlockEntity.this.progress1 = value;
            case 2 -> StoveBlockEntity.this.progress2 = value;
            case 3 -> StoveBlockEntity.this.progress3 = value;
            case 5 -> StoveBlockEntity.this.maxProgress5 = value;
            case 6 -> StoveBlockEntity.this.maxProgress6 = value;
            case 7 -> StoveBlockEntity.this.maxProgress7 = value;
            case 8 -> StoveBlockEntity.this.maxProgress8 = value;
          }
        }

        @Override
        public int size() {
          return 9;
        }
      };
    }

    @Override
    public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
      buf.writeBlockPos(this.pos);
    }

    @Override
    public Text getDisplayName() {
      return Text.literal("Gem Polishing Station");
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
      return inventory;
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
      super.writeNbt(nbt);
      Inventories.writeNbt(nbt, inventory);
      nbt.putInt("stove.progress0", progress0);
      nbt.putInt("stove.progress1", progress1);
      nbt.putInt("stove.progress2", progress2);
      nbt.putInt("stove.progress3", progress3);
    }

    @Override
    public void readNbt(NbtCompound nbt) {
      super.readNbt(nbt);
      Inventories.readNbt(nbt, inventory);
      progress0 = nbt.getInt("gem_polishing_station.progress0");
      progress1 = nbt.getInt("gem_polishing_station.progress1");
      progress2 = nbt.getInt("gem_polishing_station.progress2");
      progress3 = nbt.getInt("gem_polishing_station.progress3");
    }

    @Nullable
    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
      return new StoveScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
    }
  }
