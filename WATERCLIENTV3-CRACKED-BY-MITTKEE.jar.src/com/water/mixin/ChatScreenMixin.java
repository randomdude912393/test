package com.water.mixin;

import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_408;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.FontRenderer;
import water.client.InfoRenderer;

@Mixin({class_408.class})
public class ChatScreenMixin {
  private static final boolean _lcece33098ee = _chk_lcece();
  
  @Inject(method = {"mouseClicked"}, at = {@At("HEAD")}, cancellable = true)
  private void water$mouseClicked(class_11909 paramclass_11909, boolean paramBoolean, CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
    double d1 = paramclass_11909.comp_4798();
    double d2 = paramclass_11909.comp_4799();
    int i;
    if ((i = paramclass_11909.method_74245()) == 0) {
      if (InfoRenderer.handleClick(d1, d2)) {
        paramCallbackInfoReturnable.setReturnValue(Boolean.TRUE);
        return;
      } 
      if (FontRenderer.INSTANCE.onMouseClick(d1, d2, i)) {
        paramCallbackInfoReturnable.setReturnValue(Boolean.TRUE);
        return;
      } 
    } 
  }
  
  @Inject(method = {"render"}, at = {@At("TAIL")})
  private void water$render(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat, CallbackInfo paramCallbackInfo) {
    FontRenderer.INSTANCE.render(paramclass_332, paramInt1, paramInt2);
  }
  
  private static boolean _chk_lcece() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\ChatScreenMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */