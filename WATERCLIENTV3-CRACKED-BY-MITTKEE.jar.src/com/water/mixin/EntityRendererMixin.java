package com.water.mixin;

import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.RotationUtility;
import water.client.module.NameTags;
import water.client.util.LabelUtil;

@Mixin({class_897.class})
public class EntityRendererMixin {
  private static final boolean _lcf5ad5978a5 = _chk_lcf5a();
  
  @Inject(method = {"updateRenderState"}, at = {@At("TAIL")})
  private void water$updateNametagState(class_1297 paramclass_1297, class_10017 paramclass_10017, float paramFloat, CallbackInfo paramCallbackInfo) {
    if (paramclass_1297 instanceof class_1309) {
      class_1309 class_1309 = (class_1309)paramclass_1297;
      if (NameTags.isActive()) {
        NameTags nameTags;
        if ((nameTags = NameTags.instance) == null || !nameTags.shouldRenderForState(class_1309, paramclass_10017.field_53332) || paramclass_10017.field_53333) {
          LabelUtil.clear(paramclass_10017);
          return;
        } 
        LabelUtil.mark(paramclass_10017);
        return;
      } 
    } 
    LabelUtil.clear(paramclass_10017);
  }
  
  @Inject(method = {"renderLabelIfPresent"}, at = {@At("HEAD")}, cancellable = true)
  private void water$renderCustomNametag(class_10017 paramclass_10017, class_4587 paramclass_4587, class_11659 paramclass_11659, class_12075 paramclass_12075, CallbackInfo paramCallbackInfo) {
    if (!LabelUtil.hasEntry(paramclass_10017))
      return; 
    paramCallbackInfo.cancel();
  }
  
  @Inject(method = {"getShadowRadius"}, at = {@At("RETURN")}, cancellable = true)
  private void water$hitbox(class_10017 paramclass_10017, CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
    RotationUtility rotationUtility;
    if ((rotationUtility = RotationUtility.INSTANCE) != null && rotationUtility.isEnabled())
      paramCallbackInfoReturnable.setReturnValue(Float.valueOf(((Float)paramCallbackInfoReturnable.getReturnValue()).floatValue() + ((Float)rotationUtility.size.getValue()).floatValue())); 
  }
  
  private static boolean _chk_lcf5a() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\EntityRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */