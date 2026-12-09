package me.pajic.toolpouch.mixin.client;

//? if >26.3 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import me.pajic.toolpouch.ToolPouch;
import net.minecraft.client.gui.components.debug.DebugEntrySectionPosition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DebugEntrySectionPosition.class)
public class DebugEntrySectionPositionMixin {

    @ModifyReturnValue(
            method = "isAllowed",
            at = @At("RETURN")
    )
    private boolean hideInReducedInfo(boolean original, boolean reducedDebugInfo) {
        return original && !(reducedDebugInfo && ToolPouch.CONFIG.hideDebugInfoInSurvival.get());
    }
}
//?}
