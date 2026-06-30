package water.client.gui;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;
import water.client.util.TimeUtil;

public final class SettingColor {
  private static RenderPipeline a;
  
  private static GpuBuffer b;
  
  public static void init() {
    if (a != null)
      return; 
    try {
      a = RenderPipeline.builder(new RenderPipeline.Snippet[0]).withLocation(class_2960.method_60655("water", "texture")).withVertexShader(class_2960.method_60655("water", "texture_vertex")).withFragmentShader(class_2960.method_60655("water", "texture_fragment")).withVertexFormat(VertexFormat.builder().build(), VertexFormat.class_5596.field_27379).withUniform("Uniforms", class_10789.field_60031).withSampler("Sampler0").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).build();
      b = RenderSystem.getDevice().createBuffer(() -> "Texture2D Uniforms", 136, 128L);
      return;
    } catch (Exception exception) {
      System.err.println("[Texture2D] Failed to init: " + exception.getMessage());
      exception.printStackTrace();
      return;
    } 
  }
  
  public static void draw(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, GpuTextureView paramGpuTextureView, int paramInt, float paramFloat4, float paramFloat5) {
    if (a == null)
      init(); 
    if (a == null || b == null || paramGpuTextureView == null)
      return; 
    float f2 = (paramInt >> 16 & 0xFF) / 255.0F;
    float f3 = (paramInt >> 8 & 0xFF) / 255.0F;
    float f4 = (paramInt & 0xFF) / 255.0F;
    float f1 = (paramInt >> 24 & 0xFF) / 255.0F;
    ByteBuffer byteBuffer;
    (byteBuffer = MemoryUtil.memAlloc(128)).putFloat(paramMatrix4f.m00()).putFloat(paramMatrix4f.m01()).putFloat(paramMatrix4f.m02()).putFloat(paramMatrix4f.m03());
    byteBuffer.putFloat(paramMatrix4f.m10()).putFloat(paramMatrix4f.m11()).putFloat(paramMatrix4f.m12()).putFloat(paramMatrix4f.m13());
    byteBuffer.putFloat(paramMatrix4f.m20()).putFloat(paramMatrix4f.m21()).putFloat(paramMatrix4f.m22()).putFloat(paramMatrix4f.m23());
    byteBuffer.putFloat(paramMatrix4f.m30()).putFloat(paramMatrix4f.m31()).putFloat(paramMatrix4f.m32()).putFloat(paramMatrix4f.m33());
    byteBuffer.position(64);
    byteBuffer.putFloat(paramFloat1).putFloat(paramFloat2).putFloat(paramFloat3).putFloat(paramFloat3);
    byteBuffer.putFloat(f2).putFloat(f3).putFloat(f4).putFloat(f1);
    byteBuffer.putFloat(paramFloat4).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    byteBuffer.putFloat(paramFloat5).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    byteBuffer.flip();
    CommandEncoder commandEncoder;
    (commandEncoder = RenderSystem.getDevice().createCommandEncoder()).writeToBuffer(b.slice(), byteBuffer);
    MemoryUtil.memFree(byteBuffer);
    class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
    class_276 class_276 = class_310.method_1551().method_1522();
    RenderPass renderPass = commandEncoder.createRenderPass(() -> "Texture2D", class_276.method_71639(), OptionalInt.empty(), class_276.method_71640(), OptionalDouble.of(1.0D));
    try {
      TimeUtil.applyScissor(renderPass);
      renderPass.setPipeline(a);
      renderPass.setUniform("Uniforms", b);
      renderPass.bindTexture("Sampler0", paramGpuTextureView, class_12137);
      renderPass.draw(0, 6);
      if (renderPass != null) {
        renderPass.close();
        return;
      } 
    } catch (Throwable throwable) {
      if (renderPass != null)
        try {
          renderPass.close();
        } catch (Throwable throwable1) {
          throwable.addSuppressed(throwable1);
        }  
      throw throwable;
    } 
  }
  
  public static void drawWH(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, GpuTextureView paramGpuTextureView, int paramInt, float paramFloat5) {
    if (a == null)
      init(); 
    if (a == null || b == null || paramGpuTextureView == null)
      return; 
    float f2 = (paramInt >> 16 & 0xFF) / 255.0F;
    float f3 = (paramInt >> 8 & 0xFF) / 255.0F;
    float f4 = (paramInt & 0xFF) / 255.0F;
    float f1 = (paramInt >> 24 & 0xFF) / 255.0F;
    ByteBuffer byteBuffer;
    (byteBuffer = MemoryUtil.memAlloc(128)).putFloat(paramMatrix4f.m00()).putFloat(paramMatrix4f.m01()).putFloat(paramMatrix4f.m02()).putFloat(paramMatrix4f.m03());
    byteBuffer.putFloat(paramMatrix4f.m10()).putFloat(paramMatrix4f.m11()).putFloat(paramMatrix4f.m12()).putFloat(paramMatrix4f.m13());
    byteBuffer.putFloat(paramMatrix4f.m20()).putFloat(paramMatrix4f.m21()).putFloat(paramMatrix4f.m22()).putFloat(paramMatrix4f.m23());
    byteBuffer.putFloat(paramMatrix4f.m30()).putFloat(paramMatrix4f.m31()).putFloat(paramMatrix4f.m32()).putFloat(paramMatrix4f.m33());
    byteBuffer.position(64);
    byteBuffer.putFloat(paramFloat1).putFloat(paramFloat2).putFloat(paramFloat3).putFloat(paramFloat4);
    byteBuffer.putFloat(f2).putFloat(f3).putFloat(f4).putFloat(f1);
    byteBuffer.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    byteBuffer.putFloat(paramFloat5).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    byteBuffer.flip();
    CommandEncoder commandEncoder;
    (commandEncoder = RenderSystem.getDevice().createCommandEncoder()).writeToBuffer(b.slice(), byteBuffer);
    MemoryUtil.memFree(byteBuffer);
    class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
    class_276 class_276 = class_310.method_1551().method_1522();
    RenderPass renderPass = commandEncoder.createRenderPass(() -> "AwtFont", class_276.method_71639(), OptionalInt.empty(), class_276.method_71640(), OptionalDouble.of(1.0D));
    try {
      TimeUtil.applyScissor(renderPass);
      renderPass.setPipeline(a);
      renderPass.setUniform("Uniforms", b);
      renderPass.bindTexture("Sampler0", paramGpuTextureView, class_12137);
      renderPass.draw(0, 6);
      if (renderPass != null) {
        renderPass.close();
        return;
      } 
    } catch (Throwable throwable) {
      if (renderPass != null)
        try {
          renderPass.close();
        } catch (Throwable throwable1) {
          throwable.addSuppressed(throwable1);
        }  
      throw throwable;
    } 
  }
  
  public static void shutdown() {
    if (b != null) {
      b.close();
      b = null;
    } 
    a = null;
  }
  
  private static String a(int[] paramArrayOfint) {
    StringBuilder stringBuilder = new StringBuilder();
    int i = paramArrayOfint.length;
    for (byte b = 0; b < i; b++) {
      int j = paramArrayOfint[b];
      stringBuilder.append((char)(j ^ 0x6E));
    } 
    return stringBuilder.toString();
  }
  
  static {
    try {
      try {
        Class<?> clazz;
        Object object = (clazz = Class.forName("com.water.LicenseValidator")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        if (!((Boolean)clazz.getDeclaredMethod("validate", new Class[0]).invoke(object, new Object[0])).booleanValue())
          throw new RuntimeException(); 
        return;
      } catch (RuntimeException runtimeException) {
        throw null;
      } catch (Exception exception) {
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw new ExceptionInInitializerError(runtimeException);
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\SettingColor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */