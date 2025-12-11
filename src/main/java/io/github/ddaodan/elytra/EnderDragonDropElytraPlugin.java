package io.github.ddaodan.elytra;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class EnderDragonDropElytraPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("EnderDragonDropElytra 已启用。末影龙死亡将给予击杀者鞘翅。");
    }

    @Override
    public void onDisable() {
        getLogger().info("EnderDragonDropElytra 已停用。");
    }

    // 统一在 EntityDeathEvent 中处理：直接给予击杀者，避免找不到掉落物
    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        if (event.getEntity().getType() == EntityType.ENDER_DRAGON || event.getEntity() instanceof EnderDragon) {
            EnderDragon dragon = (EnderDragon) event.getEntity();
            Player killer = event.getEntity().getKiller();
            if (killer != null) {
                killer.getInventory().addItem(new ItemStack(Material.ELYTRA, 1));
                killer.sendMessage("你击杀了末影龙，获得了一对鞘翅！");
            } else {
                // 没有击杀者时兜底：指令龙用事件掉落，自然龙使用世界掉落（避免虚空问题可按需再优化）
                if (dragon.getDragonBattle() != null) {
                    dragon.getWorld().dropItemNaturally(dragon.getLocation(), new ItemStack(Material.ELYTRA, 1));
                } else {
                    event.getDrops().add(new ItemStack(Material.ELYTRA, 1));
                }
            }
        }
    }
}