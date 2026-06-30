package com.water.mixin;

import net.minecraft.class_757;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.AutoTrap;

@Mixin({class_757.class})
public abstract class GameRendererMixin {
  @Inject(method = {"getBasicProjectionMatrix"}, at = {@At("RETURN")}, cancellable = true)
  private void water$applyStretch(float paramFloat, CallbackInfoReturnable<Matrix4f> paramCallbackInfoReturnable) {
    if (AutoTrap.INSTANCE != null && AutoTrap.INSTANCE.isEnabled()) {
      Matrix4f matrix4f;
      (matrix4f = (Matrix4f)paramCallbackInfoReturnable.getReturnValue()).scaleLocal(AutoTrap.INSTANCE.getFactor(), 1.0F, 1.0F);
      paramCallbackInfoReturnable.setReturnValue(matrix4f);
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\GameRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */