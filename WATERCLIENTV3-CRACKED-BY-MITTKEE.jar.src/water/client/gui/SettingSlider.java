package water.client.gui;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.system.MemoryUtil;
import water.client.util.TimeUtil;

public final class SettingSlider {
  private static final RenderPipeline a = class_10799.method_67887(RenderPipeline.builder(new RenderPipeline.Snippet[] { class_10799.field_60125 }).withLocation(class_2960.method_60655("water", "pipeline/blur_pass")).withVertexShader(class_2960.method_60655("water", "blur_pass_vertex")).withFragmentShader(class_2960.method_60655("water", "blur_pass_fragment")).withVertexFormat(class_290.field_60033, VertexFormat.class_5596.field_27379).withUniform("BlurData", class_10789.field_60031).withSampler("Sampler0").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
  
  private static final RenderPipeline b = class_10799.method_67887(RenderPipeline.builder(new RenderPipeline.Snippet[] { class_10799.field_60125 }).withLocation(class_2960.method_60655("water", "pipeline/blur_final")).withVertexShader(class_2960.method_60655("water", "blur_final_vertex")).withFragmentShader(class_2960.method_60655("water", "blur_final_fragment")).withVertexFormat(class_290.field_60033, VertexFormat.class_5596.field_27379).withUniform("BlurData", class_10789.field_60031).withSampler("Sampler0").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
  
  private static final Vector4f c = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
  
  private static final Vector3f d = new Vector3f(0.0F, 0.0F, 0.0F);
  
  private static final Matrix4f e = new Matrix4f();
  
  private static GpuBuffer f;
  
  private static GpuBuffer g;
  
  private static ByteBuffer h;
  
  private static GpuTexture i;
  
  private static GpuTextureView j;
  
  private static GpuTexture[] k = new GpuTexture[2];
  
  private static GpuTextureView[] l = new GpuTextureView[2];
  
  private static int m = 0;
  
  private static int n = 0;
  
  private static boolean o = false;
  
  private static long p = -1L;
  
  private static int q = 0;
  
  private static float r = 0.0F;
  
  public static void init() {
    if (o)
      return; 
    h = MemoryUtil.memAlloc(256);
    ByteBuffer byteBuffer;
    (byteBuffer = MemoryUtil.memAlloc(4)).putInt(0);
    byteBuffer.flip();
    g = RenderSystem.getDevice().createBuffer(() -> "water:blur_dummy_vertex", 32, byteBuffer);
    MemoryUtil.memFree(byteBuffer);
    o = true;
  }
  
  public static void captureFramebuffer() {
    class_310 class_310;
    int i = ((class_310 = class_310.method_1551()).method_1522()).field_1482;
    int j = (class_310.method_1522()).field_1481;
    a(i, j);
    RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(class_310.method_1522().method_30277(), i, 0, 0, 0, 0, 0, i, j);
    p = -1L;
  }
  
  private static void a(int paramInt1, int paramInt2) {
    int i = paramInt1 / 2;
    int j = paramInt2 / 2;
    if (i != null && paramInt1 == m && paramInt2 == n)
      return; 
    if (j != null) {
      j.close();
      j = null;
    } 
    if (i != null) {
      i.close();
      i = null;
    } 
    i = RenderSystem.getDevice().createTexture(() -> "water:blur_copy", 5, TextureFormat.RGBA8, paramInt1, paramInt2, 1, 1);
    j = RenderSystem.getDevice().createTextureView(i);
    for (byte b = 0; b < 2; b++) {
      if (l[b] != null) {
        l[b].close();
        l[b] = null;
      } 
      if (k[b] != null) {
        k[b].close();
        k[b] = null;
      } 
      byte b1 = b;
      k[b] = RenderSystem.getDevice().createTexture(() -> "water:blur_pp_" + paramInt, 13, TextureFormat.RGBA8, i, j, 1, 1);
      l[b] = RenderSystem.getDevice().createTextureView(k[b]);
    } 
    m = paramInt1;
    n = paramInt2;
    p = -1L;
  }
  
  public static void draw(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7) {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()).method_1522() == null)
      return; 
    if (class_310.method_1522().method_30277() == null)
      return; 
    init();
    int k = (class_310.method_1522()).field_1482;
    int m = (class_310.method_1522()).field_1481;
    int n = k / 2;
    int i1 = m / 2;
    a(k, m);
    long l;
    int i2 = ((l = System.nanoTime() / 16666666L) != p || Math.abs(paramFloat6 - r) > 0.01F) ? 1 : 0;
    class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
    GpuBufferSlice gpuBufferSlice = RenderSystem.getDynamicUniforms().method_71106((Matrix4fc)RenderSystem.getModelViewMatrix(), (Vector4fc)c, (Vector3fc)d, (Matrix4fc)e);
    CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
    if (i2) {
      commandEncoder.copyTextureToTexture(class_310.method_1522().method_30277(), i, 0, 0, 0, 0, 0, k, m);
      a(k, m, n, i1, 1.0F, paramFloat6);
      commandEncoder.writeToBuffer(f.slice(), h);
      RenderPass renderPass1 = commandEncoder.createRenderPass(() -> "water:blur_downsample", l[0], OptionalInt.empty(), null, OptionalDouble.empty());
      try {
        renderPass1.setPipeline(a);
        renderPass1.setVertexBuffer(0, g);
        renderPass1.bindTexture("Sampler0", j, class_12137);
        RenderSystem.bindDefaultUniforms(renderPass1);
        renderPass1.setUniform("DynamicTransforms", gpuBufferSlice);
        renderPass1.setUniform("BlurData", f);
        renderPass1.draw(0, 6);
        if (renderPass1 != null)
          renderPass1.close(); 
      } catch (Throwable throwable) {
        if (renderPass1 != null)
          try {
            renderPass1.close();
          } catch (Throwable throwable3) {
            throwable.addSuppressed(throwable3);
          }  
        throw throwable;
      } 
      int i3 = Math.max(2, (int)(5.0F * paramFloat6));
      float[] arrayOfFloat = { 1.0F, 2.0F, 2.0F, 3.0F };
      for (i2 = 0; i2 < i3; i2++) {
        int i4 = i2 % 2;
        int i5 = (i2 + 1) % 2;
        float f1 = (i2 < arrayOfFloat.length) ? arrayOfFloat[i2] : 3.0F;
        int i6 = i2;
        a(n, i1, n, i1, f1, 1.0F);
        commandEncoder.writeToBuffer(f.slice(), h);
        RenderPass renderPass2 = commandEncoder.createRenderPass(() -> "water:blur_" + paramInt, l[i5], OptionalInt.empty(), null, OptionalDouble.empty());
        try {
          renderPass2.setPipeline(a);
          renderPass2.setVertexBuffer(0, g);
          renderPass2.bindTexture("Sampler0", l[i4], class_12137);
          RenderSystem.bindDefaultUniforms(renderPass2);
          renderPass2.setUniform("DynamicTransforms", gpuBufferSlice);
          renderPass2.setUniform("BlurData", f);
          renderPass2.draw(0, 6);
          if (renderPass2 != null)
            renderPass2.close(); 
        } catch (Throwable throwable1) {
          if (renderPass2 != null)
            try {
              renderPass2.close();
            } catch (Throwable throwable2) {
              throwable1.addSuppressed(throwable2);
            }  
          throw throwable1;
        } 
      } 
      q = i3 % 2;
      p = l;
      r = paramFloat6;
    } 
    float[] arrayOfFloat2 = { paramFloat5, paramFloat5, paramFloat5, paramFloat5 };
    m = TimeUtil.getFixedScaledWidth();
    i2 = TimeUtil.getFixedScaledHeight();
    float f = paramFloat7;
    float[] arrayOfFloat1 = arrayOfFloat2;
    int j = i2;
    int i = m;
    paramFloat4 = paramFloat4;
    paramFloat3 = paramFloat3;
    paramFloat2 = paramFloat2;
    throwable2 = throwable2;
    throwable1 = throwable1;
    h.clear();
    h.putFloat(throwable1.m00()).putFloat(throwable1.m01()).putFloat(throwable1.m02()).putFloat(throwable1.m03());
    h.putFloat(throwable1.m10()).putFloat(throwable1.m11()).putFloat(throwable1.m12()).putFloat(throwable1.m13());
    h.putFloat(throwable1.m20()).putFloat(throwable1.m21()).putFloat(throwable1.m22()).putFloat(throwable1.m23());
    h.putFloat(throwable1.m30()).putFloat(throwable1.m31()).putFloat(throwable1.m32()).putFloat(throwable1.m33());
    h.putFloat(throwable2).putFloat(paramFloat2).putFloat(paramFloat3).putFloat(paramFloat4);
    h.putFloat(i).putFloat(j).putFloat(0.0F).putFloat(0.0F);
    h.putFloat(i).putFloat(j).putFloat(1.0F).putFloat(0.0F);
    h.putFloat(arrayOfFloat1[0]).putFloat(arrayOfFloat1[1]).putFloat(arrayOfFloat1[2]).putFloat(arrayOfFloat1[3]);
    h.putFloat(f).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    h.flip();
    a();
    commandEncoder.writeToBuffer(f.slice(), h);
    RenderPass renderPass = commandEncoder.createRenderPass(() -> "water:blur_final", class_310.method_1522().method_71639(), OptionalInt.empty(), class_310.method_1522().method_71640(), OptionalDouble.of(1.0D));
    try {
      TimeUtil.applyScissor(renderPass);
      renderPass.setPipeline(b);
      renderPass.setVertexBuffer(0, g);
      renderPass.bindTexture("Sampler0", l[q], class_12137);
      RenderSystem.bindDefaultUniforms(renderPass);
      renderPass.setUniform("DynamicTransforms", gpuBufferSlice);
      renderPass.setUniform("BlurData", f);
      renderPass.draw(0, 6);
      if (renderPass != null) {
        renderPass.close();
        return;
      } 
    } catch (Throwable throwable) {
      if (renderPass != null)
        try {
          renderPass.close();
        } catch (Throwable throwable3) {
          throwable.addSuppressed(throwable3);
        }  
      throw throwable;
    } 
  }
  
  private static void a(int paramInt1, int paramInt2, int paramInt3, int paramInt4, float paramFloat1, float paramFloat2) {
    h.clear();
    for (byte b = 0; b < 16; b++)
      h.putFloat(0.0F); 
    h.putFloat(0.0F).putFloat(0.0F).putFloat(paramInt1).putFloat(paramInt2);
    h.putFloat(paramInt1).putFloat(paramInt2).putFloat(1.0F).putFloat(paramFloat1);
    h.putFloat(paramInt3).putFloat(paramInt4).putFloat(1.0F).putFloat(paramFloat2);
    h.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    h.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
    h.flip();
    a();
  }
  
  private static void a() {
    int i = h.remaining();
    if (f == null || f.size() < i) {
      if (f != null)
        f.close(); 
      f = RenderSystem.getDevice().createBuffer(() -> "water:blur_uniform", 136, i);
    } 
  }
  
  public static GpuTextureView getBlurTextureView() {
    return (!o || l[q] == null) ? null : l[q];
  }
  
  public static void shutdown() {
    if (f != null) {
      f.close();
      f = null;
    } 
    if (g != null) {
      g.close();
      g = null;
    } 
    if (h != null) {
      MemoryUtil.memFree(h);
      h = null;
    } 
    if (j != null) {
      j.close();
      j = null;
    } 
    if (i != null) {
      i.close();
      i = null;
    } 
    for (byte b = 0; b < 2; b++) {
      if (l[b] != null) {
        l[b].close();
        l[b] = null;
      } 
      if (k[b] != null) {
        k[b].close();
        k[b] = null;
      } 
    } 
    m = 0;
    n = 0;
    o = false;
    p = -1L;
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
      if (!((Boolean)Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass().getDeclaredMethod("validate", new Class[0]).invoke(Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0])).booleanValue())
        System.exit(1); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\SettingSlider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */