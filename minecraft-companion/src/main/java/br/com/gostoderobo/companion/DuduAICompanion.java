package br.com.gostoderobo.companion;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wolf;
import org.bukkit.plugin.java.JavaPlugin;

public final class DuduAICompanion extends JavaPlugin {
    private static final String COMPANION_NAME = ChatColor.AQUA + "Dudu" + ChatColor.WHITE + " • Companheiro";

    @Override
    public void onEnable() {
        getLogger().info("Dudu AI Companion ativado. Modo leal: ligado.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Este comando só pode ser usado dentro do jogo.");
            return true;
        }
        if (!player.hasPermission("duducompanion.use")) {
            player.sendMessage(ChatColor.RED + "Você não tem permissão para usar o companheiro.");
            return true;
        }
        if (args.length != 1) {
            help(player);
            return true;
        }

        String action = args[0].toLowerCase();
        switch (action) {
            case "summon" -> summon(player);
            case "come" -> setFollowing(player, false);
            case "stay" -> setFollowing(player, true);
            case "dismiss" -> dismiss(player);
            case "status" -> status(player);
            default -> help(player);
        }
        return true;
    }

    private void summon(Player player) {
        Wolf existing = findCompanion(player);
        if (existing != null) {
            existing.setSitting(false);
            player.sendMessage(ChatColor.AQUA + "Dudu já está com você!");
            return;
        }

        Location spawnAt = player.getLocation().clone().add(1, 0, 1);
        Wolf wolf = player.getWorld().spawn(spawnAt, Wolf.class, created -> {
            created.setAdult();
            created.setTamed(true);
            created.setOwner(player);
            created.setSitting(false);
            created.setCustomName(COMPANION_NAME);
            created.setCustomNameVisible(true);
            created.setCollarColor(org.bukkit.DyeColor.LIGHT_BLUE);
            created.setCanPickupItems(false);
        });
        player.sendMessage(ChatColor.GREEN + "Dudu apareceu! Ele é seu companheiro leal.");
        player.sendMessage(ChatColor.GRAY + "Use /dudu stay para ele esperar e /dudu come para voltar a seguir.");
    }

    private void setFollowing(Player player, boolean stay) {
        Wolf wolf = findCompanion(player);
        if (wolf == null) {
            player.sendMessage(ChatColor.YELLOW + "Você ainda não chamou o Dudu. Use /dudu summon.");
            return;
        }
        wolf.setSitting(stay);
        player.sendMessage(stay
                ? ChatColor.YELLOW + "Dudu vai esperar aqui."
                : ChatColor.GREEN + "Dudu voltou a acompanhar você.");
    }

    private void dismiss(Player player) {
        Wolf wolf = findCompanion(player);
        if (wolf == null) {
            player.sendMessage(ChatColor.YELLOW + "Não encontrei seu companheiro por perto.");
            return;
        }
        wolf.remove();
        player.sendMessage(ChatColor.GRAY + "Dudu foi dispensado. Você pode chamá-lo novamente com /dudu summon.");
    }

    private void status(Player player) {
        Wolf wolf = findCompanion(player);
        if (wolf == null) {
            player.sendMessage(ChatColor.YELLOW + "Dudu não está por perto. Use /dudu summon.");
            return;
        }
        player.sendMessage(ChatColor.AQUA + "Dudu está " +
                (wolf.isSitting() ? "esperando." : "ativo e acompanhando você."));
    }

    private Wolf findCompanion(Player owner) {
        List<Entity> nearby = owner.getNearbyEntities(48, 32, 48);
        return nearby.stream()
                .filter(entity -> entity instanceof Wolf)
                .map(entity -> (Wolf) entity)
                .filter(Wolf::isTamed)
                .filter(wolf -> wolf.getOwner() != null)
                .filter(wolf -> owner.getUniqueId().equals(wolf.getOwner().getUniqueId()))
                .filter(wolf -> COMPANION_NAME.equals(wolf.getCustomName()))
                .min(Comparator.comparingDouble(wolf -> wolf.getLocation().distanceSquared(owner.getLocation())))
                .orElse(null);
    }

    private void help(Player player) {
        player.sendMessage(ChatColor.AQUA + "Comandos do Dudu AI Companion:");
        player.sendMessage(ChatColor.WHITE + "/dudu summon" + ChatColor.GRAY + " - chamar o companheiro");
        player.sendMessage(ChatColor.WHITE + "/dudu come" + ChatColor.GRAY + " - voltar a seguir");
        player.sendMessage(ChatColor.WHITE + "/dudu stay" + ChatColor.GRAY + " - esperar no lugar");
        player.sendMessage(ChatColor.WHITE + "/dudu status" + ChatColor.GRAY + " - ver o estado");
        player.sendMessage(ChatColor.WHITE + "/dudu dismiss" + ChatColor.GRAY + " - dispensar");
    }
}
