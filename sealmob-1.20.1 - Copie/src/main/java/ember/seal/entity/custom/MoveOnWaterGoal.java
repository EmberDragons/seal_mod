package ember.seal.entity.custom;


import com.mojang.datafixers.types.templates.Tag;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class MoveOnWaterGoal extends Goal {
    private final PathAwareEntity mob;

    private final double minTime = 4000;
    private final double maxTime = 18000;

    public MoveOnWaterGoal(SealEntity seal) {
        this.mob = seal;
    }

    @Override
    public boolean canStart() {
        return this.mob.isOnGround();
    }

    @Override
    public void start() {
        BlockPos blockPos = null;

        for (BlockPos blockPos2 : BlockPos.iterate(
                MathHelper.floor(this.mob.getX() - 20.0),
                MathHelper.floor(this.mob.getY() - 20.0),
                MathHelper.floor(this.mob.getZ() - 20.0),
                MathHelper.floor(this.mob.getX() + 20.0),
                this.mob.getBlockY(),
                MathHelper.floor(this.mob.getZ() + 20.0)
        )) {
            if (this.mob.getWorld().getFluidState(blockPos2).isIn(FluidTags.WATER)) {
                blockPos = blockPos2;
                break;
            }
        }

        if (blockPos != null) {
            this.mob.getMoveControl().moveTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), 1.0);
        }
    }
}