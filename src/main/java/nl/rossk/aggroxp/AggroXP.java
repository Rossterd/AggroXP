package nl.rossk.aggroxp;

import org.bukkit.Bukkit;
import org.bukkit.entity.PigZombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class AggroXP extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }


    @EventHandler
    public void onMobKill(EntityDeathEvent e) {
        if (e.getEntity() instanceof PigZombie pigZombie) {
            if(pigZombie.isAngry() && e.getDroppedExp() == 0) {
                e.setDroppedExp(pigZombie.getPossibleExperienceReward());
            }
        }
    }
}
