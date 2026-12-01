package com.faefeather.cottagekitchen.block.entity;

import com.faefeather.cottagekitchen.screen.CounterScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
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

public class CounterBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(15, ItemStack.EMPTY);
  private static final List<Integer> INPUT_SLOTS = new ArrayList<>();

  protected final PropertyDelegate propertyDelegate;

  public CounterBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.COUNTER_BLOCK_ENTITY, pos, state);
    for(int i = 0; i < 15; i++) {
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
        return 15;
      }
    };
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.literal("Kitchen Counter");
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Nullable
  @Override
  public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new CounterScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
  }
}
