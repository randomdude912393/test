package water.client.module;

import com.water.module.Category;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_310;
import net.minecraft.class_332;
import water.client.ConfigSerializer;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.FontCache;
import water.client.util.TimeUtil;

public final class RegionMap extends Module {
  private final Setting<Double> a = new Setting("Cell Size", Double.valueOf(18.0D), Double.valueOf(8.0D), Double.valueOf(40.0D));
  
  private final Setting<Double> d = new Setting("Position X", Double.valueOf(10.0D), Double.valueOf(0.0D), Double.valueOf(10000.0D));
  
  private final Setting<Double> e = new Setting("Position Y", Double.valueOf(10.0D), Double.valueOf(0.0D), Double.valueOf(10000.0D));
  
  private final Setting<Boolean> f = new Setting("Show Grid", Boolean.TRUE);
  
  private final Setting<Boolean> g = new Setting("Show Labels", Boolean.TRUE);
  
  private final Setting<Boolean> h = new Setting("Show Coordinates", Boolean.TRUE);
  
  private final Setting<Boolean> i = new Setting("Show Player", Boolean.TRUE);
  
  private final Setting<Boolean> j = new Setting("Show Legend", Boolean.TRUE);
  
  private final a k = new a();
  
  private static final boolean l = a();
  
  public RegionMap() {
    super("Region Map", Category.RENDER);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
    addSetting(this.j);
  }
  
  public final void render(class_332 paramclass_332, class_310 paramclass_310) {
    if (!isEnabled())
      return; 
    if (paramclass_310.field_1724 == null || paramclass_310.field_1687 == null)
      return; 
    int i = ((Double)this.a.getValue()).intValue();
    int j = ((Double)this.d.getValue()).intValue();
    int k = ((Double)this.e.getValue()).intValue();
    int m = 9 * i;
    int n = ConfigSerializer.getAccentARGB();
    int i1 = ConfigSerializer.getBackgroundARGB();
    int i2 = m + 16;
    int i3 = 22 + m + 8;
    TimeUtil.drawRoundedRect(paramclass_332, j, k, i2, i3, 8.0F, i1, false);
    TimeUtil.drawOutline(paramclass_332, j, k, i2, i3, 8.0F, 1.0F, a(n, 0.45F), false);
    TimeUtil.drawRoundedRect(paramclass_332, j, k, i2, 22.0F, 8.0F, 8.0F, 0.0F, 0.0F, false, new int[] { a(i1) });
    FontCache.INSTANCE.drawString(paramclass_332, "Region Map", (j + 8), (k + 6), -1511950);
    paramclass_332.method_25294(j + 8, k + 22 - 1, j + i2 - 8, k + 22, a(n, 0.25F));
    i2 = j + 8;
    int i4 = k + 22;
    int i5;
    for (i5 = 0; i5 < 81; i5++) {
      b b;
      if ((b = this.k.a(i5)) != null) {
        int i6 = i5 % 9;
        int i7 = i5 / 9;
        i6 = i2 + i6 * i;
        i7 = i4 + i7 * i;
        int i8 = b.regionType();
        a a1 = this.k;
        Color color = (i8 >= 0 && i8 < a1.c.length) ? a1.c[i8] : Color.GRAY;
        paramclass_332.method_25294(i6 + 1, i7 + 1, i6 + i - 1, i7 + i - 1, 0xCC000000 | color.getRGB() & 0xFFFFFF);
      } 
    } 
    if (((Boolean)this.f.getValue()).booleanValue()) {
      i5 = a(-1, 0.12F);
      for (byte b = 0; b <= 9; b++) {
        paramclass_332.method_25294(i2 + b * i, i4, i2 + b * i + 1, i4 + m, i5);
        paramclass_332.method_25294(i2, i4 + b * i, i2 + m, i4 + b * i + 1, i5);
      } 
    } 
    if (((Boolean)this.g.getValue()).booleanValue() && i >= 14) {
      paramclass_332.method_51448().pushMatrix();
      paramclass_332.method_51448().scale(0.5F, 0.5F);
      for (i5 = 0; i5 < 81; i5++) {
        b b;
        if ((b = this.k.a(i5)) != null) {
          int i6 = i5 % 9;
          int i7 = i5 / 9;
          i6 = i2 + i6 * i;
          i7 = i4 + i7 * i;
          String str = String.valueOf(b.regionId());
          m = paramclass_310.field_1772.method_1727(str);
          Objects.requireNonNull(paramclass_310.field_1772);
          m = (int)((i6 + (i - m * 0.5F) / 2.0F) * 2.0F);
          i6 = (int)((i7 + (i - 4.5F) / 2.0F) * 2.0F);
          paramclass_332.method_51433(paramclass_310.field_1772, str, m, i6, -1, false);
        } 
      } 
      paramclass_332.method_51448().popMatrix();
    } 
    if (((Boolean)this.i.getValue()).booleanValue()) {
      i4 = i;
      i2 = i4;
      m = i2;
      class_310 class_3101 = paramclass_310;
      class_332 class_3321 = paramclass_332;
      RegionMap regionMap = this;
      double d1 = class_3101.field_1724.method_23317();
      double d2 = class_3101.field_1724.method_23321();
      int[] arrayOfInt = a.a(d1, d2);
      if (arrayOfInt[0] >= 0 && arrayOfInt[0] < 9 && arrayOfInt[1] >= 0 && arrayOfInt[1] < 9) {
        double d4 = (d1 + 225000.0D) % 50000.0D / 50000.0D;
        double d5 = (d2 + 225000.0D) % 50000.0D / 50000.0D;
        double[] arrayOfDouble = { Math.max(0.0D, Math.min(1.0D, d4)), Math.max(0.0D, Math.min(1.0D, d5)) };
        int i9 = m + arrayOfInt[0] * i4 + 1;
        int i7 = i2 + arrayOfInt[1] * i4 + 1;
        i5 = i9 + i4 - 2;
        int i10 = i7 + i4 - 2;
        m = Math.max(i9 + 3, Math.min(i5 - 3, (int)((m + arrayOfInt[0] * i4) + arrayOfDouble[0] * i4)));
        int i8 = Math.max(i7 + 3, Math.min(i10 - 3, (int)((i2 + arrayOfInt[1] * i4) + arrayOfDouble[1] * i4)));
        class_3321.method_25294(m - 3, i8 - 3, m + 3, i8 + 3, -855638017);
        class_3321.method_25294(m - 2, i8 - 2, m + 2, i8 + 2, n | 0xFF000000);
        double d3 = Math.toRadians((-class_3101.field_1724.method_36454() + 90.0F));
        int i6 = Math.max(i9, Math.min(i5, m + (int)(Math.cos(d3) * 5.0D)));
        i2 = Math.max(i7, Math.min(i10, i8 + (int)(Math.sin(d3) * 5.0D)));
        if (i6 != m || i2 != i8)
          class_3321.method_25294(i6 - 1, i2 - 1, i6 + 1, i2 + 1, -1); 
      } 
    } 
    i5 = k + i3 + 4;
    if (((Boolean)this.h.getValue()).booleanValue()) {
      i2 = i5;
      class_310 class_3101 = paramclass_310;
      class_332 class_3321 = paramclass_332;
      RegionMap regionMap = this;
      double d1 = class_3101.field_1724.method_23317();
      double d2 = class_3101.field_1724.method_23321();
      a a1 = regionMap.k;
      int[] arrayOfInt2;
      b b2;
      int i6 = ((arrayOfInt2 = a.a(d1, d2))[0] < 0 || arrayOfInt2[0] >= 9 || arrayOfInt2[1] < 0 || arrayOfInt2[1] >= 9) ? -1 : (((b2 = a1.a.get(Integer.valueOf(arrayOfInt2[1] * 9 + arrayOfInt2[0]))) != null) ? b2.regionId() : -1);
      String str2 = String.format("X: %d  Z: %d", new Object[] { Integer.valueOf((int)d1), Integer.valueOf((int)d2) });
      (new Object[2])[0] = Integer.valueOf(i6);
      a1 = regionMap.k;
      b b1;
      int[] arrayOfInt1;
      String str1 = (i6 != -1) ? String.format("Region %d  •  %s", new Object[] { null, ((arrayOfInt1 = a.a(d1, d2))[0] < 0 || arrayOfInt1[0] >= 9 || arrayOfInt1[1] < 0 || arrayOfInt1[1] >= 9) ? "Unknown" : (((b1 = a1.a.get(Integer.valueOf(arrayOfInt1[1] * 9 + arrayOfInt1[0]))) == null || b1.regionType() < 0 || b1.regionType() >= a1.b.length) ? "Unknown" : a1.b[b1.regionType()]) }) : null;
      Objects.requireNonNull(class_3101.field_1772);
      byte b = (str1 != null) ? 2 : 1;
      m = Math.max(FontCache.INSTANCE.getWidth(str2), (str1 != null) ? FontCache.INSTANCE.getWidth(str1) : 0) + 16;
      i6 = 22 + b * 17 + 8;
      TimeUtil.drawRoundedRect(class_3321, j, i2, m, i6, 8.0F, i1, false);
      TimeUtil.drawOutline(class_3321, j, i2, m, i6, 8.0F, 1.0F, a(n, 0.45F), false);
      TimeUtil.drawRoundedRect(class_3321, j, i2, m, 22.0F, 8.0F, 8.0F, 0.0F, 0.0F, false, new int[] { a(i1) });
      FontCache.INSTANCE.drawString(class_3321, "Coordinates", (j + 8), (i2 + 6), -1511950);
      class_3321.method_25294(j + 8, i2 + 22 - 1, j + m - 8, i2 + 22, a(n, 0.25F));
      FontCache.INSTANCE.drawString(class_3321, str2, (j + 8), (i2 + 22 + 4), -1511950);
      if (str1 != null)
        FontCache.INSTANCE.drawString(class_3321, str1, (j + 8), (i2 + 22 + 4 + 19), n); 
      i5 = i2 + i6 + 4;
    } 
    if (((Boolean)this.j.getValue()).booleanValue()) {
      m = i5;
      i = j;
      class_332 class_3321 = paramclass_332;
      RegionMap regionMap;
      String[] arrayOfString1 = (regionMap = this).k.a();
      Color[] arrayOfColor = regionMap.k.b();
      int i8 = 0;
      String[] arrayOfString2;
      int i9 = (arrayOfString2 = arrayOfString1).length;
      int i6;
      for (i6 = 0; i6 < i9; i6++) {
        String str = arrayOfString2[i6];
        i8 = Math.max(i8, FontCache.INSTANCE.getWidth(str));
      } 
      i6 = 13 + i8 + 16;
      int i7 = 22 + arrayOfString1.length * 19 + 8;
      TimeUtil.drawRoundedRect(class_3321, i, m, i6, i7, 8.0F, i1, false);
      TimeUtil.drawOutline(class_3321, i, m, i6, i7, 8.0F, 1.0F, a(n, 0.45F), false);
      TimeUtil.drawRoundedRect(class_3321, i, m, i6, 22.0F, 8.0F, 8.0F, 0.0F, 0.0F, false, new int[] { a(i1) });
      FontCache.INSTANCE.drawString(class_3321, "Legend", (i + 8), (m + 6), -1511950);
      class_3321.method_25294(i + 8, m + 22 - 1, i + i6 - 8, m + 22, a(n, 0.25F));
      for (byte b = 0; b < arrayOfString1.length; b++) {
        i5 = m + 22 + b * 19 + 3;
        int i10 = i + 8;
        TimeUtil.drawRoundedRect(class_3321, i10, i5, 8.0F, 8.0F, 3.0F, 0xFF000000 | arrayOfColor[b].getRGB() & 0xFFFFFF, false);
        FontCache.INSTANCE.drawString(class_3321, arrayOfString1[b], (i10 + 8 + 5), i5, -1511950);
      } 
    } 
  }
  
  private static int a(int paramInt, float paramFloat) {
    int i = Math.max(0, Math.min(255, Math.round(paramFloat * 255.0F)));
    return paramInt & 0xFFFFFF | i << 24;
  }
  
  private static int a(int paramInt) {
    int i = paramInt >> 24 & 0xFF;
    int j = Math.min(255, (paramInt >> 16 & 0xFF) + 10);
    int k = Math.min(255, (paramInt >> 8 & 0xFF) + 10);
    paramInt = Math.min(255, (paramInt & 0xFF) + 10);
    return i << 24 | j << 16 | k << 8 | paramInt;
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
  
  private static final class a {
    final Map<Integer, RegionMap.b> a = new HashMap<>();
    
    final String[] b = new String[] { "EU Central", "EU West", "NA East", "NA West", "Asia", "Oceania" };
    
    final Color[] c = new Color[] { new Color(159, 206, 99), new Color(0, 166, 99), new Color(79, 173, 234), new Color(47, 110, 186), new Color(245, 194, 66), new Color(252, 136, 3) };
    
    a() {
      int[][] arrayOfInt = { 
          { 82, 5 }, { 100, 3 }, { 101, 3 }, { 102, 3 }, { 103, 2 }, { 104, 2 }, { 105, 2 }, { 106, 2 }, { 91, 2 }, { 83, 5 }, 
          { 44, 3 }, { 75, 3 }, { 42, 3 }, { 41, 2 }, { 40, 2 }, { 39, 2 }, { 38, 2 }, { 92, 2 }, { 84, 5 }, { 45, 3 }, 
          { 14, 3 }, { 13, 3 }, { 12, 2 }, { 11, 2 }, { 10, 2 }, { 37, 2 }, { 93, 2 }, { 85, 5 }, { 46, 5 }, { 74, 5 }, 
          { 3, 3 }, { 2, 2 }, { 1, 2 }, { 25, 2 }, { 36, 2 }, { 94, 2 }, { 86, 4 }, { 47, 4 }, { 72, 4 }, { 71, 4 }, 
          { 5, 2 }, { 4, 2 }, { 24, 2 }, { 35, 2 }, { 95, 2 }, { 87, 4 }, { 51, 1 }, { 17, 1 }, { 9, 0 }, { 8, 0 }, 
          { 7, 0 }, { 23, 0 }, { 34, 0 }, { 96, 2 }, { 88, 4 }, { 54, 1 }, { 18, 1 }, { 61, 0 }, { 62, 0 }, { 21, 0 }, 
          { 22, 0 }, { 33, 0 }, { 97, 0 }, { 89, 0 }, { 26, 1 }, { 27, 0 }, { 28, 0 }, { 29, 0 }, { 30, 0 }, { 59, 0 }, 
          { 32, 0 }, { 98, 0 }, { 90, 0 }, { 107, 1 }, { 108, 1 }, { 109, 1 }, { 110, 1 }, { 111, 1 }, { 112, 1 }, { 113, 1 }, 
          { 99, 0 } };
      for (byte b = 0; b < arrayOfInt.length; b++) {
        int i = arrayOfInt[b][0];
        int j = Math.min(arrayOfInt[b][1], this.b.length - 1);
        this.a.put(Integer.valueOf(b), new RegionMap.b(i, j, b / 9, b % 9));
      } 
    }
    
    final RegionMap.b a(int param1Int) {
      return this.a.get(Integer.valueOf(param1Int));
    }
    
    final String[] a() {
      return (String[])this.b.clone();
    }
    
    final Color[] b() {
      return (Color[])this.c.clone();
    }
    
    static int[] a(double param1Double1, double param1Double2) {
      return new int[] { (int)((param1Double1 + 225000.0D) / 50000.0D), (int)((param1Double2 + 225000.0D) / 50000.0D) };
    }
  }
  
  private static final class b extends Record {
    private final int a;
    
    private final int b;
    
    private final int c;
    
    private final int d;
    
    b(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
      this.a = param1Int1;
      this.b = param1Int2;
      this.c = param1Int3;
      this.d = param1Int4;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/RegionMap$b;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/RegionMap$b;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/RegionMap$b;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final int regionId() {
      return this.a;
    }
    
    public final int regionType() {
      return this.b;
    }
    
    public final int gridRow() {
      return this.c;
    }
    
    public final int gridCol() {
      return this.d;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\RegionMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */