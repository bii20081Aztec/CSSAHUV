
package net.xbtstudio.school.block;

import org.checkerframework.checker.units.qual.s;

import net.xbtstudio.school.procedures.DVBSProcedure;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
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
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class TVWWBlock extends Block {
	public static final IntegerProperty BLOCKSTATE = IntegerProperty.create("blockstate", 0, 48);
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

	public TVWWBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(1f, 10f).lightLevel(s -> (new Object() {
			public int getLightLevel() {
				if (s.getValue(BLOCKSTATE) == 1)
					return 8;
				if (s.getValue(BLOCKSTATE) == 2)
					return 8;
				if (s.getValue(BLOCKSTATE) == 3)
					return 8;
				if (s.getValue(BLOCKSTATE) == 4)
					return 8;
				if (s.getValue(BLOCKSTATE) == 5)
					return 8;
				if (s.getValue(BLOCKSTATE) == 6)
					return 8;
				if (s.getValue(BLOCKSTATE) == 7)
					return 8;
				if (s.getValue(BLOCKSTATE) == 8)
					return 8;
				if (s.getValue(BLOCKSTATE) == 9)
					return 8;
				if (s.getValue(BLOCKSTATE) == 10)
					return 8;
				if (s.getValue(BLOCKSTATE) == 11)
					return 8;
				if (s.getValue(BLOCKSTATE) == 12)
					return 8;
				if (s.getValue(BLOCKSTATE) == 13)
					return 8;
				if (s.getValue(BLOCKSTATE) == 14)
					return 8;
				if (s.getValue(BLOCKSTATE) == 15)
					return 8;
				if (s.getValue(BLOCKSTATE) == 16)
					return 8;
				if (s.getValue(BLOCKSTATE) == 17)
					return 8;
				if (s.getValue(BLOCKSTATE) == 18)
					return 8;
				if (s.getValue(BLOCKSTATE) == 19)
					return 8;
				if (s.getValue(BLOCKSTATE) == 20)
					return 8;
				if (s.getValue(BLOCKSTATE) == 21)
					return 8;
				if (s.getValue(BLOCKSTATE) == 22)
					return 8;
				if (s.getValue(BLOCKSTATE) == 23)
					return 8;
				if (s.getValue(BLOCKSTATE) == 24)
					return 8;
				if (s.getValue(BLOCKSTATE) == 25)
					return 8;
				if (s.getValue(BLOCKSTATE) == 26)
					return 8;
				if (s.getValue(BLOCKSTATE) == 27)
					return 8;
				if (s.getValue(BLOCKSTATE) == 28)
					return 8;
				if (s.getValue(BLOCKSTATE) == 29)
					return 8;
				if (s.getValue(BLOCKSTATE) == 30)
					return 8;
				if (s.getValue(BLOCKSTATE) == 31)
					return 8;
				if (s.getValue(BLOCKSTATE) == 32)
					return 8;
				if (s.getValue(BLOCKSTATE) == 33)
					return 8;
				if (s.getValue(BLOCKSTATE) == 34)
					return 8;
				if (s.getValue(BLOCKSTATE) == 35)
					return 8;
				if (s.getValue(BLOCKSTATE) == 36)
					return 8;
				if (s.getValue(BLOCKSTATE) == 37)
					return 8;
				if (s.getValue(BLOCKSTATE) == 38)
					return 8;
				if (s.getValue(BLOCKSTATE) == 39)
					return 8;
				if (s.getValue(BLOCKSTATE) == 40)
					return 8;
				if (s.getValue(BLOCKSTATE) == 41)
					return 8;
				if (s.getValue(BLOCKSTATE) == 42)
					return 8;
				if (s.getValue(BLOCKSTATE) == 43)
					return 8;
				if (s.getValue(BLOCKSTATE) == 44)
					return 8;
				if (s.getValue(BLOCKSTATE) == 45)
					return 8;
				if (s.getValue(BLOCKSTATE) == 46)
					return 8;
				if (s.getValue(BLOCKSTATE) == 47)
					return 8;
				if (s.getValue(BLOCKSTATE) == 48)
					return 8;
				return 8;
			}
		}.getLightLevel())).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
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
			default -> Shapes.or(box(-16, 2, 14, 32, 28, 15), box(-16, 1, 14, 32, 2, 15), box(-9, 6, 15, 26, 22, 16), box(-12.5, 0.75, 14, -11.5, 1, 16));
			case NORTH -> Shapes.or(box(-16, 2, 1, 32, 28, 2), box(-16, 1, 1, 32, 2, 2), box(-10, 6, 0, 25, 22, 1), box(27.5, 0.75, 0, 28.5, 1, 2));
			case EAST -> Shapes.or(box(14, 2, -16, 15, 28, 32), box(14, 1, -16, 15, 2, 32), box(15, 6, -10, 16, 22, 25), box(14, 0.75, 27.5, 16, 1, 28.5));
			case WEST -> Shapes.or(box(1, 2, -16, 2, 28, 32), box(1, 1, -16, 2, 2, 32), box(0, 6, -9, 1, 22, 26), box(0, 0.75, -12.5, 2, 1, -11.5));
		};
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING, BLOCKSTATE);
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

	@Override
	public InteractionResult use(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
		super.use(blockstate, world, pos, entity, hand, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		double hitX = hit.getLocation().x;
		double hitY = hit.getLocation().y;
		double hitZ = hit.getLocation().z;
		Direction direction = hit.getDirection();
		DVBSProcedure.execute(world, x, y, z);
		return InteractionResult.SUCCESS;
	}
}
