package net.xbtstudio.school.procedures;

import net.xbtstudio.school.SchoolMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class DVBSProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"playsound yin_yue_tai:output master @a");
		{
			int _value = 1;
			BlockPos _pos = BlockPos.containing(x, y, z);
			BlockState _bs = world.getBlockState(_pos);
			if (_bs.getBlock().getStateDefinition().getProperty("blockstate") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
				world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
		} // blockstate animation: 1 -> 2 -> ... -> 48 -> 0, then stop
			// clicking again while playing force-cuts the running chain and restarts from frame 1
		new Object() {
			static final java.util.Map<BlockPos, Integer> RUNNING = new java.util.concurrent.ConcurrentHashMap<>();

			void showFrame(LevelAccessor world, BlockPos pos, net.minecraft.world.level.block.Block block, IntegerProperty prop, int value, Integer token) {
				if (!java.util.Objects.equals(RUNNING.get(pos), token))
					return; // force cut: a newer click owns this position now
				BlockState _animBs = world.getBlockState(pos);
				if (_animBs.getBlock() != block) {
					RUNNING.remove(pos, token);
					return; // block broken or replaced
				}
				if (prop.getPossibleValues().contains(value))
					world.setBlock(pos, _animBs.setValue(prop, value), 3);
				if (value < 48)
					SchoolMod.queueServerWork(40, () -> showFrame(world, pos, block, prop, value + 1, token));
				else if (value == 48)
					SchoolMod.queueServerWork(40, () -> showFrame(world, pos, block, prop, 0, token));
				else
					RUNNING.remove(pos, token); // finished, release the slot
			}

			void start(LevelAccessor world, BlockPos pos) {
				BlockState _animBs = world.getBlockState(pos);
				net.minecraft.world.level.block.Block _animBlock = _animBs.getBlock();
				if (!(_animBlock.getStateDefinition().getProperty("blockstate") instanceof IntegerProperty _animProp))
					return; // no integer blockstate property, nothing to animate
				Integer _token = RUNNING.merge(pos, 1, Integer::sum);
				showFrame(world, pos, _animBlock, _animProp, 1, _token);
			}
		}.start(world, BlockPos.containing(x, y, z));
	}
}
