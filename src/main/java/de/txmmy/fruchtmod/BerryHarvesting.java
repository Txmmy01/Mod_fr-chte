package de.txmmy.fruchtmod;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.BlockHitResult;

public final class BerryHarvesting {
    private BerryHarvesting() {
    }

    public static void initialize() {
        UseBlockCallback.EVENT.register(BerryHarvesting::onUseBlock);
    }

    private static InteractionResult onUseBlock(
            Player player,
            Level level,
            net.minecraft.world.InteractionHand hand,
            BlockHitResult hit
    ) {
        if (player.isSpectator()) {
            return InteractionResult.PASS;
        }

        BlockPos pos = hit.getBlockPos();
        BlockState state = level.getBlockState(pos);
        Item berry = getBerry(state.getBlock());
        if (berry == null || state.getValue(BlockStateProperties.AGE_3) != 3) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            ItemStack harvest = new ItemStack(berry, 1 + level.getRandom().nextInt(2));
            if (!player.getInventory().add(harvest)) {
                level.addFreshEntity(new ItemEntity(level, player.getX(), player.getY(), player.getZ(), harvest));
            }
            level.setBlock(pos, state.setValue(BlockStateProperties.AGE_3, 1), 3);
            level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        return InteractionResult.SUCCESS;
    }

    private static Item getBerry(Block block) {
        if (block == ModBlocks.STRAWBERRY_BUSH) {
            return ModItems.STRAWBERRY;
        }
        if (block == ModBlocks.RASPBERRY_BUSH) {
            return ModItems.RASPBERRY;
        }
        if (block == ModBlocks.BLUEBERRY_BUSH) {
            return ModItems.BLUEBERRY;
        }
        return null;
    }
}
