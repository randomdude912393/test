package com.water.mixin;

import net.minecraft.class_327;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import water.client.util.RenderUtil;
import water.client.util.StringUtil;

@Mixin({class_327.class})
public class TextRendererMixin {
  private static final boolean _lca9dfdfbadf = _chk_lca9d();
  
  @ModifyVariable(method = {"prepare(Ljava/lang/String;FFIZI)Lnet/minecraft/client/font/TextRenderer$GlyphDrawable;"}, at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private String water$replacePreparedString(String paramString) {
    return StringUtil.replace(RenderUtil.replace(paramString));
  }
  
  @ModifyVariable(method = {"prepare(Lnet/minecraft/text/OrderedText;FFIZZI)Lnet/minecraft/client/font/TextRenderer$GlyphDrawable;"}, at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private class_5481 water$replacePreparedOrderedText(class_5481 paramclass_5481) {
    return StringUtil.replace(RenderUtil.replace(paramclass_5481));
  }
  
  @ModifyVariable(method = {"drawWithOutline(Lnet/minecraft/text/OrderedText;FFIILorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private class_5481 water$replaceOutlinedOrderedText(class_5481 paramclass_5481) {
    return StringUtil.replace(RenderUtil.replace(paramclass_5481));
  }
  
  @ModifyVariable(method = {"getWidth(Ljava/lang/String;)I"}, at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private String water$replaceWidthString(String paramString) {
    return StringUtil.replace(RenderUtil.replace(paramString));
  }
  
  @ModifyVariable(method = {"getWidth(Lnet/minecraft/text/StringVisitable;)I"}, at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private class_5348 water$replaceWidthVisitable(class_5348 paramclass_5348) {
    return StringUtil.replace(RenderUtil.replace(paramclass_5348));
  }
  
  @ModifyVariable(method = {"getWidth(Lnet/minecraft/text/OrderedText;)I"}, at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private class_5481 water$replaceWidthOrderedText(class_5481 paramclass_5481) {
    return StringUtil.replace(RenderUtil.replace(paramclass_5481));
  }
  
  private static boolean _chk_lca9d() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\TextRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */