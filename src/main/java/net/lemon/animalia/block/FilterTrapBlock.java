//package net.lemon.animalia.block;
//
//import net.lemon.animalia.block.entities.FilterTrapBlockEntity;
//import net.lemon.animalia.registry.ModBlockEntities;
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.Direction;
//import net.minecraft.server.level.ServerPlayer;
//import net.minecraft.world.InteractionHand;
//import net.minecraft.world.InteractionResult;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.context.BlockPlaceContext;
//import net.minecraft.world.level.BlockGetter;
//import net.minecraft.world.level.Explosion;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.LevelAccessor;
//import net.minecraft.world.level.block.BaseEntityBlock;
//import net.minecraft.world.level.block.Block;
//import net.minecraft.world.level.block.RenderShape;
//import net.minecraft.world.level.block.SimpleWaterloggedBlock;
//import net.minecraft.world.level.block.entity.BlockEntity;
//import net.minecraft.world.level.block.entity.BlockEntityTicker;
//import net.minecraft.world.level.block.entity.BlockEntityType;
//import net.minecraft.world.level.block.state.BlockState;
//import net.minecraft.world.level.block.state.StateDefinition;
//import net.minecraft.world.level.block.state.properties.BlockStateProperties;
//import net.minecraft.world.level.block.state.properties.BooleanProperty;
//import net.minecraft.world.level.material.FluidState;
//import net.minecraft.world.level.material.Fluids;
//import net.minecraft.world.phys.BlockHitResult;
//import net.minecraft.world.phys.shapes.CollisionContext;
//import net.minecraft.world.phys.shapes.VoxelShape;
//import net.minecraftforge.network.NetworkHooks;
//import org.jetbrains.annotations.Nullable;
//
//import java.util.logging.Filter;
//
//public class FilterTrapBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {
//    public static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 9, 15);
//    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
//    public FilterTrapBlock(Properties props) {
//        super(props);
//        this.registerDefaultState(this.stateDefinition.any().setValue(WATERLOGGED, false));
//    }
//
//    @Override
//    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
//        builder.add(WATERLOGGED);
//    }
//
//    @Override
//    public BlockState getStateForPlacement(BlockPlaceContext context) {
//        FluidState fluid = context.getLevel().getFluidState(context.getClickedPos());
//
//        return this.defaultBlockState()
//                .setValue(WATERLOGGED, fluid.getType() == Fluids.WATER);
//    }
//
//    @Override
//    public FluidState getFluidState(BlockState state) {
//        return state.getValue(WATERLOGGED)
//                ? Fluids.WATER.getSource(false)
//                : super.getFluidState(state);
//    }
//
//    @Override
//    public BlockState updateShape(
//            BlockState state,
//            Direction direction,
//            BlockState neighborState,
//            LevelAccessor level,
//            BlockPos pos,
//            BlockPos neighborPos
//    ) {
//        if(state.getValue(WATERLOGGED)) {
//            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
//        }
//
//        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
//    }
//
//    @Override
//    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
//        return SHAPE;
//    }
//
//    @Override
//    public RenderShape getRenderShape(BlockState state) {
//        return RenderShape.MODEL;
//    }
//
//    @Override
//    public float getExplosionResistance(BlockState state, BlockGetter level, BlockPos pos, Explosion explosion) {
//        return super.getExplosionResistance(state, level, pos, explosion);
//    }
//
//    @Override
//    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pMovedByPiston) {
//        if (pState.getBlock() != pNewState.getBlock()) {
//            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
//            if (blockEntity instanceof FilterTrapBlockEntity) {
//                ((FilterTrapBlockEntity) blockEntity).drops();
//            }
//        }
//        super.onRemove(pState, pLevel, pPos, pNewState, pMovedByPiston);
//    }
//
//    @Override
//    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
//        if (!pLevel.isClientSide()) {
//            BlockEntity entity = pLevel.getBlockEntity(pPos);
//            if(entity instanceof FilterTrapBlockEntity) {
//                NetworkHooks.openScreen(((ServerPlayer) pPlayer), (FilterTrapBlockEntity) entity, pPos);
//            } else {
//                throw new IllegalStateException("Container Provider is missing");
//            }
//        }
//        return InteractionResult.sidedSuccess(pLevel.isClientSide());
//    }
//
//    @Override
//    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
//        if(pLevel.isClientSide()) {
//            return null;
//        }
//
//        return createTickerHelper(pBlockEntityType, ModBlockEntities.FILTER_TRAP_BE.get(),
//                (level1, pos, state1, blockEntity) -> blockEntity.tick(level1, pos, state1));
//    }
//
//    @Override
//    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
//        return new FilterTrapBlockEntity(pos, state);
//    }
//
//}
