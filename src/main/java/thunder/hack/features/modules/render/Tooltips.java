package thunder.hack.features.modules.render;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import thunder.hack.features.modules.Module;
import thunder.hack.setting.Setting;

public class Tooltips extends Module {
    public Tooltips() {
        super("Tooltips", Category.MISC);
    }

    public static final Setting<Boolean> middleClickOpen = new Setting<>("MiddleClickOpen", true);
    public static final Setting<Boolean> storage = new Setting<>("Storage", true);
    public static final Setting<Boolean> maps = new Setting<>("Maps", true);
    public final Setting<Boolean> shulkerRegear = new Setting<>("ShulkerRegear", true);
    public final Setting<Boolean> shulkerRegearShiftMode = new Setting<>("RegearShift", true);

    public static boolean hasItems(ItemStack itemStack) {
        NbtCompound blockEntityTag = itemStack.getSubNbt("BlockEntityTag");
        if (blockEntityTag != null && !blockEntityTag.getList("Items", NbtElement.COMPOUND_TYPE).isEmpty())
            return true;

        NbtCompound nbt = itemStack.getNbt();
        return nbt != null && !nbt.getList("Items", NbtElement.COMPOUND_TYPE).isEmpty();
    }
}
