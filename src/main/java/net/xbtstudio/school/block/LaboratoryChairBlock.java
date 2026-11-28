package net.xbtstudio.school.block;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class LaboratoryChairBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

	// Mark of a chair seat entity
	public static final String SEAT_TAG = "xbt_chair_seat";
	// Owner chair position stored on the seat itself
	private static final String KEY_X = "xbtChairX";
	private static final String KEY_Y = "xbtChairY";
	private static final String KEY_Z = "xbtChairZ";
	// Game time when the seat became empty, -1 while occupied
	private static final String KEY_EMPTY_AT = "xbtChairEmptyAt";

	// Optional extra sink, 0.0 = exactly on the collision shape top (1 pixel = 0.0625)
	private static final double SEAT_SINK = 0.0D;
	// Passenger offset of a small armor stand: 0.9875 * 0.75
	private static final double RIDE_OFFSET = 0.7406D;
	// 200 ticks = 10 seconds
	private static final int EMPTY_TIMEOUT = 200;
	// Cleanup check interval in ticks
	private static final int CHECK_INTERVAL = 20;

	public LaboratoryChairBlock() {
		super(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.STONE).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return switch (state.getValue(FACING)) {
			default -> Shapes.or(box(12.25, 0, 11.25, 13.75, 12, 12.75), box(2.25, 0, 11.25, 3.75, 12, 12.75), box(12.25, 0, 4.35, 13.75, 12, 5.85), box(2.25, 0, 4.35, 3.75, 12, 5.85), box(1, 12, 3.5, 15, 13, 13.5), box(2.5, 8, 5.75, 3.5, 9, 11.25),
					box(12.5, 8, 5.75, 13.5, 9, 11.25), box(3.75, 8, 11.75, 12.25, 9, 12.5), box(3.75, 8, 4.75, 12.25, 9, 5.5));
			case NORTH -> Shapes.or(box(2.25, 0, 3.25, 3.75, 12, 4.75), box(12.25, 0, 3.25, 13.75, 12, 4.75), box(2.25, 0, 10.15, 3.75, 12, 11.65), box(12.25, 0, 10.15, 13.75, 12, 11.65), box(1, 12, 2.5, 15, 13, 12.5),
					box(12.5, 8, 4.75, 13.5, 9, 10.25), box(2.5, 8, 4.75, 3.5, 9, 10.25), box(3.75, 8, 3.5, 12.25, 9, 4.25), box(3.75, 8, 10.5, 12.25, 9, 11.25));
			case EAST -> Shapes.or(box(11.25, 0, 2.25, 12.75, 12, 3.75), box(11.25, 0, 12.25, 12.75, 12, 13.75), box(4.35, 0, 2.25, 5.85, 12, 3.75), box(4.35, 0, 12.25, 5.85, 12, 13.75), box(3.5, 12, 1, 13.5, 13, 15),
					box(5.75, 8, 12.5, 11.25, 9, 13.5), box(5.75, 8, 2.5, 11.25, 9, 3.5), box(11.75, 8, 3.75, 12.5, 9, 12.25), box(4.75, 8, 3.75, 5.5, 9, 12.25));
			case WEST -> Shapes.or(box(3.25, 0, 12.25, 4.75, 12, 13.75), box(3.25, 0, 2.25, 4.75, 12, 3.75), box(10.15, 0, 12.25, 11.65, 12, 13.75), box(10.15, 0, 2.25, 11.65, 12, 3.75), box(2.5, 12, 1, 12.5, 13, 15),
					box(4.75, 8, 2.5, 10.25, 9, 3.5), box(4.75, 8, 12.5, 10.25, 9, 13.5), box(3.5, 8, 3.75, 4.25, 9, 12.25), box(10.5, 8, 3.75, 11.25, 9, 12.25));
		};
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	// ===================== SITTING =====================

	@Override
	public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
		if (level.isClientSide) {
			return InteractionResult.SUCCESS;
		}
		// Do not sit while sneaking, riding or holding any item
		if (player.isShiftKeyDown() || player.isPassenger()

				|| !player.getMainHandItem().isEmpty() || !player.getOffhandItem().isEmpty()) {
			return InteractionResult.PASS;
		}

		ArmorStand existing = this.findSeat(level, pos);

		// Someone already sits here: do not spawn a second seat
		if (existing != null && !existing.getPassengers().isEmpty()) {
			return InteractionResult.CONSUME;
		}

		// Empty seat still inside its 10 second window: reuse it
		if (existing != null) {
			level.scheduleTick(pos, this, CHECK_INTERVAL);
			player.startRiding(existing, true);
			return InteractionResult.CONSUME;
		}

		this.sit(level, pos, state, player);
		return InteractionResult.CONSUME;
	}

	private void sit(Level level, BlockPos pos, BlockState state, Player player) {
		// The box with the largest horizontal area is the seat surface,
		// legs and stretchers are much narrower so they never win
		double[] seatBox = new double[] { 0.0D, 0.5D, 0.5D, 0.5D }; // area, centerX, centerZ, topY
		this.getShape(state, level, pos, CollisionContext.empty()).forAllBoxes((x1, y1, z1, x2, y2, z2) -> {
			double area = (x2 - x1) * (z2 - z1);
			if (area > seatBox[0]) {
				seatBox[0] = area;
				seatBox[1] = (x1 + x2) / 2.0D;
				seatBox[2] = (z1 + z2) / 2.0D;
				seatBox[3] = y2;
			}
		});

		// Shape coordinates are already in 0..1 space, add them to the block position
		double centerX = pos.getX() + seatBox[1];
		double centerZ = pos.getZ() + seatBox[2];
		// Seat surface = top of the seat box minus the optional sink
		double surfaceY = pos.getY() + seatBox[3] - SEAT_SINK;

		// Stand position = seat surface minus the passenger riding offset
		ArmorStand seat = new ArmorStand(level, centerX, surfaceY - RIDE_OFFSET, centerZ);

		// Configure the stand through NBT, the setters are not accessible here
		CompoundTag tag = seat.saveWithoutId(new CompoundTag());
		tag.putBoolean("Invisible", true);
		tag.putBoolean("NoGravity", true);
		tag.putBoolean("Silent", true);
		tag.putBoolean("Invulnerable", true);
		tag.putBoolean("Small", true);
		tag.putBoolean("NoBasePlate", true);
		tag.putBoolean("ShowArms", false);
		tag.putInt("DisabledSlots", 2039552);
		seat.load(tag);

		// Facing keeps the sitting pose aligned with the model
		Direction facing = state.getValue(FACING);
		seat.setYRot(facing.toYRot());
		seat.addTag(SEAT_TAG);

		// The seat remembers which chair it belongs to: persistent identity
		CompoundTag data = seat.getPersistentData();
		data.putInt(KEY_X, pos.getX());
		data.putInt(KEY_Y, pos.getY());
		data.putInt(KEY_Z, pos.getZ());
		data.putLong(KEY_EMPTY_AT, -1L);

		level.addFreshEntity(seat);
		player.startRiding(seat, true);

		level.scheduleTick(pos, this, CHECK_INTERVAL);
	}

	// Returns the seat entity owned by this exact chair position, null if none.
	// When duplicates exist, the occupied one is kept and the others are dropped.
	private ArmorStand findSeat(Level level, BlockPos pos) {
		List<ArmorStand> seats = new ArrayList<>(level.getEntitiesOfClass(ArmorStand.class,
				new AABB(pos).inflate(2.0D), e -> e.getTags().contains(SEAT_TAG)));

		ArmorStand result = null;
		for (ArmorStand seat : seats) {
			CompoundTag data = seat.getPersistentData();
			// Only the seat that stored this exact chair position belongs here
			if (data.getInt(KEY_X) != pos.getX()

					|| data.getInt(KEY_Y) != pos.getY()
					|| data.getInt(KEY_Z) != pos.getZ()) {
				continue;
			}
			if (result == null) {
				result = seat;
				continue;
			}
			if (result.getPassengers().isEmpty() && !seat.getPassengers().isEmpty()) {
				result.discard();
				result = seat;
			} else {
				seat.discard();
			}
		}
		return result != null && result.isAlive() ? result : null;
	}

	// ===================== CLEANUP WATCHER =====================

	@Override
	public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		ArmorStand seat = this.findSeat(level, pos);
		if (seat == null) {
			return;
		}

		CompoundTag data = seat.getPersistentData();
		long now = level.getGameTime();

		// Occupied: cancel the countdown, never remove
		if (!seat.getPassengers().isEmpty()) {
			data.putLong(KEY_EMPTY_AT, -1L);
			level.scheduleTick(pos, this, CHECK_INTERVAL);
			return;
		}

		long emptyAt = data.getLong(KEY_EMPTY_AT);
		if (emptyAt < 0L) {
			// Just left: start the 10 second countdown
			data.putLong(KEY_EMPTY_AT, now);
			level.scheduleTick(pos, this, CHECK_INTERVAL);
		} else if (now - emptyAt >= EMPTY_TIMEOUT) {
			// 10 seconds elapsed after dismount: remove the seat
			seat.discard();
		} else {
			level.scheduleTick(pos, this, CHECK_INTERVAL);
		}
	}

	// ===================== BLOCK REMOVED =====================

	@Override
	public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
		if (!state.is(newState.getBlock()) && !level.isClientSide) {
			// Block destroyed: eject the passenger and remove its own seat only
			ArmorStand seat = this.findSeat(level, pos);
			if (seat != null) {
				seat.ejectPassengers();
				seat.discard();
			}
		}
		super.onRemove(state, level, pos, newState, isMoving);
	}
}