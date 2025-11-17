package com.faefeather.cottagekitchen.block.entity;

import com.faefeather.cottagekitchen.screen.FridgeScreenHandler;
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

import java.util.ArrayList;
import java.util.List;

public class FridgeBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(54, ItemStack.EMPTY);
  private static final List<Integer> INPUT_SLOTS = new ArrayList<>();

  protected final PropertyDelegate propertyDelegate;

  public FridgeBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.FRIDGE_BLOCK_ENTITY, pos, state);
    for(int i = 0; i < 54; i++) {
      INPUT_SLOTS.add(i, 0);
    }
    this.propertyDelegate = new PropertyDelegate() {
      @Override
      public int get(int index) {
        return INPUT_SLOTS.get(index);
      }

      @Override
      public void set(int index, int value) {
        INPUT_SLOTS.set(index, value);
      }

      @Override
      public int size() {
        return 54;
      }
    };
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("block.cottagekitchen.fridge");
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Nullable
  @Override
  public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new FridgeScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }
}
