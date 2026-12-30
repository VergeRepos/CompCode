package li.cil.oc.common.block.entity;

import li.cil.oc.api.network.Node;
import li.cil.oc.common.tileentity.TileEntityBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class CaseBlockEntity extends TileEntityBase {
    public CaseBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Nullable
    @Override
    public Node node() {
        return null; // TODO: Implement machine node after network system
    }
}
