package thunder.hack.injection;

import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(Scoreboard.class)
public abstract class MixinScoreBoard {
    @Final
    @Shadow
    private Map<String, Team> teamsByPlayer;

    @Inject(method = "removePlayerFromTeam", at = @At("HEAD"), cancellable = true)
    public void removePlayerFromTeamHook(String playerName, Team team, CallbackInfo ci) {
        ci.cancel();
        if (teamsByPlayer.get(playerName) != team) {
            //("Player is either on another team or not on any team. Cannot remove from team '" + team.getName() + "'.");
            return;
        }
        teamsByPlayer.remove(playerName);
        team.getPlayerList().remove(playerName);
    }
}
