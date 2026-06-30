package com.water.mixin;

import net.minecraft.class_11909;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.FontRenderer;
import water.client.gui.SearchRenderer;

@Mixin({class_312.class})
public class MouseMixin {
  private static final boolean _lc321df6a722 = _chk_lc321();
  
  private static double toScaledX(class_310 paramclass_310, double paramDouble) {
    double d;
    return (paramclass_310 == null || paramclass_310.method_22683() == null) ? paramDouble : (((d = paramclass_310.method_22683().method_4480()) <= 0.0D) ? paramDouble : (paramDouble * paramclass_310.method_22683().method_4486() / d));
  }
  
  private static double toScaledY(class_310 paramclass_310, double paramDouble) {
    double d;
    return (paramclass_310 == null || paramclass_310.method_22683() == null) ? paramDouble : (((d = paramclass_310.method_22683().method_4507()) <= 0.0D) ? paramDouble : (paramDouble * paramclass_310.method_22683().method_4502() / d));
  }
  
  @Inject(method = {"onMouseButton"}, at = {@At("HEAD")}, cancellable = true, require = 0)
  private void water$hudEditorMouseButtonClick(long paramLong, @Coerce Object paramObject, int paramInt, CallbackInfo paramCallbackInfo) {
    class_11909 class_11909;
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || !(class_310.field_1755 instanceof net.minecraft.class_408))
      return; 
    if (paramObject instanceof class_11909) {
      class_11909 = (class_11909)paramObject;
    } else {
      return;
    } 
    if (paramInt == 1) {
      if (FontRenderer.INSTANCE.onMouseClick(class_11909.comp_4798(), class_11909.comp_4799(), class_11909.method_74245())) {
        paramCallbackInfo.cancel();
        return;
      } 
    } else if (paramInt == 0) {
      FontRenderer.INSTANCE.onMouseRelease();
    } 
  }
  
  @Inject(method = {"onCursorPos"}, at = {@At("HEAD")}, require = 0)
  private void water$hudEditorCursorPos(long paramLong, double paramDouble1, double paramDouble2, CallbackInfo paramCallbackInfo) {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.field_1724 == null)
      return; 
    if (!(class_310.field_1755 instanceof net.minecraft.class_408))
      return; 
    if (!FontRenderer.INSTANCE.isDragging())
      return; 
    if (GLFW.glfwGetMouseButton(paramLong, 0) != 1) {
      FontRenderer.INSTANCE.onMouseRelease();
      return;
    } 
    FontRenderer.INSTANCE.onMouseDrag(toScaledX(class_310, paramDouble1), toScaledY(class_310, paramDouble2));
  }
  
  @Inject(method = {"onMouseScroll"}, at = {@At("HEAD")}, cancellable = true)
  private void water$useScrollForFreecamSpeed(long paramLong, double paramDouble1, double paramDouble2, CallbackInfo paramCallbackInfo) {
    if (SearchRenderer.instance == null || !SearchRenderer.instance.isEnabled())
      return; 
    if ((class_310.method_1551()).field_1755 != null)
      return; 
    double d;
    if ((d = (paramDouble2 != 0.0D) ? paramDouble2 : paramDouble1) == 0.0D)
      return; 
    SearchRenderer.instance.adjustSpeed(d);
    paramCallbackInfo.cancel();
  }
  
  @Inject(method = {"onMouseScroll"}, at = {@At("HEAD")}, cancellable = true)
  private void water$hudEditorMouseScroll(long paramLong, double paramDouble1, double paramDouble2, CallbackInfo paramCallbackInfo) {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || !(class_310.field_1755 instanceof net.minecraft.class_408))
      return; 
    double d1;
    if ((d1 = (paramDouble2 != 0.0D) ? paramDouble2 : paramDouble1) == 0.0D)
      return; 
    double d2 = toScaledX(class_310, class_310.field_1729.method_1603());
    double d3 = toScaledY(class_310, class_310.field_1729.method_1604());
    if (FontRenderer.INSTANCE.onMouseScroll(d2, d3, d1))
      paramCallbackInfo.cancel(); 
  }
  
  private static boolean _chk_lc321() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\MouseMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */