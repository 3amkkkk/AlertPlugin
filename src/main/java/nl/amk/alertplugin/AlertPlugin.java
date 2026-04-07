package nl.amk.alertplugin;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class AlertPlugin extends JavaPlugin {


    @Override
    public void onEnable() {
        getCommand("alert").setExecutor(this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!sender.hasPermission("alert.use")) {
            sender.sendMessage(ChatColor.RED + "Geen toestemming.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Gebruik: /alert <bericht>");
            return true;
        }

        String message = String.join(" ", args);
        String formatted = ChatColor.GOLD + "[ALERT] " + ChatColor.RED + message;

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendMessage(formatted);
        }

        Bukkit.getConsoleSender().sendMessage(formatted);

        return true;
    }

}
