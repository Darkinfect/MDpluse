package me.dark_infect.mdpluse.listeners;

import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class banwordsListener implements Listener {
    private static final List<String> BanWords = List.of("пидор","педик","пидр","пдр","пипидастр","pidr","pidor","pedik","pidoras","3,14door","негр"
            ,"черноснежка","negr","nigga","черныш","узкоглазый","желтокожий","хач","чурка","жид","хохол","москаль","петух","черножопый", "нига", "нигер",
            "черномазый","глиномес","укроп","кацап","русня","куколд","kukold","cuckold","девственник","инцел","целка","simp","симп","пизда","натурал",
            "фемка","фашист","фашизм","гитлер","свастика","даун","аутист");

    @EventHandler(priority = EventPriority.HIGHEST)
    public void ChatBanWordList(AsyncPlayerChatEvent event){
        Player player = event.getPlayer();
        String originalwithoutcase = event.getMessage();
        String original = event.getMessage().toLowerCase(Locale.ROOT);
        String filtered = filterMessage(original);
        if(originalwithoutcase.equalsIgnoreCase(filtered)){
            event.setMessage(originalwithoutcase);
            return;
        }
        event.setMessage(filtered);
    }
    private String filterMessage(String message) {  
        String result = message;
        for (String word : BanWords) {
            word.toLowerCase(Locale.ROOT);
            Pattern pattern = Pattern.compile("(?i)" + Pattern.quote(word));
            result = pattern.matcher(result).replaceAll("***");
        }
        return result;
    }
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onChangeGM(PlayerGameModeChangeEvent event) {
        if (event.getNewGameMode() == GameMode.SPECTATOR) {
            event.getPlayer().setPlayerListName(ChatColor.RESET + event.getPlayer().getName());
            event.getPlayer().setDisplayName(ChatColor.RESET + event.getPlayer().getName());
        }
    }
}
