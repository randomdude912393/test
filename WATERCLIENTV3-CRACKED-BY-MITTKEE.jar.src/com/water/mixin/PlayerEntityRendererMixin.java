package com.water.mixin;

import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.util.LabelUtil;

@Mixin({class_1007.class})
public class PlayerEntityRendererMixin {
  private static final boolean _lcd39cd710c0 = _chk_lcd39();
  
  @Inject(method = {"renderLabelIfPresent"}, at = {@At("HEAD")}, cancellable = true)
  private void water$renderPlayerNametag(class_10055 paramclass_10055, class_4587 paramclass_4587, class_11659 paramclass_11659, class_12075 paramclass_12075, CallbackInfo paramCallbackInfo) {
    if (!LabelUtil.hasEntry((class_10017)paramclass_10055))
      return; 
    paramCallbackInfo.cancel();
  }
  
  private static boolean _chk_lcd39() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\PlayerEntityRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */