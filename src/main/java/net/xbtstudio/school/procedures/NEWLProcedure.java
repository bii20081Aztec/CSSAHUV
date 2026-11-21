package net.xbtstudio.school.procedures;

import net.minecraftforge.fml.ModList;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

public class NEWLProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (ModList.get().isLoaded("citymod")) {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u4F60\u5B89\u88C5\u4E86\u6211\u7684\u57CE\u5E02\u6A21\u7EC4\uFF0C\u53EF\u4EE5\u4F53\u9A8C\u5230\u6700\u5B8C\u7F8E\u7684\u6F14\u793A\u5EFA\u7B51 "), false);
			if (world instanceof ServerLevel _serverworld) {
				StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("school", "dtmba"));
				if (template != null) {
					template.placeInWorld(_serverworld, BlockPos.containing(x, y, z), BlockPos.containing(x, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
				}
			}
		} else {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u4F60\u672A\u5B89\u88C5\u6211\u7684\u57CE\u5E02\u6A21\u7EC4\uFF0C\u53EF\u80FD\u6F14\u793A\u5EFA\u7B51\u6709\u9057\u6F0F"), false);
			if (world instanceof ServerLevel _serverworld) {
				StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("school", "dtmb"));
				if (template != null) {
					template.placeInWorld(_serverworld, BlockPos.containing(x, y, z), BlockPos.containing(x, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
				}
			}
		}
	}
}
