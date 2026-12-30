package li.cil.oc.common.block.entity;

import li.cil.oc.api.machine.Machine;
import li.cil.oc.api.machine.MachineHost;
import li.cil.oc.api.network.Node;
import li.cil.oc.common.tileentity.TileEntityBase;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class RobotBlockEntity extends TileEntityBase implements MachineHost {
    private Machine machine;
    private Direction facing = Direction.NORTH;
    private int selectedSlot = 0;

    public RobotBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Nullable
    @Override
    public Node node() {
        if (machine == null) {
            machine = new li.cil.oc.server.machine.MachineImpl(this);
        }
        return machine.node();
    }

    @Override
    public Iterable<?> installedComponents() {
        return java.util.Collections.emptyList();
    }

    @Override
    public void onMachineConnect(Node node) {}

    @Override
    public void onMachineDisconnect(Node node) {}

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("facing", facing.get3DDataValue());
        tag.putInt("selectedSlot", selectedSlot);
        if (machine != null) {
            machine.save(tag);
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        facing = Direction.from3DDataValue(tag.getInt("facing"));
        selectedSlot = tag.getInt("selectedSlot");
        if (machine != null) {
            machine.load(tag);
        }
    }
}
