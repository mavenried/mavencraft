package com.mavencraft.mixin;

import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net.minecraft.server.network.ServerGamePacketListenerImpl")
public abstract class ForceSendingBlocksLogMixin {
    @Redirect(
            method = "forceSendPlayerSupportBlocks",
            at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;)V"))
    private void mavencraft$silenceForceSendingBlocks(Logger logger, String message, Object playerName) {
        if (!"Player {} standing on air - force-sending blocks below".equals(message)) {
            logger.info(message, playerName);
        }
    }
}
