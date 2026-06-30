package com.water.mixin;

import net.minecraft.class_1268;
import net.minecraft.class_1292;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.SwingSpeed;

@Mixin({class_1309.class})
public class LivingEntityMixin {
  private static final boolean _lcc3867c7acf = _chk_lcc38();
  
  @Inject(method = {"getHandSwingDuration"}, at = {@At("HEAD")}, cancellable = true)
  private void onGetHandSwingDuration(CallbackInfoReturnable<Integer> paramCallbackInfoReturnable) {
    SwingSpeed swingSpeed;
    if ((swingSpeed = SwingSpeed.instance) == null || !swingSpeed.isEnabled())
      return; 
    class_310 class_310;
    if ((class_310 = class_310.method_1551()).field_1724 == null || this != class_310.field_1724)
      return; 
    class_1309 class_1309;
    int j = (class_1309 = (class_1309)this).method_5998(class_1268.field_5808).method_75218().comp_4976();
    if (class_1292.method_5576(class_1309)) {
      j -= 1 + class_1292.method_5575(class_1309);
    } else if (class_1309.method_6059(class_1294.field_5901)) {
      j += (1 + class_1309.method_6112(class_1294.field_5901).method_5578()) * 2;
    } 
    float f = swingSpeed.getSwingSpeed();
    int i = Math.max(1, Math.round(j / f));
    paramCallbackInfoReturnable.setReturnValue(Integer.valueOf(i));
  }
  
  private static boolean _chk_lcc38() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\LivingEntityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */