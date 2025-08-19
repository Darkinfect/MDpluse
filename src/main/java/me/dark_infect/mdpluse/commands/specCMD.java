package me.dark_infect.mdpluse.commands;

import me.dark_infect.mdpluse.utils.Chat;
import me.dark_infect.mdpluse.utils.PermissionController;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wolf;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class specCMD implements CommandExecutor {
    private static specCMD instance;
    private final Map<UUID, Location> savedLocations = new HashMap<>();
    public static specCMD getInstance(){
        if(instance == null){
            instance = new specCMD();
            return instance;
        }
        return instance;
    }
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (!(commandSender instanceof Player) || !(commandSender.hasPermission("md.spec"))) {
            Chat.sendmessage(commandSender, "Ты не можешь использовать эту команду");
            return true;
        }
        Player player = (Player) commandSender;
        if(strings.length != 0) {
            try {
                player = Bukkit.getPlayer(strings[1]);
            }catch (Exception e){

            }
        }
        World world = player.getWorld();
        Location loc = player.getLocation();
        UUID uuid = player.getUniqueId();
        if (strings.length >= 1 && strings[0].equals("off") && Bukkit.getPlayer(strings[1]) != null) {
            DeactivateSpec(player,world,uuid,loc);
        }

        if (player.getGameMode().equals(GameMode.SURVIVAL) || player.getGameMode().equals(GameMode.CREATIVE)) {
           ActivateSpec(player,world,uuid,loc);
        } else if (player.getGameMode() == GameMode.SPECTATOR) {
            DeactivateSpec(player,world,uuid,loc);
        }
        return true;
    }
    private void ActivateSpec(Player player, World world, UUID uuid, Location loc){
        savedLocations.put(uuid, player.getLocation());
        world.spawnParticle(Particle.PORTAL, loc, 100, 0.5, 1, 0.5, 0.1);
        world.spawnParticle(Particle.LARGE_SMOKE, loc, 60, 0.3, 0.8, 0.3, 0.05);
        player.playSound(loc, Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.2f);
        player.playSound(loc, Sound.ENTITY_PHANTOM_AMBIENT, 0.5f, 0.8f);
        player.setGameMode(GameMode.SPECTATOR);
        PermissionController.getInstance().addPermission(player.getUniqueId(),"minecraft.command.teleport");
        player.sendMessage("§bВы вошли в режим наблюдателя.");
    }
    private void DeactivateSpec(Player player, World world,UUID uuid, Location loc){
        Location returnLocation = savedLocations.remove(uuid);
        if (returnLocation != null) {
            player.teleport(returnLocation);
            world.spawnParticle(Particle.FLASH, loc, 1);
            world.spawnParticle(Particle.TOTEM_OF_UNDYING, loc, 30, 0.5, 1, 0.5);
            player.playSound(loc, Sound.ITEM_TOTEM_USE, 1f, 1f);
            player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 20, 1, false, false));
            player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 200, 1, false, false));
            player.setGameMode(GameMode.SURVIVAL);
            PermissionController.getInstance().removePermission(player.getUniqueId(),"minecraft.command.teleport");
            player.sendMessage("§aВы вышли из режима наблюдателя и возвращены на исходную позицию.");
        } else {
            player.sendMessage("§cНе найдена сохранённая позиция!");
        }
    }
}
