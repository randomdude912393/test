package com.water.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.gui.SearchRenderer;
import water.client.module.FreeLook;

@Mixin({class_4184.class})
public abstract class CameraMixin {
  private static final boolean _lc5ed93fb11a = _chk_lc5ed();
  
  @Shadow
  protected abstract void method_19327(double paramDouble1, double paramDouble2, double paramDouble3);
  
  @Shadow
  protected abstract void method_19325(float paramFloat1, float paramFloat2);
  
  @Shadow
  protected abstract float method_19318(float paramFloat);
  
  @Shadow
  protected abstract void method_19324(float paramFloat1, float paramFloat2, float paramFloat3);
  
  @Inject(method = {"update"}, at = {@At("TAIL")})
  private void onUpdate(class_1937 paramclass_1937, class_1297 paramclass_1297, boolean paramBoolean1, boolean paramBoolean2, float paramFloat, CallbackInfo paramCallbackInfo) {
    float f;
    if (SearchRenderer.instance != null && SearchRenderer.instance.isEnabled()) {
      SearchRenderer.instance.updateCameraMovement();
      double d1 = SearchRenderer.instance.getInterpolatedX(paramFloat);
      double d2 = SearchRenderer.instance.getInterpolatedY(paramFloat);
      double d3 = SearchRenderer.instance.getInterpolatedZ(paramFloat);
      float f1 = SearchRenderer.instance.getInterpolatedYaw(paramFloat);
      f = SearchRenderer.instance.getInterpolatedPitch(paramFloat);
      method_19327(d1, d2, d3);
      method_19325(f1, f);
      return;
    } 
    FreeLook freeLook;
    if ((freeLook = FreeLook.instance) != null && freeLook.isCameraActive() && f != null) {
      class_243 class_243 = f.method_5836(paramFloat);
      method_19325(freeLook.getCameraYaw(), freeLook.getCameraPitch());
      method_19327(class_243.field_1352, class_243.field_1351, class_243.field_1350);
      float f1 = freeLook.getDistance();
      if (!freeLook.shouldWallClip())
        f1 = method_19318(f1); 
      method_19324(-f1, 0.0F, 0.0F);
    } 
  }
  
  @Inject(method = {"isThirdPerson"}, at = {@At("HEAD")}, cancellable = true)
  private void onIsThirdPerson(CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
    if (SearchRenderer.instance != null && SearchRenderer.instance.isEnabled()) {
      paramCallbackInfoReturnable.setReturnValue(Boolean.TRUE);
      return;
    } 
    if (FreeLook.instance != null && FreeLook.instance.isCameraActive())
      paramCallbackInfoReturnable.setReturnValue(Boolean.TRUE); 
  }
  
  private static boolean _chk_lc5ed() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\CameraMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */