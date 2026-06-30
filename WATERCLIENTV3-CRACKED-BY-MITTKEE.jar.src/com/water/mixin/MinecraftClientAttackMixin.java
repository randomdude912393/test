package com.water.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.SpearSwap;

@Mixin({class_310.class})
public class MinecraftClientAttackMixin {
  private static final boolean _lc3a061cf5ff = _chk_lc3a0();
  
  @Inject(method = {"handleInputEvents"}, at = {@At("HEAD")}, require = 0)
  private void water$preInput(CallbackInfo paramCallbackInfo) {
    SpearSwap spearSwap;
    if ((spearSwap = SpearSwap.INSTANCE) == null || !spearSwap.isEnabled())
      return; 
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.field_1724 == null || class_310.field_1690 == null)
      return; 
    if (class_310.field_1755 != null)
      return; 
    if (class_310.field_1690.field_1886.method_1434()) {
      spearSwap.preAttack();
      return;
    } 
    spearSwap.noAttack();
  }
  
  private static boolean _chk_lc3a0() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\MinecraftClientAttackMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */