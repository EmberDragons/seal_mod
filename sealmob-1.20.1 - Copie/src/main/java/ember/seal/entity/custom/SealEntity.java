package ember.seal.entity.custom;

import ember.seal.entity.ModEnties;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import ember.seal.entity.custom.MoveOnLandGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.util.EnumSet;
import java.util.Random;

public class SealEntity extends WaterCreatureEntity {
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public int timeElapsed = 0;
    private int jumpCoolDown = 0;
    private int airTime = 0;
    private int breathTime = 0;
    private static final int BREATH_INTERVAL = 600;

    public Vector3f size = new Vector3f(1.6F, 1.6F, 1.6F);

    public SealEntity(EntityType<? extends WaterCreatureEntity> entityType, World world) {
        super(entityType, world);
    }

    private void setUpAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = this.random.nextInt(40) + 80;
            this.idleAnimationState.start(this.age);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    protected void updateLimbs(float posDelta) {
        float f= this.getPose() == EntityPose.STANDING ? Math.min(posDelta*6.0F, 1.0F) : 0.0F;
        this.limbAnimator.updateLimbs(f, 0.2f);
    }



    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new BreatheAirGoal(this));
        this.goalSelector.add(1, new EscapeDangerGoal(this, 2.0d));
        this.goalSelector.add(2, new TemptGoal(this, 0.2d, Ingredient.ofItems(Items.SALMON), false));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(4, new SwimAroundGoal(this, 1.2d, 10));

        this.goalSelector.add(5, new PaddleGoal(this));
    }


    @Override
    public void tick() {
        super.tick();
        timeElapsed++;
        HandleJump();
        HandleAirBreathing();

        //anim
        if(this.getWorld().isClient()) {
            setUpAnimationStates();
        }
    }

    private void HandleJump() {
        if (jumpCoolDown > 0) {
            jumpCoolDown--;
        }
        if (this.isSubmergedInWater() && jumpCoolDown <= 0 && this.random.nextInt(300) == 0) {
            dolphinJump();
            jumpCoolDown = 80;
        }
        if (!this.isOnGround() && !this.isSubmergedInWater()) {
            airTime++;
            if (airTime == 10) {
                this.playSound(SoundEvents.ENTITY_BOAT_PADDLE_WATER, 1.0F, 1.0F);
            }
            else {
                airTime = 0;
            }
        }
    }

    private void dolphinJump() {
        Vec3d velocity = this.getVelocity();
        Vec3d lookDirection = this.getRotationVec(1.0F);
        this.setVelocity(
            velocity.x + lookDirection.x * 0.3d,
            0.9d + this.random.nextDouble()*0.3d,
            velocity.z + lookDirection.z * 0.3d
        );
        this.velocityModified = true;
        this.playSound(SoundEvents.ENTITY_FROG_LONG_JUMP, 1.0F, 1.0F);
    }

    public static DefaultAttributeContainer.Builder createSealAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.7)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 10)
                .add(EntityAttributes.GENERIC_ARMOR, 0.8F);
    }


    private void HandleAirBreathing() {
        breathTime++;
        if (this.isSubmergedInWater() && breathTime >= BREATH_INTERVAL) {
            BlockPos surfacePos = this.getBlockPos();
            while (surfacePos.getY() <= this.getWorld().getTopY() &&
                this.getWorld().getFluidState(surfacePos).isIn(FluidTags.WATER)) {
                surfacePos = surfacePos.up();
            }
            if (surfacePos.getY() > this.getY()) {
                this.getNavigation().startMovingTo(surfacePos.getX(), surfacePos.getY(), surfacePos.getZ(), 1.80F);
            }
            breathTime = 0;
        }
        if (!this.isSubmergedInWater()) {
            breathTime = Math.max(0, breathTime-2);
        }
    }


    @Override
    public boolean shouldSwimInFluids() {
        return true;
    }

    public static boolean canSpawn(EntityType<? extends WaterCreatureEntity> type, WorldAccess world,
                                   net.minecraft.entity.SpawnReason spawnReason, BlockPos pos, Random random) {
        if (!world.getFluidState(pos).isIn(FluidTags.WATER)) {
            return false;
        }
        int waterDepth = 0;
        BlockPos.Mutable mutablePos = new BlockPos.Mutable(pos.getX(), pos.getY(), pos.getZ());
        for (int y = 0; y < 8; y++) {
            mutablePos.setY(pos.getY() - y);
            if (world.getFluidState(mutablePos).isIn(FluidTags.WATER)) {
                waterDepth++;
            } else {
                break;
            }
        }
        return waterDepth >= 4 && (world.getBiome(pos).isIn(BiomeTags.IS_OCEAN) ||
                world.getBiome(pos).isIn(BiomeTags.IS_RIVER));
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE;
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_AXOLOTL_DEATH;
    }
}