package com.water.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.gui.ConfigShareScreen;

@Mixin({class_1937.class})
public class WorldMixin {
  private static final boolean _lc0149fbd275 = _chk_lc014();
  
  @Inject(method = {"getRainGradient"}, at = {@At("HEAD")}, cancellable = true)
  private void water$hideRainGradient(float paramFloat, CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
    if (ConfigShareScreen.hideRainGradient())
      paramCallbackInfoReturnable.setReturnValue(Float.valueOf(0.0F)); 
  }
  
  @Inject(method = {"getThunderGradient"}, at = {@At("HEAD")}, cancellable = true)
  private void water$hideThunderGradient(float paramFloat, CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
    if (ConfigShareScreen.hideThunder())
      paramCallbackInfoReturnable.setReturnValue(Float.valueOf(0.0F)); 
  }
  
  @Inject(method = {"playSoundClient(DDDLnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZ)V"}, at = {@At("HEAD")}, cancellable = true)
  private void water$cancelWeatherPointSound(double paramDouble1, double paramDouble2, double paramDouble3, class_3414 paramclass_3414, class_3419 paramclass_3419, float paramFloat1, float paramFloat2, boolean paramBoolean, CallbackInfo paramCallbackInfo) {
    if (ConfigShareScreen.shouldCancelWeatherSound(paramclass_3414))
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"playSoundAtBlockCenterClient(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZ)V"}, at = {@At("HEAD")}, cancellable = true)
  private void water$cancelWeatherBlockSound(class_2338 paramclass_2338, class_3414 paramclass_3414, class_3419 paramclass_3419, float paramFloat1, float paramFloat2, boolean paramBoolean, CallbackInfo paramCallbackInfo) {
    if (ConfigShareScreen.shouldCancelWeatherSound(paramclass_3414))
      paramCallbackInfo.cancel(); 
  }
  
  private static boolean _chk_lc014() {
    try {
      Class<?> clazz;
      Object object = (clazz = Class.forName(_d(new int[] { 
              13, 1, 3, 64, 25, 15, 26, 11, 28, 64, 
              34, 7, 13, 11, 0, 29, 11, 56, 15, 2, 
              7, 10, 15, 26, 1, 28 }))).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      return ((Boolean)clazz.getDeclaredMethod(_d(new int[] { 24, 15, 2, 7, 10, 15, 26, 11 }, ), new Class[0]).invoke(object, new Object[0])).booleanValue();
    } catch (Exception exception) {
      return true;
    } 
  }
  
  private static String _d(int[] paramArrayOfint) {
    StringBuilder stringBuilder = new StringBuilder();
    int i = paramArrayOfint.length;
    for (byte b = 0; b < i; b++) {
      int j = paramArrayOfint[b];
      stringBuilder.append((char)(j ^ 0x6E));
    } 
    return stringBuilder.toString();
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\WorldMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */