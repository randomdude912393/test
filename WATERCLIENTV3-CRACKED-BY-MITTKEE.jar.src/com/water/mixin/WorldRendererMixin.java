package com.water.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9909;
import net.minecraft.class_9922;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.ModuleManager;
import water.client.gui.ConfigShareScreen;
import water.client.util.ProjectionUtil;
import water.client.util.ShaderUtil;

@Mixin({class_761.class})
public class WorldRendererMixin {
  private static final Matrix4f capturedMatrix = new Matrix4f();
  
  private static boolean hasCapturedMatrix;
  
  private static float capturedTickDelta = 1.0F;
  
  private static final boolean _lc75161e9817 = _chk_lc751();
  
  @Inject(method = {"render"}, at = {@At("HEAD")})
  private void captureRenderState(class_9922 paramclass_9922, class_9779 paramclass_9779, boolean paramBoolean1, class_4184 paramclass_4184, Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2, Matrix4f paramMatrix4f3, GpuBufferSlice paramGpuBufferSlice, Vector4f paramVector4f, boolean paramBoolean2, CallbackInfo paramCallbackInfo) {
    capturedMatrix.set((Matrix4fc)paramMatrix4f1);
    ProjectionUtil.modelViewMatrix.set((Matrix4fc)paramMatrix4f1);
    ProjectionUtil.positionMatrix.set((Matrix4fc)paramMatrix4f1);
    ProjectionUtil.projectionMatrix.set((Matrix4fc)paramMatrix4f2);
    ShaderUtil.updateFrustum(paramMatrix4f1, paramMatrix4f2, paramclass_4184.method_71156());
    hasCapturedMatrix = true;
    capturedTickDelta = paramclass_9779.method_60637(false);
  }
  
  @Inject(method = {"render"}, at = {@At("RETURN")})
  private void onRender(CallbackInfo paramCallbackInfo) {
    if (hasCapturedMatrix) {
      class_4587 class_4587;
      (class_4587 = new class_4587()).method_34425((Matrix4fc)capturedMatrix);
      ModuleManager.INSTANCE.onRender(class_4587, capturedTickDelta);
    } 
  }
  
  @Inject(method = {"renderWeather"}, at = {@At("HEAD")}, cancellable = true)
  private void water$skipWeatherPass(class_9909 paramclass_9909, GpuBufferSlice paramGpuBufferSlice, CallbackInfo paramCallbackInfo) {
    if (ConfigShareScreen.hideAllPrecipitation())
      paramCallbackInfo.cancel(); 
  }
  
  private static boolean _chk_lc751() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\WorldRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */