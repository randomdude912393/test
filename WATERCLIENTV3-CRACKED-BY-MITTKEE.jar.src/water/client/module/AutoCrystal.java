package water.client.module;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2818;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class AutoCrystal extends Module {
  private final Setting<Double> a = new Setting("Alpha", Double.valueOf(125.0D), Double.valueOf(0.0D), Double.valueOf(255.0D));
  
  private final Setting<Boolean> d = new Setting("Tracers", Boolean.TRUE);
  
  private final Setting<Double> e = new Setting("Tracer Width", Double.valueOf(2.0D), Double.valueOf(0.5D), Double.valueOf(10.0D));
  
  private final Setting<Boolean> f = new Setting("Chests", Boolean.TRUE);
  
  private final Setting<Boolean> g = new Setting("Ender chests", Boolean.TRUE);
  
  private final Setting<Boolean> h = new Setting("Spawners", Boolean.TRUE);
  
  private final Setting<Boolean> i = new Setting("Shulker boxes", Boolean.TRUE);
  
  private final Setting<Boolean> j = new Setting("Furnaces", Boolean.TRUE);
  
  private final Setting<Boolean> k = new Setting("Barrels", Boolean.TRUE);
  
  private final Setting<Boolean> l = new Setting("Enchanting tables", Boolean.TRUE);
  
  private final Setting<Boolean> m = new Setting("Pistons", Boolean.TRUE);
  
  private final Setting<Boolean> n = new Setting("Hoppers", Boolean.FALSE);
  
  private final Setting<Color> o = new Setting("Chest color", new Color(156, 91, 0));
  
  private final Setting<Color> p = new Setting("Trapped chest", new Color(200, 91, 0));
  
  private final Setting<Color> q = new Setting("Ender chest", new Color(117, 0, 255));
  
  private final Setting<Color> r = new Setting("Spawner", new Color(138, 126, 166));
  
  private final Setting<Color> s = new Setting("Shulker", new Color(134, 0, 158));
  
  private final Setting<Color> t = new Setting("Furnace", new Color(125, 125, 125));
  
  private final Setting<Color> u = new Setting("Barrel", new Color(255, 140, 140));
  
  private final Setting<Color> v = new Setting("Enchant", new Color(80, 80, 255));
  
  private final Setting<Color> w = new Setting("Piston", new Color(35, 226, 0));
  
  private final Setting<Color> x = new Setting("Hopper", new Color(100, 200, 255));
  
  public AutoCrystal() {
    super("Storage ESP", Category.RENDER);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
    addSetting(this.j);
    addSetting(this.k);
    addSetting(this.l);
    addSetting(this.m);
    addSetting(this.n);
    addSetting(this.o);
    addSetting(this.p);
    addSetting(this.q);
    addSetting(this.r);
    addSetting(this.s);
    addSetting(this.t);
    addSetting(this.u);
    addSetting(this.v);
    addSetting(this.w);
    addSetting(this.x);
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_2432 = ShaderUtil.getCameraPos(class_4184);
    class_243 class_2433 = ShaderUtil.getCameraForward(class_4184);
    class_243 class_2431 = ShaderUtil.getCameraRight(class_4184);
    class_243 class_2434 = ShaderUtil.getCameraUp(class_2433, class_2431);
    class_243 class_2435 = class_2433.method_1021(150.0D);
    paramclass_4587.method_22903();
    ArrayList<a> arrayList = new ArrayList();
    int i = mc.field_1690.method_38521();
    class_1923 class_1923 = mc.field_1724.method_31476();
    for (int j = -i; j <= i; j++) {
      for (int k = -i; k <= i; k++) {
        class_2818 class_2818;
        if ((class_2818 = mc.field_1687.method_2935().method_12126(class_1923.field_9181 + j, class_1923.field_9180 + k, false)) != null)
          for (class_2586 class_25861 : class_2818.method_12214().values()) {
            int n;
            byte b = ((n = (int)Math.round(((Double)this.a.getValue()).doubleValue())) < 0) ? 0 : ((n > 255) ? 255 : n);
            class_2586 class_25862 = class_25861;
            AutoCrystal autoCrystal = this;
            Color color3 = null;
            if (class_25862 instanceof net.minecraft.class_2646 && ((Boolean)autoCrystal.f.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.p.getValue();
            } else if (class_25862 instanceof net.minecraft.class_2595 && ((Boolean)autoCrystal.f.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.o.getValue();
            } else if (class_25862 instanceof net.minecraft.class_2611 && ((Boolean)autoCrystal.g.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.q.getValue();
            } else if (class_25862 instanceof net.minecraft.class_2636 && ((Boolean)autoCrystal.h.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.r.getValue();
            } else if (class_25862 instanceof net.minecraft.class_2627 && ((Boolean)autoCrystal.i.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.s.getValue();
            } else if ((class_25862 instanceof net.minecraft.class_3866 || class_25862 instanceof net.minecraft.class_3720 || class_25862 instanceof net.minecraft.class_3723) && ((Boolean)autoCrystal.j.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.t.getValue();
            } else if (class_25862 instanceof net.minecraft.class_3719 && ((Boolean)autoCrystal.k.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.u.getValue();
            } else if (class_25862 instanceof net.minecraft.class_2605 && ((Boolean)autoCrystal.l.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.v.getValue();
            } else if (class_25862 instanceof net.minecraft.class_2669 && ((Boolean)autoCrystal.m.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.w.getValue();
            } else if (class_25862 instanceof net.minecraft.class_2614 && ((Boolean)autoCrystal.n.getValue()).booleanValue()) {
              color3 = (Color)autoCrystal.x.getValue();
            } 
            int m = b;
            Color color1 = color3;
            m = Math.max(0, Math.min(255, Math.round(color1.getAlpha() / 255.0F * m)));
            Color color2;
            if ((color2 = (color3 != null) ? new Color(color1.getRed(), color1.getGreen(), color1.getBlue(), m) : new Color(255, 255, 255, 0)).getAlpha() != 0) {
              class_2338 class_23381;
              double d1 = (class_23381 = class_25861.method_11016()).method_10263() - class_2432.field_1352;
              double d2 = class_23381.method_10264() - class_2432.field_1351;
              double d3 = class_23381.method_10260() - class_2432.field_1350;
              arrayList.add(new a(d1, d2, d3, color2));
            } 
          }  
      } 
    } 
    if (arrayList.isEmpty()) {
      paramclass_4587.method_22909();
      return;
    } 
    class_2338 class_2338 = class_2338.method_49638((class_2374)mc.field_1724.method_33571());
    class_3610 class_3610;
    boolean bool1 = (class_3610 = mc.field_1687.method_8316(class_2338)).method_15767(class_3486.field_15517);
    boolean bool2 = class_3610.method_15767(class_3486.field_15518);
    for (a a : arrayList) {
      Color color1 = bool1 ? a(a.d, 0.247F, 0.463F, 0.894F) : (bool2 ? a(a.d, 1.0F, 0.3F, 0.0F) : a.d);
      Color color2 = new Color(color1.getRed(), color1.getGreen(), color1.getBlue(), 255);
      ShaderUtil.renderOutlineBox(paramclass_4587, a.a + 0.0625D, a.b, a.c + 0.0625D, a.a + 0.9375D, a.b + 0.875D, a.c + 0.9375D, color2);
      ShaderUtil.renderFilledBox(paramclass_4587, a.a + 0.0625D, a.b, a.c + 0.0625D, a.a + 0.9375D, a.b + 0.875D, a.c + 0.9375D, color1);
    } 
    if (((Boolean)this.d.getValue()).booleanValue()) {
      ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
      Iterator<a> iterator = arrayList.iterator();
      while (iterator.hasNext()) {
        a a;
        class_243 class_243 = ShaderUtil.getSpreadTracerEnd((a = iterator.next()).a + 0.5D, a.b + 0.5D, a.c + 0.5D, class_2433, class_2431, class_2434, 24.0D, 2.75D);
        Color color = bool1 ? a(a.d, 0.247F, 0.463F, 0.894F) : (bool2 ? a(a.d, 1.0F, 0.3F, 0.0F) : a.d);
        b.renderLine(color, class_2435, class_243, ((Double)this.e.getValue()).floatValue());
      } 
      b.flush();
    } 
    paramclass_4587.method_22909();
  }
  
  private static Color a(Color paramColor, float paramFloat1, float paramFloat2, float paramFloat3) {
    int i = Math.min(255, (int)(paramColor.getRed() / Math.max(0.01F, paramFloat1)));
    int j = Math.min(255, (int)(paramColor.getGreen() / Math.max(0.01F, paramFloat2)));
    int k = Math.min(255, (int)(paramColor.getBlue() / Math.max(0.01F, paramFloat3)));
    return new Color(i, j, k, paramColor.getAlpha());
  }
  
  public static String a() {
    return "_";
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
  
  private static class a {
    double a;
    
    double b;
    
    double c;
    
    Color d;
    
    a(double param1Double1, double param1Double2, double param1Double3, Color param1Color) {
      this.a = param1Double1;
      this.b = param1Double2;
      this.c = param1Double3;
      this.d = param1Color;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\AutoCrystal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */