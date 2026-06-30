package com.water.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.gui.SearchRenderer;
import water.client.module.FakeRoles;
import water.client.module.FreeLook;
import water.client.module.NameProtect;

@Mixin({class_1297.class})
public class EntityMixin {
  private static final boolean _lcbdb6387797 = _chk_lcbdb();
  
  @Inject(method = {"changeLookDirection"}, at = {@At("HEAD")}, cancellable = true)
  private void onChangeLookDirection(double paramDouble1, double paramDouble2, CallbackInfo paramCallbackInfo) {
    if ((class_1297)this != (class_310.method_1551()).field_1724)
      return; 
    if (SearchRenderer.instance != null && SearchRenderer.instance.isEnabled()) {
      SearchRenderer.instance.updateRotation(paramDouble1 * 0.15D * SearchRenderer.instance.getLookSensitivity(), paramDouble2 * 0.15D * SearchRenderer.instance.getLookSensitivity());
      paramCallbackInfo.cancel();
      return;
    } 
    if (FreeLook.instance != null && FreeLook.instance.isCameraActive()) {
      FreeLook.instance.consumeMouseDelta(paramDouble1, paramDouble2);
      paramCallbackInfo.cancel();
    } 
  }
  
  @Inject(method = {"isSneaking"}, at = {@At("HEAD")}, cancellable = true)
  private void onIsSneaking(CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
    if (SearchRenderer.instance != null && SearchRenderer.instance.isEnabled() && this == (class_310.method_1551()).field_1724)
      paramCallbackInfoReturnable.setReturnValue(Boolean.FALSE); 
  }
  
  @Inject(method = {"shouldRender(D)Z"}, at = {@At("HEAD")}, cancellable = true)
  private void onShouldRender(double paramDouble, CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
    if (SearchRenderer.instance != null && SearchRenderer.instance.isEnabled() && paramDouble < 25600.0D)
      paramCallbackInfoReturnable.setReturnValue(Boolean.TRUE); 
  }
  
  @Inject(method = {"getDisplayName"}, at = {@At("RETURN")}, cancellable = true)
  private void onGetDisplayName(CallbackInfoReturnable<class_2561> paramCallbackInfoReturnable) {
    class_2561 class_25611;
    if (FakeRoles.isActive() && (class_25611 = FakeRoles.modifyChatText((class_2561)paramCallbackInfoReturnable.getReturnValue())) != paramCallbackInfoReturnable.getReturnValue()) {
      paramCallbackInfoReturnable.setReturnValue(class_25611);
      return;
    } 
    String str1;
    class_2561 class_25612;
    String str2;
    if (NameProtect.instance != null && NameProtect.instance.isEnabled() && class_310.method_1551().method_1548() != null && (str1 = class_310.method_1551().method_1548().method_1676()) != null && (class_25612 = (class_2561)paramCallbackInfoReturnable.getReturnValue()) != null && (str2 = class_25612.getString()).contains(str1))
      paramCallbackInfoReturnable.setReturnValue(class_2561.method_43470(str2.replace(str1, NameProtect.instance.getFakeName()))); 
  }
  
  @Inject(method = {"getName"}, at = {@At("RETURN")}, cancellable = true)
  private void onGetName(CallbackInfoReturnable<class_2561> paramCallbackInfoReturnable) {
    class_2561 class_25611;
    if (FakeRoles.isActive() && (class_25611 = FakeRoles.modifyChatText((class_2561)paramCallbackInfoReturnable.getReturnValue())) != paramCallbackInfoReturnable.getReturnValue()) {
      paramCallbackInfoReturnable.setReturnValue(class_25611);
      return;
    } 
    String str1;
    class_2561 class_25612;
    String str2;
    if (NameProtect.instance != null && NameProtect.instance.isEnabled() && class_310.method_1551().method_1548() != null && (str1 = class_310.method_1551().method_1548().method_1676()) != null && (class_25612 = (class_2561)paramCallbackInfoReturnable.getReturnValue()) != null && (str2 = class_25612.getString()).contains(str1))
      paramCallbackInfoReturnable.setReturnValue(class_2561.method_43470(str2.replace(str1, NameProtect.instance.getFakeName()))); 
  }
  
  private static boolean _chk_lcbdb() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\EntityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */