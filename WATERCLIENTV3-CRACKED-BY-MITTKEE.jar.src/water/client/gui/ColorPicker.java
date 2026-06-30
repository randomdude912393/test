package water.client.gui;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import water.client.ConfigSerializer;
import water.client.Module;
import water.client.setting.EntityTypeSetting;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class ColorPicker extends Module {
  private final EntityTypeSetting a = new EntityTypeSetting("Mobs", new net.minecraft.class_1299[0]);
  
  private final Setting<Double> d = new Setting("Alpha", Double.valueOf(100.0D), Double.valueOf(0.0D), Double.valueOf(255.0D));
  
  private final Setting<Double> e = new Setting("Range", Double.valueOf(128.0D), Double.valueOf(16.0D), Double.valueOf(512.0D));
  
  private final Setting<Boolean> f = new Setting("Tracers", Boolean.FALSE);
  
  private final Setting<Color> g = new Setting("Outline color", new Color(255, 80, 80));
  
  private final Setting<Color> h = new Setting("Fill color", new Color(255, 80, 80));
  
  private final Setting<Color> i = new Setting("Tracer color", new Color(255, 80, 80));
  
  public ColorPicker() {
    super("Mob ESP", Category.RENDER);
    addSetting((Setting)this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    Set<?> set;
    if ((set = this.a.getSelectedMobs()).isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_2432;
    double d1 = (class_2432 = ShaderUtil.getCameraPos(class_4184)).field_1352;
    double d2 = class_2432.field_1351;
    double d3 = class_2432.field_1350;
    double d4 = ((Double)this.e.getValue()).doubleValue() * ((Double)this.e.getValue()).doubleValue();
    int i = (int)Math.round(((Double)this.d.getValue()).doubleValue());
    i = Math.max(0, Math.min(255, i));
    boolean bool = ((Boolean)this.f.getValue()).booleanValue();
    Color color2 = a((Color)this.g.getValue(), i);
    Color color1 = a((Color)this.h.getValue(), Math.max(0, i / 3));
    Color color3 = bool ? a((Color)this.i.getValue(), 255) : null;
    class_243 class_2433 = bool ? ShaderUtil.getCameraForward(class_4184) : null;
    class_243 class_2431 = bool ? ShaderUtil.getCameraRight(class_4184) : null;
    class_243 class_2434 = bool ? ShaderUtil.getCameraUp(class_2433, class_2431) : null;
    class_243 class_2435 = bool ? class_2433.method_1021(150.0D) : null;
    ArrayList<a> arrayList = new ArrayList();
    Iterator<class_1297> iterator = mc.field_1687.method_18112().iterator();
    while (iterator.hasNext()) {
      class_1297 class_1297;
      if ((class_1297 = iterator.next()) != mc.field_1724 && !(class_1297 instanceof net.minecraft.class_1657) && class_1297 instanceof net.minecraft.class_1309 && class_1297.method_5805() && set.contains(class_1297.method_5864())) {
        class_243 class_243;
        double d5 = (class_243 = a(class_1297, paramFloat)).field_1352 - d1;
        double d6 = class_243.field_1351 - d2;
        double d7 = class_243.field_1350 - d3;
        if (d5 * d5 + d6 * d6 + d7 * d7 <= d4) {
          double d8 = class_1297.method_17681() / 2.0D;
          double d9 = class_1297.method_17682();
          double d10 = d6 + d9 * 0.5D;
          arrayList.add(new a(d5, d6, d7, d10, d8, d9));
        } 
      } 
    } 
    if (arrayList.isEmpty())
      return; 
    paramclass_4587.method_22903();
    ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
    for (a a : arrayList) {
      b.renderOutlineBox(a.a - a.e, a.b, a.c - a.e, a.a + a.e, a.b + a.f, a.c + a.e, color2);
      b.renderFilledBox(a.a - a.e, a.b, a.c - a.e, a.a + a.e, a.b + a.f, a.c + a.e, color1);
    } 
    b.flush();
    if (bool) {
      ShaderUtil.b b1 = ShaderUtil.beginWorldBatch(paramclass_4587);
      Iterator<a> iterator1 = arrayList.iterator();
      while (iterator1.hasNext()) {
        a a;
        class_243 class_243 = ShaderUtil.getSpreadTracerEnd((a = iterator1.next()).a, a.d, a.c, class_2433, class_2431, class_2434, 24.0D, 2.75D);
        b1.renderLine(color3, class_2435, class_243, ConfigSerializer.tracerLineWidth());
      } 
      b1.flush();
    } 
    paramclass_4587.method_22909();
  }
  
  private static Color a(Color paramColor, int paramInt) {
    paramInt = Math.max(0, Math.min(255, Math.round(paramColor.getAlpha() / 255.0F * paramInt)));
    return new Color(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), paramInt);
  }
  
  private static class_243 a(class_1297 paramclass_1297, float paramFloat) {
    try {
      return paramclass_1297.method_30950(paramFloat);
    } catch (Throwable throwable) {
      double d1 = class_3532.method_16436(paramFloat, paramclass_1297.field_6038, paramclass_1297.method_23317());
      double d2 = class_3532.method_16436(paramFloat, paramclass_1297.field_5971, paramclass_1297.method_23318());
      double d3 = class_3532.method_16436(paramFloat, paramclass_1297.field_5989, paramclass_1297.method_23321());
      return new class_243(d1, d2, d3);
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
  
  static {
    try {
      if (!((Boolean)Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass().getDeclaredMethod("validate", new Class[0]).invoke(Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0])).booleanValue())
        System.exit(1); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static final class a {
    final double a;
    
    final double b;
    
    final double c;
    
    final double d;
    
    final double e;
    
    final double f;
    
    a(double param1Double1, double param1Double2, double param1Double3, double param1Double4, double param1Double5, double param1Double6) {
      this.a = param1Double1;
      this.b = param1Double2;
      this.c = param1Double3;
      this.d = param1Double4;
      this.e = param1Double5;
      this.f = param1Double6;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\ColorPicker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */