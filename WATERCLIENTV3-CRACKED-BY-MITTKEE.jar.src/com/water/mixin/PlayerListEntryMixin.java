package com.water.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_640;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.FakeRoles;
import water.client.module.SkinChanger;

@Mixin({class_640.class})
public abstract class PlayerListEntryMixin {
  private static final boolean _lc467b2c93d7 = _chk_lc467();
  
  @Shadow
  public abstract GameProfile method_2966();
  
  @Inject(method = {"getSkinTextures"}, at = {@At("HEAD")}, cancellable = true)
  private void water$overrideListEntrySkin(CallbackInfoReturnable<class_8685> paramCallbackInfoReturnable) {
    GameProfile gameProfile;
    if ((gameProfile = method_2966()) == null || gameProfile.id() == null)
      return; 
    class_8685 class_8685;
    if ((class_8685 = SkinChanger.getOverrideSkin(gameProfile.id())) != null)
      paramCallbackInfoReturnable.setReturnValue(class_8685); 
  }
  
  @Inject(method = {"getDisplayName"}, at = {@At("RETURN")}, cancellable = true)
  private void water$fakeRoleDisplayName(CallbackInfoReturnable<class_2561> paramCallbackInfoReturnable) {
    if (!FakeRoles.isActive())
      return; 
    GameProfile gameProfile = method_2966();
    class_310 class_310 = class_310.method_1551();
    if (gameProfile == null || gameProfile.id() == null || class_310 == null || class_310.field_1724 == null)
      return; 
    if (!gameProfile.id().equals(class_310.field_1724.method_5667()))
      return; 
    class_2561 class_2561;
    if ((class_2561 = FakeRoles.buildPrefixedDisplayName(gameProfile.name())) != null)
      paramCallbackInfoReturnable.setReturnValue(class_2561); 
  }
  
  private static boolean _chk_lc467() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\PlayerListEntryMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */