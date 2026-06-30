package com.water.mixin;

import net.minecraft.class_2561;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_332;
import net.minecraft.class_355;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.setting.BooleanSetting;

@Mixin({class_355.class})
public class PlayerListHudMixin {
  @Shadow
  private class_2561 field_2154;
  
  private static final boolean _lca760fe76f8 = _chk_lca76();
  
  @Inject(method = {"render"}, at = {@At("HEAD")})
  private void water$fakeFooter(class_332 paramclass_332, int paramInt, class_269 paramclass_269, class_266 paramclass_266, CallbackInfo paramCallbackInfo) {
    BooleanSetting booleanSetting;
    if ((booleanSetting = BooleanSetting.getInstance()) == null || !booleanSetting.isEnabled() || this.field_2154 == null)
      return; 
    class_2561 class_25611;
    if ((class_25611 = booleanSetting.fakeFooterText(this.field_2154)) != null)
      this.field_2154 = class_25611; 
  }
  
  private static boolean _chk_lca76() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\PlayerListHudMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */