package thunder.hack.features.cmd.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import thunder.hack.features.cmd.Command;

import static com.mojang.brigadier.Command.SINGLE_SUCCESS;
import static thunder.hack.features.modules.client.ClientSettings.isRu;

public class TreasureCommand extends Command {
    public TreasureCommand() {
        super("gettreasure", "treasure");
    }

    @Override
    public void executeBuild(LiteralArgumentBuilder<CommandSource> builder) {
        builder.executes(context -> {
            ItemStack stack = mc.player.getMainHandStack();
            if (stack.getItem().toString().equals("filled_map")) {
                NbtCompound nbt = stack.getNbt();
                NbtList decorations = nbt == null ? new NbtList() : nbt.getList("Decorations", NbtElement.COMPOUND_TYPE);
                if (decorations.isEmpty()) return SINGLE_SUCCESS;

                NbtCompound decoration = decorations.getCompound(0);
                String result = "x=" + decoration.getDouble("x") + ", z=" + decoration.getDouble("z");
                sendMessage(isRu() ? "Нашел! Координаты: " + result : "Found! Coords: " + result);
            } else sendMessage(isRu() ? "Возьми карту в руки!" : "Take a map into your hand!");

            return SINGLE_SUCCESS;
        });
    }
}
