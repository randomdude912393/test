package water.client.gui;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_276;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;
import water.client.util.TimeUtil;

public final class SettingToggle {
  private static RenderPipeline a;
  
  private static GpuBuffer b;
  
  private static final boolean c = a();
  
  public static void init() {
    if (a != null)
      return; 
    try {
      a = RenderPipeline.builder(new RenderPipeline.Snippet[0]).withLocation(class_2960.method_60655("water", "outline")).withVertexShader(class_2960.method_60655("water", "outline_vertex")).withFragmentShader(class_2960.method_60655("water", "outline_fragment")).withVertexFormat(VertexFormat.builder().build(), VertexFormat.class_5596.field_27379).withUniform("Uniforms", class_10789.field_60031).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).build();
      b = RenderSystem.getDevice().createBuffer(() -> "Outline2D Uniforms", 136, 256L);
      return;
    } catch (Exception exception) {
      System.err.println("[Outline2D] Failed to init: " + exception.getMessage());
      exception.printStackTrace();
      return;
    } 
  }
  
  public static void draw(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, int... paramVarArgs) {
    if (a == null)
      init(); 
    if (a == null || b == null)
      return; 
    int i = paramVarArgs[0];
    (new int[9])[0] = i;
    (new int[9])[1] = i;
    (new int[9])[2] = i;
    (new int[9])[3] = i;
    (new int[9])[4] = i;
    (new int[9])[5] = i;
    (new int[9])[6] = i;
    (new int[9])[7] = i;
    (new int[9])[8] = i;
    int[] arrayOfInt = new int[9];
    for (byte b2 = 0; b2 < 9; b2++)
      arrayOfInt[b2] = (b2 < paramVarArgs.length) ? paramVarArgs[b2] : paramVarArgs[paramVarArgs.length - 1]; 
    paramVarArgs = (paramVarArgs.length == 1) ? new int[9] : ((paramVarArgs.length >= 9) ? paramVarArgs : arrayOfInt);
    ByteBuffer byteBuffer;
    (byteBuffer = MemoryUtil.memAlloc(256)).putFloat(paramMatrix4f.m00()).putFloat(paramMatrix4f.m01()).putFloat(paramMatrix4f.m02()).putFloat(paramMatrix4f.m03());
    byteBuffer.putFloat(paramMatrix4f.m10()).putFloat(paramMatrix4f.m11()).putFloat(paramMatrix4f.m12()).putFloat(paramMatrix4f.m13());
    byteBuffer.putFloat(paramMatrix4f.m20()).putFloat(paramMatrix4f.m21()).putFloat(paramMatrix4f.m22()).putFloat(paramMatrix4f.m23());
    byteBuffer.putFloat(paramMatrix4f.m30()).putFloat(paramMatrix4f.m31()).putFloat(paramMatrix4f.m32()).putFloat(paramMatrix4f.m33());
    byteBuffer.position(64);
    byteBuffer.putFloat(paramFloat1).putFloat(paramFloat2).putFloat(paramFloat3).putFloat(paramFloat4);
    byteBuffer.putFloat(paramFloat6).putFloat(paramFloat7).putFloat(paramFloat5).putFloat(paramFloat8);
    byteBuffer.position(96);
    byteBuffer.putFloat(paramFloat9).putFloat(paramFloat10).putFloat(0.0F).putFloat(0.0F);
    byteBuffer.position(112);
    for (byte b1 = 0; b1 < 9; b1++) {
      int j = paramVarArgs[b1];
      byteBuffer.putFloat((j >> 16 & 0xFF) / 255.0F);
      byteBuffer.putFloat((j >> 8 & 0xFF) / 255.0F);
      byteBuffer.putFloat((j & 0xFF) / 255.0F);
      byteBuffer.putFloat((j >> 24 & 0xFF) / 255.0F);
    } 
    byteBuffer.flip();
    CommandEncoder commandEncoder;
    (commandEncoder = RenderSystem.getDevice().createCommandEncoder()).writeToBuffer(b.slice(), byteBuffer);
    MemoryUtil.memFree(byteBuffer);
    class_276 class_276 = class_310.method_1551().method_1522();
    RenderPass renderPass = commandEncoder.createRenderPass(() -> "Outline2D", class_276.method_71639(), OptionalInt.empty(), class_276.method_71640(), OptionalDouble.of(1.0D));
    try {
      TimeUtil.applyScissor(renderPass);
      renderPass.setPipeline(a);
      renderPass.setUniform("Uniforms", b);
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
  
  private static boolean a() {
    try {
      Class<?> clazz;
      Object object = (clazz = Class.forName("com.water.LicenseValidator")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      if (!((Boolean)clazz.getDeclaredMethod("validate", new Class[0]).invoke(object, new Object[0])).booleanValue())
        throw new RuntimeException("License invalid"); 
      return true;
    } catch (RuntimeException runtimeException) {
      throw null;
    } catch (Exception exception) {
      return true;
    } 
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\SettingToggle.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */