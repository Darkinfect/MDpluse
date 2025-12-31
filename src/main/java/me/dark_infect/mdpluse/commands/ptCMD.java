package me.dark_infect.mdpluse.commands;


import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class ptCMD implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (!(commandSender instanceof Player)) {
            commandSender.sendMessage("§cТолько для игроков!");
            return true;
        }

        Player player = (Player) commandSender;

        if (strings.length == 0) {
            player.sendMessage("§eИспользование: §6/pt <команда>");
            return true;
        }

        String commandss = String.join(" ", strings);

        ItemStack item = new ItemStack(Material.BLAZE_ROD);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName("§6Магический жезл");
        meta.setLore(Arrays.asList(
                "§7ПКМ - активировать",
                "§8Команда: " + commandss
        ));

        item.setItemMeta(meta);
        player.getInventory().addItem(item);

        player.sendMessage("§aВы получили предмет! Нажмите ПКМ, чтобы выполнить: §e" + commandss);
        return true;
    }
}
