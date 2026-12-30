package li.cil.oc.common.tileentity;

import li.cil.oc.api.network.Environment;
import li.cil.oc.api.network.Node;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public abstract class TileEntityBase extends BlockEntity implements Environment {
    protected TileEntityBase(BlockPos pos, BlockState state) {
        super(null, pos, state); // TODO: Pass BlockEntityType after registration
    }

    @Override
    public abstract Node node();

    @Override
    public void onConnect(Node node) {}

    @Override
    public void onDisconnect(Node node) {}

    @Override
    public void onMessage(li.cil.oc.api.network.Message message) {}

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        if (node() != null) {
            node().save(tag);
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (node() != null) {
            node().load(tag);
        }
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        if (node() != null) {
            node().remove();
        }
    }
}
