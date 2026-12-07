package com.fae_feather.cottage_kitchen.screen;

import com.fae_feather.cottage_kitchen.block.entity.StoveBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import org.jetbrains.annotations.Nullable;

public class StoveScreenHandler extends ScreenHandler {
  private static final int TOP = 12;

  private final Inventory inventory;
  private final PropertyDelegate propertyDelegate;
  @Nullable
  public final StoveBlockEntity blockEntity;

  public StoveScreenHandler(int syncId, PlayerInventory inventory, PacketByteBuf buf) {
    this(syncId, inventory,
        inventory.player.getWorld().getBlockEntity(buf.readBlockPos()) instanceof StoveBlockEntity be ? be : null,
        new ArrayPropertyDelegate(10));
  }

  // blockEntity may be null on the client if it hasn't loaded yet; slots then show an empty placeholder.
  public StoveScreenHandler(int syncId, PlayerInventory playerInventory,
                            @Nullable StoveBlockEntity blockEntity, PropertyDelegate delegate) {
    super(ModScreenHandlers.STOVE_SCREEN_HANDLER, syncId);
    this.blockEntity = blockEntity;
    this.inventory = blockEntity != null ? blockEntity : new SimpleInventory(9);
    checkSize(inventory, 9);
    inventory.onOpen(playerInventory.player);
    this.propertyDelegate = delegate;

    // Inputs
    this.addSlot(new InputSlot(inventory, 0, 34, 6 + TOP));
    this.addSlot(new InputSlot(inventory, 1, 54, 6 + TOP));
    this.addSlot(new InputSlot(inventory, 2, 34, 26 + TOP));
    this.addSlot(new InputSlot(inventory, 3, 54, 26 + TOP));
    // Fuel
    this.addSlot(new InputSlot(inventory, 4, 44, 63 + TOP));
    // Outputs
    this.addSlot(new OutputSlot(inventory, blockEntity, 5, 108, 25 + TOP));
    this.addSlot(new OutputSlot(inventory, blockEntity, 6, 128, 25 + TOP));
    this.addSlot(new OutputSlot(inventory, blockEntity, 7, 108, 45 + TOP));
    this.addSlot(new OutputSlot(inventory, blockEntity, 8, 128, 45 + TOP));

    addPlayerInventory(playerInventory);
    addPlayerHotbar(playerInventory);
    addProperties(delegate);
  }

  private static class InputSlot extends Slot {
    private final Inventory inv;

    InputSlot(Inventory inv, int index, int x, int y) {
      super(inv, index, x, y);
      this.inv = inv;
    }

    @Override
    public boolean canInsert(ItemStack stack) {
      return inv.isValid(getIndex(), stack);
    }
  }

  private static class OutputSlot extends Slot {
    @Nullable
    private final StoveBlockEntity stove;

    OutputSlot(Inventory inventory, @Nullable StoveBlockEntity stove, int index, int x, int y) {
      super(inventory, index, x, y);
      this.stove = stove;
    }

    @Override
    public boolean canInsert(ItemStack stack) {
      return false;
    }

    @Override
    public void onTakeItem(PlayerEntity player, ItemStack stack) {
      if (stove != null && player instanceof ServerPlayerEntity serverPlayer) {
        stove.dropExperienceForRecipesUsed(serverPlayer);
      }
      super.onTakeItem(player, stack);
    }
  }

  public boolean isCrafting() {
    for (int i = 0; i < 4; i++) {
      if (propertyDelegate.get(i) > 0) return true;
    }
    return false;
  }

  public int getScaledProgress() {
    int arrowSize = 22;
    int best = 0;
    for (int i = 0; i < 4; i++) {
      int progress = propertyDelegate.get(i);
      int max = propertyDelegate.get(4 + i);
      if (progress > 0 && max > 0) {
        best = Math.max(best, progress * arrowSize / max);
      }
    }
    return best;
  }

  public boolean isBurning() {
    return propertyDelegate.get(8) > 0;
  }

  public int getScaledFuelProgress() {
    int fuelTime = propertyDelegate.get(9);
    if (fuelTime == 0) fuelTime = 200;
    return propertyDelegate.get(8) * 13 / fuelTime;
  }

  @Override
  public ItemStack quickMove(PlayerEntity player, int invSlot) {
    ItemStack newStack = ItemStack.EMPTY;
    Slot slot = this.slots.get(invSlot);
    if (slot != null && slot.hasStack()) {
      ItemStack originalStack = slot.getStack();
      newStack = originalStack.copy();
      if (invSlot < this.inventory.size()) {
        if (!this.insertItem(originalStack, this.inventory.size(), this.slots.size(), true)) {
          return ItemStack.EMPTY;
        }
      } else if (!this.insertItem(originalStack, 0, 5, false)) {
        return ItemStack.EMPTY;
      }

      if (originalStack.isEmpty()) {
        slot.setStack(ItemStack.EMPTY);
      } else {
        slot.markDirty();
      }

      if (originalStack.getCount() == newStack.getCount()) {
        return ItemStack.EMPTY;
      }
      slot.onTakeItem(player, originalStack);
    }
    return newStack;
  }

  @Override
  public boolean canUse(PlayerEntity player) {
    return this.inventory.canPlayerUse(player);
  }

  private void addPlayerInventory(PlayerInventory playerInventory) {
    for (int i = 0; i < 3; ++i)
      for (int l = 0; l < 9; ++l)
        this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + TOP + i * 18));
  }

  private void addPlayerHotbar(PlayerInventory playerInventory) {
    for (int i = 0; i < 9; ++i)
      this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142 + TOP));
  }
}