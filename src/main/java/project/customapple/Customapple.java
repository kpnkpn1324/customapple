package project.customapple;


import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Material;

public class Customapple extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerConsume(PlayerItemConsumeEvent event) {
        if (event.getItem().getType() == Material.GOLDEN_APPLE) {
            Player player = event.getPlayer();

            // 1틱 후 기존 효과 제거하고 2초 재생 효과 추가
            Bukkit.getScheduler().runTaskLater(this, () -> {
                player.removePotionEffect(PotionEffectType.REGENERATION);

                player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 40, 0));
            }, 1L);
        }
    }
}



