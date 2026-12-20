package com.serilum.bottledair.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;
import java.util.List;

public class Util {
	public static List<Item> firetypeitems = Arrays.asList(Items.CAMPFIRE, Items.SOUL_CAMPFIRE, Items.FIRE_CHARGE, Items.LAVA_BUCKET, Items.MAGMA_BLOCK);

	public static boolean isBottleFillingWithWater(Level level, Player player) {
		Vec3 eyePosition = player.getEyePosition();
		Vec3 reachPosition = eyePosition.add(player.getLookAngle().scale(player.blockInteractionRange()));

		BlockHitResult hitResult = level.clip(new ClipContext(eyePosition, reachPosition, ClipContext.Block.OUTLINE, ClipContext.Fluid.SOURCE_ONLY, player));
		if (hitResult.getType() != HitResult.Type.BLOCK) {
			return false;
		}

		BlockPos hitPos = hitResult.getBlockPos();
		if (!level.mayInteract(player, hitPos)) {
			return false;
		}

		return level.getFluidState(hitPos).isSourceOfType(Fluids.WATER);
	}
}
