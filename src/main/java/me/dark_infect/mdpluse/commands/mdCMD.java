package me.dark_infect.mdpluse.commands;

import me.dark_infect.mdpluse.utils.Chat;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.LightningStrike;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class mdCMD implements CommandExecutor {
    private static Player target;
    private static String action;
    private static int duration;
    private static List<String> information;
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if(strings.length == 0) return false;
        if(commandSender instanceof ConsoleCommandSender){
            return true;
        }else if(commandSender instanceof Player){
            try {
                target = Bukkit.getPlayer(strings[0]);
            }catch (Exception e){
                Chat.sendmessage(commandSender,"Игрок не найден(или вообще что-то другое)");
            }
            if(strings[1].equalsIgnoreCase("info")){
                collectInformation();
                information.forEach(message->{
                    Chat.sendmessage(commandSender,message);
                });
                return true;
            }else if(strings[1].equalsIgnoreCase("summon")){
                if(strings[2].equalsIgnoreCase("thunder")){
                    target.getWorld().spawn(target.getLocation(), LightningStrike.class);
                    return true;
                }
            }
        }else{
            Chat.sendmessage(commandSender,"Ты не можешь воспользоваться командой");
            return true;
        }
        return false;
    }
    private static void collectInformation(){
        information.add(Chat.buildmessage("Player"+ target.getName() +":"));
        information.add(Chat.buildmessage( "IP-adress: " + target.getAddress()));
        information.add(Chat.buildmessage("Location on the Server:" + target.getLocation().toString()));
    }
}
