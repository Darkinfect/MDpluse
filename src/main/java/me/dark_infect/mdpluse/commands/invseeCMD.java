package me.dark_infect.mdpluse.commands;

import me.dark_infect.mdpluse.utils.Chat;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class invseeCMD implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (!(commandSender instanceof Player)) {
            Chat.sendmessage(commandSender,"Ты не можешь использовать команду.");
            return true;
        }
        if(strings.length == 0){
            Chat.sendmessage(commandSender,"Нет аргументов.");
            return true;
        }
        Player target = Bukkit.getPlayer(strings[0]);
        if(target == null){
            Chat.sendmessage(commandSender, "Игрок не найден");
            return true;
        }
        Player player = (Player) commandSender;
        if(strings.length > 1) {
            if (strings[1].equalsIgnoreCase("ec")) {
                player.openInventory(target.getEnderChest());
                return true;
            }
        }
        player.openInventory(target.getInventory());
        return true;
    }
}
