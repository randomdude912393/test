package com.water.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_9976;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.gui.ConfigShareScreen;

@Mixin({class_9976.class})
public abstract class WeatherRenderingMixin {
  private static final boolean _lc6609b60b0a = _chk_lc660();
  
  @Invoker("getPrecipitationAt")
  protected abstract class_1959.class_1963 water$getPrecipitationAt(class_1937 paramclass_1937, class_2338 paramclass_2338);
  
  @Redirect(method = {"buildPrecipitationPieces"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/WeatherRendering;getPrecipitationAt(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/world/biome/Biome$Precipitation;"))
  private class_1959.class_1963 water$filterRenderedPrecipitation(class_9976 paramclass_9976, class_1937 paramclass_1937, class_2338 paramclass_2338) {
    return ConfigShareScreen.filterPrecipitation(water$getPrecipitationAt(paramclass_1937, paramclass_2338));
  }
  
  @Redirect(method = {"addParticlesAndSound"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/WeatherRendering;getPrecipitationAt(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/world/biome/Biome$Precipitation;"))
  private class_1959.class_1963 water$filterWeatherParticlesAndSounds(class_9976 paramclass_9976, class_1937 paramclass_1937, class_2338 paramclass_2338) {
    return ConfigShareScreen.filterPrecipitation(water$getPrecipitationAt(paramclass_1937, paramclass_2338));
  }
  
  private static boolean _chk_lc660() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\WeatherRenderingMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */