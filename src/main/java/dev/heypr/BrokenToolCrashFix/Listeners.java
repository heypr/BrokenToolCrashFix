package dev.heypr.BrokenToolCrashFix;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.entity.LivingEntityInventoryChangeEvent;
import com.hypixel.hytale.server.core.inventory.transaction.MoveTransaction;
import com.hypixel.hytale.server.core.inventory.transaction.MoveType;

import java.awt.*;

public class Listeners {

    public static void onPlayerMoveBrokenItemEvent(LivingEntityInventoryChangeEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!(event.getTransaction() instanceof MoveTransaction<?> moveTransaction)) return;
        if (moveTransaction.getMoveType() == MoveType.MOVE_TO_SELF) return;
        if (player.getInventory().getCombinedEverything().containsContainer(moveTransaction.getOtherContainer())) return;
        if (moveTransaction.getOtherContainer().getCapacity() < 18) return;
        moveTransaction.getOtherContainer().forEach((_, item) -> {
            if (item != null && item.isBroken()) {
                moveTransaction.getOtherContainer().removeItemStack(item);
                event.getItemContainer().removeItemStack(item);
                player.sendMessage(Message.raw("The broken item(s) you tried to move got removed to prevent a crash loop.").color(Color.RED));
            }
        });
    }
}
