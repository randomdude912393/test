package water.client.module;

import com.water.module.Category;
import java.awt.Color;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.lwjgl.opengl.GL11;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class RadiusDebug extends Module {
  private final Setting<Float> a = new Setting("Scan Radius", Float.valueOf(3.0F), Float.valueOf(1.0F), Float.valueOf(16.0F));
  
  private final Setting<Float> d = new Setting("KOLISION", Float.valueOf(1.0F), Float.valueOf(1.0F), Float.valueOf(10.0F));
  
  private final Setting<Color> e = new Setting("Color", new Color(160, 50, 255, 60));
  
  private final Setting<Float> f = new Setting("Fill Alpha", Float.valueOf(60.0F), Float.valueOf(0.0F), Float.valueOf(255.0F));
  
  private final Setting<Float> g = new Setting("Line Alpha", Float.valueOf(180.0F), Float.valueOf(0.0F), Float.valueOf(255.0F));
  
  private final Map<class_1923, Integer> h = new ConcurrentHashMap<>();
  
  private int i = 0;
  
  public RadiusDebug() {
    super("RadiusDebug", Category.DONUT);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
  }
  
  public final void onEnable() {
    this.h.clear();
    this.i = 0;
  }
  
  public final void onDisable() {
    this.h.clear();
    this.i = 0;
  }
  
  public final void onTick() {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    class_1923 class_1923 = mc.field_1724.method_31476();
    int i;
    int j;
    int k = ((i = ((Float)this.a.getValue()).intValue()) * 2 + 1) * (j = (i = ((Float)this.a.getValue()).intValue()) * 2 + 1);
    int m = ((Float)this.d.getValue()).intValue() * 40;
    this.h.keySet().removeIf(paramclass_19232 -> (Math.abs(paramclass_19232.field_9181 - paramclass_19231.field_9181) > paramInt + 4 || Math.abs(paramclass_19232.field_9180 - paramclass_19231.field_9180) > paramInt + 4));
    for (byte b = 0; b < 8; b++) {
      int n = this.i % k;
      this.i = (this.i + 1) % k;
      int i1 = n % j - i;
      n = n / j - i;
      i1 = class_1923.field_9181 + i1;
      n = class_1923.field_9180 + n;
      class_1923 class_19231 = new class_1923(i1, n);
      class_2818 class_2818;
      if ((class_2818 = mc.field_1687.method_2935().method_12126(i1, n, false)) != null && !class_2818.method_12223() && (i1 = a(class_2818)) >= m) {
        boolean bool = false;
        class_1923 class_19232 = null;
        Iterator<Map.Entry> iterator = this.h.entrySet().iterator();
        while (iterator.hasNext()) {
          Map.Entry entry;
          if (Math.abs(((class_1923)(entry = iterator.next()).getKey()).field_9181 - class_19231.field_9181) <= 8 && Math.abs(((class_1923)entry.getKey()).field_9180 - class_19231.field_9180) <= 8) {
            if (i1 > ((Integer)entry.getValue()).intValue()) {
              class_19232 = (class_1923)entry.getKey();
              break;
            } 
            bool = true;
            break;
          } 
        } 
        if (class_19232 != null) {
          this.h.remove(class_19232);
          this.h.put(class_19231, Integer.valueOf(i1));
        } else if (!bool) {
          this.h.put(class_19231, Integer.valueOf(i1));
        } 
      } 
    } 
    this.h.entrySet().removeIf(paramEntry -> (((Integer)paramEntry.getValue()).intValue() < paramInt));
  }
  
  private boolean a(class_2680 paramclass_2680) {
    return (paramclass_2680.method_27852(class_2246.field_27159) || paramclass_2680.method_27852(class_2246.field_27160) || paramclass_2680.method_27852(class_2246.field_27161) || paramclass_2680.method_27852(class_2246.field_27162) || paramclass_2680.method_27852(class_2246.field_27163) || paramclass_2680.method_27852(class_2246.field_27164));
  }
  
  private int a(class_2818 paramclass_2818) {
    byte b1 = 0;
    class_2826[] arrayOfClass_2826;
    int i = (arrayOfClass_2826 = paramclass_2818.method_12006()).length;
    for (byte b2 = 0; b2 < i; b2++) {
      class_2826 class_2826;
      if ((class_2826 = arrayOfClass_2826[b2]) != null && !class_2826.method_38292() && class_2826.method_19523(this::a))
        for (byte b = 0; b < 16; b++) {
          for (byte b3 = 0; b3 < 16; b3++) {
            for (byte b4 = 0; b4 < 16; b4++) {
              if (a(class_2826.method_12254(b, b4, b3)))
                b1++; 
            } 
          } 
        }  
    } 
    return b1;
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null || this.h.isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_243 = ShaderUtil.getCameraPos(class_4184);
    Color color1 = (Color)this.e.getValue();
    Color color2 = new Color(color1.getRed(), color1.getGreen(), color1.getBlue(), Math.min(255, Math.max(0, ((Float)this.f.getValue()).intValue())));
    color1 = new Color(color1.getRed(), color1.getGreen(), color1.getBlue(), Math.min(255, Math.max(0, ((Float)this.g.getValue()).intValue())));
    paramclass_4587.method_22903();
    GL11.glDisable(2929);
    ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
    for (class_1923 class_1923 : this.h.keySet()) {
      double d1 = 49.0D - class_243.field_1351 - 0.05D;
      double d2 = 49.0D - class_243.field_1351 + 0.05D;
      for (byte b1 = -1; b1 <= 2; b1++) {
        for (byte b2 = -1; b2 <= 2; b2++) {
          class_1923 class_19231;
          double d3 = (class_19231 = new class_1923(class_1923.field_9181 + b1, class_1923.field_9180 + b2)).method_8326() - class_243.field_1352;
          double d4 = class_19231.method_8328() - class_243.field_1350;
          double d5 = class_19231.method_8327() - class_243.field_1352 + 1.0D;
          double d6 = class_19231.method_8329() - class_243.field_1350 + 1.0D;
          b.renderFilledBox(d3, d1, d4, d5, d2, d6, color2);
          b.renderOutlineBox(d3, d1, d4, d5, d2, d6, color1);
        } 
      } 
    } 
    b.flush();
    GL11.glEnable(2929);
    paramclass_4587.method_22909();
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\RadiusDebug.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */