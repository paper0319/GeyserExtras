package dev.letsgoaway.geyserextras.velocity;

import com.velocitypowered.api.command.RawCommand;
import com.velocitypowered.api.proxy.Player;
import dev.letsgoaway.geyserextras.core.ExtrasPlayer;
import dev.letsgoaway.geyserextras.core.commands.CommandExecutor;

import static dev.letsgoaway.geyserextras.core.GeyserExtras.SERVER;

public class VelocityCommandHandler implements RawCommand {
    @Override
    public void execute(Invocation invocation) {
        if (invocation.source() instanceof Player player) {
            String command = "/" + invocation.alias() + " " + invocation.arguments();

            ExtrasPlayer bedrockPlayer = ExtrasPlayer.get(player.getUniqueId());
            SERVER.debug("Command '" + command + "' from " + player.getUniqueId()
                    + " -> ExtrasPlayer " + (bedrockPlayer != null ? "found" : "NOT FOUND (running as Java player)"));
            if (bedrockPlayer != null) {
                CommandExecutor.runFromInput(bedrockPlayer, command);
            } else {
                CommandExecutor.runFromInput(player.getUniqueId(), command);
            }
        } else {
            SERVER.debug("Command from non-player source ignored: " + invocation.alias());
        }
    }
}
