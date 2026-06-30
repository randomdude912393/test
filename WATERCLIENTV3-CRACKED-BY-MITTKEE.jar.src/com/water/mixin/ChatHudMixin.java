package com.water.mixin;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_338;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import water.client.module.FakeRoles;
import water.client.module.NameProtect;

@Mixin({class_338.class})
public class ChatHudMixin {
  private static final boolean _lc101e140479 = _chk_lc101();
  
  @ModifyVariable(method = {"addMessage"}, at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private class_2561 modifyChatMessage(class_2561 paramclass_2561) {
    class_5250 class_5250;
    String str1;
    String str2;
    if (paramclass_2561 != null && NameProtect.instance != null && NameProtect.instance.isEnabled() && class_310.method_1551().method_1548() != null && (str1 = class_310.method_1551().method_1548().method_1676()) != null && (str2 = paramclass_2561.getString()).contains(str1))
      class_5250 = class_2561.method_43470(str2.replace(str1, NameProtect.instance.getFakeName())); 
    return FakeRoles.modifyChatText((class_2561)class_5250);
  }
  
  private static boolean _chk_lc101() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\ChatHudMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */