package com.water.mixin;

import net.minecraft.class_11689;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_4597;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.util.LabelUtil;

@Mixin({class_11689.class})
public class LabelCommandRendererMixin {
  private static final boolean _lc7f333596b4 = _chk_lc7f3();
  
  @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/TextRenderer;draw(Lnet/minecraft/text/Text;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)V", ordinal = 1), require = 0)
  private void water$drawHealthLabelsWithOutline(class_327 paramclass_327, class_2561 paramclass_2561, float paramFloat1, float paramFloat2, int paramInt1, boolean paramBoolean, Matrix4f paramMatrix4f, class_4597 paramclass_4597, class_327.class_6415 paramclass_6415, int paramInt2, int paramInt3) {
    if (!LabelUtil.isOutlinedLabel(paramclass_2561)) {
      paramclass_327.method_27522(paramclass_2561, paramFloat1, paramFloat2, paramInt1, paramBoolean, paramMatrix4f, paramclass_4597, paramclass_6415, paramInt2, paramInt3);
      return;
    } 
    paramclass_327.method_37296(paramclass_2561.method_30937(), paramFloat1, paramFloat2, paramInt1, -16777216, paramMatrix4f, paramclass_4597, paramInt3);
  }
  
  private static boolean _chk_lc7f3() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\LabelCommandRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */