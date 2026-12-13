package dev.tabfix.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {

    @Shadow
    protected abstract boolean checkHotbarKeyPressed(KeyEvent event);

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void tabfix$offhandBeforeFocusNav(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (event.key() != InputConstants.KEY_TAB) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        if (!mc.options.keySwapOffhand.matches(event)) {
            return;
        }
        this.checkHotbarKeyPressed(event);
        cir.setReturnValue(true);
    }
}
