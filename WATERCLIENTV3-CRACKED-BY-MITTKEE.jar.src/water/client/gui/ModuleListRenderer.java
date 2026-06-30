package water.client.gui;

import com.mojang.authlib.GameProfile;
import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import water.client.ConfigSerializer;
import water.client.Module;
import water.client.PlayerUtility;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class ModuleListRenderer extends Module {
  private final Setting<Double> a = new Setting("Alpha", Double.valueOf(100.0D), Double.valueOf(0.0D), Double.valueOf(255.0D));
  
  private final Setting<Double> d = new Setting("Range", Double.valueOf(256.0D), Double.valueOf(16.0D), Double.valueOf(512.0D));
  
  private final Setting<Boolean> e = new Setting("Tracers", Boolean.FALSE);
  
  private final Setting<Color> f = new Setting("Outline color", new Color(255, 0, 0));
  
  private final Setting<Color> g = new Setting("Fill color", new Color(255, 0, 0));
  
  private final Setting<Color> h = new Setting("Tracer color", new Color(255, 0, 0));
  
  public ModuleListRenderer() {
    super("Player ESP", Category.RENDER);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_2432;
    double d1 = (class_2432 = ShaderUtil.getCameraPos(class_4184)).field_1352;
    double d2 = class_2432.field_1351;
    double d3 = class_2432.field_1350;
    double d4 = ((Double)this.d.getValue()).doubleValue() * ((Double)this.d.getValue()).doubleValue();
    int i = ((i = (int)Math.round(((Double)this.a.getValue()).doubleValue())) < 0) ? 0 : ((i > 255) ? 255 : i);
    boolean bool = ((Boolean)this.e.getValue()).booleanValue();
    Color color1 = a((Color)this.f.getValue(), i);
    Color color2 = a((Color)this.g.getValue(), Math.max(0, i / 3));
    Color color3 = bool ? a((Color)this.h.getValue(), 255) : null;
    class_243 class_2433 = bool ? ShaderUtil.getCameraForward(class_4184) : null;
    class_243 class_2431 = bool ? ShaderUtil.getCameraRight(class_4184) : null;
    class_243 class_2434 = bool ? ShaderUtil.getCameraUp(class_2433, class_2431) : null;
    class_243 class_2435 = bool ? class_2433.method_1021(150.0D) : null;
    ArrayList<a> arrayList = new ArrayList();
    Iterator<class_1657> iterator = mc.field_1687.method_18456().iterator();
    while (iterator.hasNext()) {
      class_1657 class_1657;
      if ((class_1657 = iterator.next()) != mc.field_1724 && class_1657.method_5805() && !class_1657.method_7325() && !class_1657.method_5756((class_1657)mc.field_1724)) {
        boolean bool1 = (PlayerUtility.isEspColor() && PlayerUtility.isFriend(a(class_1657))) ? true : false;
        class_243 class_243;
        double d5 = (class_243 = a(class_1657, paramFloat)).field_1352;
        double d6 = class_243.field_1351;
        double d7 = class_243.field_1350;
        double d8 = d5 - d1;
        double d9 = d6 - d2;
        double d10 = d7 - d3;
        if (d8 * d8 + d9 * d9 + d10 * d10 <= d4) {
          Color color4;
          Color color5;
          Color color6;
          if (bool1) {
            Color color;
            color4 = a(color = PlayerUtility.getColor(), i);
            color5 = a(color, Math.max(0, i / 3));
            color6 = bool ? a(color, 255) : null;
          } else {
            color4 = color1;
            color5 = color2;
            color6 = color3;
          } 
          double d11 = class_1657.method_17681() / 2.0D;
          double d12 = class_1657.method_17682();
          double d13 = d9 + class_1657.method_17682() * 0.5D;
          arrayList.add(new a(d8, d9, d10, d13, d11, d12, color4, color5, color6));
        } 
      } 
    } 
    if (arrayList.isEmpty())
      return; 
    paramclass_4587.method_22903();
    ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
    Iterator<a> iterator1 = arrayList.iterator();
    while (iterator1.hasNext()) {
      a a;
      if ((a = iterator1.next()).j) {
        b.renderOutlineBox(a.a - a.e, a.b, a.c - a.e, a.a + a.e, a.b + a.f, a.c + a.e, a.g);
        b.renderFilledBox(a.a - a.e, a.b, a.c - a.e, a.a + a.e, a.b + a.f, a.c + a.e, a.h);
      } 
    } 
    b.flush();
    if (bool) {
      ShaderUtil.b b1 = ShaderUtil.beginWorldBatch(paramclass_4587);
      Iterator<a> iterator2 = arrayList.iterator();
      while (iterator2.hasNext()) {
        a a;
        if ((a = iterator2.next()).i != null) {
          class_243 class_243 = ShaderUtil.getSpreadTracerEnd(a.a, a.d, a.c, class_2433, class_2431, class_2434, 24.0D, 2.75D);
          b1.renderLine(a.i, class_2435, class_243, ConfigSerializer.tracerLineWidth());
        } 
      } 
      b1.flush();
    } 
    paramclass_4587.method_22909();
  }
  
  private static Color a(Color paramColor, int paramInt) {
    paramInt = Math.max(0, Math.min(255, Math.round(paramColor.getAlpha() / 255.0F * paramInt)));
    return new Color(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), paramInt);
  }
  
  private static class_243 a(class_1657 paramclass_1657, float paramFloat) {
    try {
      return paramclass_1657.method_30950(paramFloat);
    } catch (Throwable throwable) {
      double d1 = class_3532.method_16436(paramFloat, paramclass_1657.field_6038, paramclass_1657.method_23317());
      double d2 = class_3532.method_16436(paramFloat, paramclass_1657.field_5971, paramclass_1657.method_23318());
      double d3 = class_3532.method_16436(paramFloat, paramclass_1657.field_5989, paramclass_1657.method_23321());
      return new class_243(d1, d2, d3);
    } 
  }
  
  private static String a(class_1657 paramclass_1657) {
    if (paramclass_1657 == null)
      return ""; 
    try {
      GameProfile gameProfile;
      if ((gameProfile = paramclass_1657.method_7334()) != null) {
        try {
          Object object;
          if (object = gameProfile.getClass().getMethod("getName", new Class[0]).invoke(gameProfile, new Object[0]) instanceof String && !(object = object).isBlank())
            return (String)object; 
        } catch (Throwable throwable) {}
        try {
          Object object;
          if (object = gameProfile.getClass().getMethod("name", new Class[0]).invoke(gameProfile, new Object[0]) instanceof String && !(object = object).isBlank())
            return (String)object; 
        } catch (Throwable throwable) {}
      } 
    } catch (Throwable throwable) {}
    return paramclass_1657.method_5477().getString();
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
    
    final Color g;
    
    final Color h;
    
    final Color i;
    
    final boolean j;
    
    a(double param1Double1, double param1Double2, double param1Double3, double param1Double4, double param1Double5, double param1Double6, Color param1Color1, Color param1Color2, Color param1Color3) {
      this.a = param1Double1;
      this.b = param1Double2;
      this.c = param1Double3;
      this.d = param1Double4;
      this.e = param1Double5;
      this.f = param1Double6;
      this.g = param1Color1;
      this.h = param1Color2;
      this.i = param1Color3;
      this.j = true;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\ModuleListRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */