package me.dark_infect.mdpluse.commands;

import me.dark_infect.mdpluse.utils.Chat;
import me.dark_infect.mdpluse.utils.PermissionController;

import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class specCMD implements CommandExecutor {
    private static specCMD instance;
    private final Map<UUID, Location> savedLocations = new HashMap<>();

    public static specCMD getInstance() {
        if (instance == null) {
            instance = new specCMD();
        }
        return instance;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command,
                             @NotNull String s, @NotNull String[] strings) {
        if (!(commandSender instanceof Player player) || !(commandSender.hasPermission("md.spec"))) {
            Chat.sendmessage(commandSender, "Ты не можешь использовать эту команду");
            return true;
        }


        if (player.getGameMode() == GameMode.SPECTATOR) {
            DeactivateSpec(player);
        } else {
            ActivateSpec(player);
        }

        return true;
    }

    private void ActivateSpec(Player player) {
        UUID uuid = player.getUniqueId();
        World world = player.getWorld();
        Location loc = player.getLocation();

        savedLocations.put(uuid, loc.clone());

        // Исправленные вызовы spawnParticle
        world.spawnParticle(Particle.PORTAL, loc, 100, 0.5, 1, 0.5, 0.1);
        world.spawnParticle(Particle.LARGE_SMOKE, loc, 60, 0.3, 0.8, 0.3, 0.05);

        player.playSound(loc, Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.2f);
        player.playSound(loc, Sound.ENTITY_PHANTOM_AMBIENT, 0.5f, 0.8f);
        player.setGameMode(GameMode.SPECTATOR);

        PermissionController.getInstance().addPermission(player.getUniqueId(), "minecraft.command.teleport");
        player.sendMessage("§bВы вошли в режим наблюдателя.");
    }

    private void DeactivateSpec(Player player) {
        UUID uuid = player.getUniqueId();
        World world = player.getWorld();
        Location loc = player.getLocation();

        Location returnLocation = savedLocations.remove(uuid);

        if (returnLocation != null) {
            player.teleport(returnLocation);

            world.spawnParticle(Particle.ELECTRIC_SPARK, loc, 10, 0.5, 0.5, 0.5, 0);

            // Вариант 2: Использовать GLOW (безопасно, не требует Color)
            world.spawnParticle(Particle.GLOW, loc, 15, 0.5, 1, 0.5, 0);

            // Вариант 3: Использовать EXPLOSION для эффекта вспышки
            world.spawnParticle(Particle.EXPLOSION, loc, 1, 0, 0, 0, 0);

            // 3. Безопасная частица TOTEM_OF_UNDYING
            world.spawnParticle(Particle.TOTEM_OF_UNDYING, loc, 30, 0.5, 1, 0.5, 0);

            // 4. Звук
            player.playSound(loc, Sound.ITEM_TOTEM_USE, 1f, 1f);

            // 5. Эффекты (исправлено для 1.21+)
            player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS,
                    40, 0, false, false, false));
            player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION,
                    200, 0, false, false, false));

            // 6. Возвращаем режим выживания
            player.setGameMode(GameMode.SURVIVAL);
            PermissionController.getInstance().removePermission(player.getUniqueId(),
                    "minecraft.command.teleport");
            player.sendMessage("§aВы вышли из режима наблюдателя и возвращены на исходную позицию.");
        } else {
            Location fallbackLoc = loc;
            if (loc.getY() < world.getMinHeight()) {
                fallbackLoc = world.getSpawnLocation();
            }
            player.teleport(fallbackLoc);
            player.setGameMode(GameMode.SURVIVAL);
            PermissionController.getInstance().removePermission(player.getUniqueId(),
                    "minecraft.command.teleport");
            player.sendMessage("§aВы вышли из режима наблюдателя.");
        }
    }
}