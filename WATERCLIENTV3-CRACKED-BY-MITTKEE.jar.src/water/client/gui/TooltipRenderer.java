package water.client.gui;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class TooltipRenderer extends Module {
  private final Setting<Float> a = new Setting("Lifetime (s)", Float.valueOf(1.5F), Float.valueOf(0.1F), Float.valueOf(5.0F));
  
  private final Setting<Float> d = new Setting("Start Radius", Float.valueOf(0.55F), Float.valueOf(0.1F), Float.valueOf(3.0F));
  
  private final Setting<Float> e = new Setting("End Radius", Float.valueOf(1.8F), Float.valueOf(0.2F), Float.valueOf(6.0F));
  
  private final Setting<Float> f = new Setting("Line Width", Float.valueOf(2.0F), Float.valueOf(0.5F), Float.valueOf(6.0F));
  
  private final Setting<Color> g = new Setting("Color", new Color(120, 220, 255, 255));
  
  private final Setting<Boolean> h = new Setting("Glow Mode", Boolean.FALSE);
  
  private final Setting<Boolean> i = new Setting("Glow Filled", Boolean.FALSE);
  
  private final List<a> j = new ArrayList<>();
  
  private boolean k = true;
  
  private double l = 0.0D;
  
  private double m = 0.0D;
  
  private double n = 0.0D;
  
  public TooltipRenderer() {
    super("JumpCircles", Category.RENDER);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
  }
  
  public final void onEnable() {
    this.j.clear();
    this.k = true;
  }
  
  public final void onDisable() {
    this.j.clear();
  }
  
  public final void onTick() {
    if (mc.field_1724 == null)
      return; 
    boolean bool;
    if (bool = mc.field_1724.method_24828()) {
      this.l = mc.field_1724.method_23317();
      this.m = mc.field_1724.method_23318();
      this.n = mc.field_1724.method_23321();
    } 
    if (this.k && !bool && (mc.field_1724.method_18798()).field_1351 > 0.0D)
      this.j.add(new a(this.l, this.m + 0.02D, this.n, System.currentTimeMillis())); 
    this.k = bool;
    long l1 = System.currentTimeMillis();
    long l2 = (long)(((Float)this.a.getValue()).floatValue() * 1000.0F);
    Iterator<a> iterator = this.j.iterator();
    while (iterator.hasNext()) {
      if (l1 - ((a)iterator.next()).d >= l2)
        iterator.remove(); 
    } 
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null || this.j.isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_243 = ShaderUtil.getCameraPos(class_4184);
    long l1 = System.currentTimeMillis();
    long l2 = (long)(((Float)this.a.getValue()).floatValue() * 1000.0F);
    double d1 = ((Float)this.d.getValue()).floatValue();
    double d2 = ((Float)this.e.getValue()).floatValue();
    float f = ((Float)this.f.getValue()).floatValue();
    Color color;
    int i = (color = (Color)this.g.getValue()).getAlpha();
    paramclass_4587.method_22903();
    ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
    for (a a : this.j) {
      float f1;
      if ((f1 = (float)(l1 - a.d) / (float)l2) < 0.0F)
        f1 = 0.0F; 
      if (f1 > 1.0F)
        f1 = 1.0F; 
      f1 = 1.0F - (1.0F - f1) * (1.0F - f1) * (1.0F - f1);
      double d = d1 + (d2 - d1) * f1;
      int j;
      if ((j = (int)(i * (1.0F - f1))) > 0) {
        Color color1 = new Color(color.getRed(), color.getGreen(), color.getBlue(), j);
        double d3 = a.a - class_243.field_1352;
        double d4 = a.b - class_243.field_1351;
        double d5 = a.c - class_243.field_1350;
        class_243[] arrayOfClass_243 = new class_243[129];
        int k;
        for (k = 0; k <= 128; k++) {
          double d6 = 6.283185307179586D * k / 128.0D;
          arrayOfClass_243[k] = new class_243(d3 + Math.cos(d6) * d, d4, d5 + Math.sin(d6) * d);
        } 
        if (((Boolean)this.i.getValue()).booleanValue()) {
          k = color.getRed();
          int m = color.getGreen();
          int n = color.getBlue();
          float f2 = f * 8.0F;
          for (byte b1 = 1; b1 <= 32; b1++) {
            double d6 = b1 / 32.0D;
            double d7;
            if ((d7 = d * (1.0D - d6)) >= 0.05D) {
              int i1 = Math.max(1, (int)(j * (1.0D - d6 * 0.6D) * 0.55D));
              Color color2 = new Color(k, m, n, i1);
              class_243[] arrayOfClass_2431 = new class_243[129];
              for (byte b2 = 0; b2 <= ''; b2++) {
                double d8 = 6.283185307179586D * b2 / 128.0D;
                arrayOfClass_2431[b2] = new class_243(d3 + Math.cos(d8) * d7, d4, d5 + Math.sin(d8) * d7);
              } 
              a(b, arrayOfClass_2431, color2, f2);
            } 
          } 
        } 
        if (((Boolean)this.h.getValue()).booleanValue()) {
          k = color.getRed();
          int m = color.getGreen();
          int n = color.getBlue();
          color1 = new Color(k, m, n, Math.max(1, j / 16));
          Color color2 = new Color(k, m, n, Math.max(1, j / 12));
          Color color3 = new Color(k, m, n, Math.max(1, j / 9));
          Color color5 = new Color(k, m, n, Math.max(1, j / 6));
          Color color6 = new Color(k, m, n, Math.max(1, j / 4));
          Color color7 = new Color(k, m, n, Math.max(1, j / 2));
          Color color8 = new Color(k, m, n, Math.min(255, (int)(j * 1.0F)));
          Color color4 = new Color(255, 255, 255, Math.min(255, (int)(j * 1.4F)));
          a(b, arrayOfClass_243, color1, f * 18.0F);
          a(b, arrayOfClass_243, color2, f * 14.0F);
          a(b, arrayOfClass_243, color3, f * 11.0F);
          a(b, arrayOfClass_243, color5, f * 8.5F);
          a(b, arrayOfClass_243, color6, f * 6.0F);
          a(b, arrayOfClass_243, color7, f * 4.0F);
          a(b, arrayOfClass_243, color8, f * 2.8F);
          a(b, arrayOfClass_243, color4, f * 1.6F);
          continue;
        } 
        a(b, arrayOfClass_243, color1, f);
      } 
    } 
    b.flush();
    paramclass_4587.method_22909();
  }
  
  private static void a(ShaderUtil.b paramb, class_243[] paramArrayOfclass_243, Color paramColor, float paramFloat) {
    for (byte b1 = 1; b1 < paramArrayOfclass_243.length; b1++)
      paramb.renderLine(paramColor, paramArrayOfclass_243[b1 - 1], paramArrayOfclass_243[b1], paramFloat); 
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
  
  private static final class a {
    final double a;
    
    final double b;
    
    final double c;
    
    final long d;
    
    a(double param1Double1, double param1Double2, double param1Double3, long param1Long) {
      this.a = param1Double1;
      this.b = param1Double2;
      this.c = param1Double3;
      this.d = param1Long;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\TooltipRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */