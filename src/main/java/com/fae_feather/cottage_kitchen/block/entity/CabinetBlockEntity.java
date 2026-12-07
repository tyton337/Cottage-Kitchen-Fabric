package com.fae_feather.cottage_kitchen.block.entity;

import com.fae_feather.cottage_kitchen.screen.CabinetScreenHandler;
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
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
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

public class CabinetBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
  public static final int ROWS = 2;
  public static final int COLUMNS = 3;
  public static final int SIZE = ROWS * COLUMNS;

  private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(SIZE, ItemStack.EMPTY);

  private boolean lockedOpen = false;

  private final ViewerCountManager viewerManager = new ViewerCountManager() {
    @Override
    protected void onContainerOpen(World world, BlockPos pos, BlockState state) {
      setDoorsOpen(true);
    }

    @Override
    protected void onContainerClose(World world, BlockPos pos, BlockState state) {
      if (!lockedOpen) setDoorsOpen(false);
    }

    @Override
    protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount,
                                       int newViewerCount) {
    }

    @Override
    protected boolean isPlayerViewing(PlayerEntity player) {
      return player.currentScreenHandler instanceof CabinetScreenHandler handler && handler.blockEntity == CabinetBlockEntity.this;
    }
  };

  public CabinetBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.CABINET_BLOCK_ENTITY, pos, state);
  }

  @Override
  public void writeScreenOpeningData(ServerPlayerEntity player, PacketByteBuf buf) {
    buf.writeBlockPos(this.pos);
  }

  @Override
  public Text getDisplayName() {
    return Text.translatable("container.cottage_kitchen.kitchen_cabinet");
  }

  private static final double DOOR_ANIMATION_TICKS = 10.0;

  private boolean doorStateKnown = false;
  private double doorFrom;
  private double doorTo;
  private double doorAnimStart;

  public float getDoorProgress(double time, boolean open) {
    double target = open ? 1.0 : 0.0;
    if (!doorStateKnown) {
      doorStateKnown = true;
      doorFrom = target;
      doorTo = target;
      doorAnimStart = time;
    } else if (target != doorTo) {
      doorFrom = doorProgressAt(time);
      doorTo = target;
      doorAnimStart = time;
    }
    return (float) doorProgressAt(time);
  }

  private double doorProgressAt(double time) {
    double t = (time - doorAnimStart) / DOOR_ANIMATION_TICKS;
    if (t >= 1.0) return doorTo;
    if (t <= 0.0) return doorFrom;
    double eased = t * t * (3.0 - 2.0 * t);
    return doorFrom + (doorTo - doorFrom) * eased;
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

  public void toggleDoors() {
    if (world == null || world.isClient || !getCachedState().contains(Properties.OPEN)) return;
    if (getCachedState().get(Properties.OPEN)) {
      lockedOpen = false;
      if (viewerManager.getViewerCount() == 0) setDoorsOpen(false);
    } else {
      lockedOpen = true;
      setDoorsOpen(true);
    }
    markDirty();
  }

  private void setDoorsOpen(boolean open) {
    if (world == null || world.isClient) return;
    BlockState state = getCachedState();
    if (!state.contains(Properties.OPEN) || state.get(Properties.OPEN) == open) return;
    world.setBlockState(pos, state.with(Properties.OPEN, open), Block.NOTIFY_ALL);
    world.playSound(null, pos,
        open ? SoundEvents.BLOCK_WOODEN_DOOR_OPEN : SoundEvents.BLOCK_WOODEN_DOOR_CLOSE,
        SoundCategory.BLOCKS, 0.5f, world.random.nextFloat() * 0.1f + 1.2f);
  }

  @Override
  public DefaultedList<ItemStack> getItems() {
    return inventory;
  }

  @Override
  public boolean canPlayerUse(PlayerEntity player) {
    return Inventory.canPlayerUse(this, player);
  }

  // Clients need the inventory to render shelf items, but sending an update packet on every slot change
  // floods the network during hopper transfers and shift-clicks. Changes are batched instead: the first
  // change schedules a block tick, and the tick sends a single update with the final contents.
  private boolean syncPending = false;

  @Override
  public void markDirty() {
    super.markDirty();
    if (world != null && !world.isClient && !syncPending) {
      syncPending = true;
      world.scheduleBlockTick(pos, getCachedState().getBlock(), 1);
    }
  }

  public void flushSync() {
    if (syncPending && world != null && !world.isClient) {
      syncPending = false;
      world.updateListeners(pos, getCachedState(), getCachedState(), Block.NOTIFY_LISTENERS);
    }
  }

  @Override
  public ItemStack removeStack(int slot) {
    ItemStack result = ImplementedInventory.super.removeStack(slot);
    if (!result.isEmpty()) markDirty();
    return result;
  }

  @Override
  public void clear() {
    ImplementedInventory.super.clear();
    markDirty();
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
  public Packet<ClientPlayPacketListener> toUpdatePacket() {
    return BlockEntityUpdateS2CPacket.create(this);
  }

  @Override
  public NbtCompound toInitialChunkDataNbt() {
    return createNbt();
  }

  @Nullable
  @Override
  public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
    return new CabinetScreenHandler(syncId, playerInventory, this);
  }
}
