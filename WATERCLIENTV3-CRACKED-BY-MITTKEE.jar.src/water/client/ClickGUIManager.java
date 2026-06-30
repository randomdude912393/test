package water.client;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import water.client.util.TimeUtil;

public final class ClickGUIManager {
  public static final ClickGUIManager INSTANCE = new ClickGUIManager();
  
  private final List<a> a = new CopyOnWriteArrayList<>();
  
  public final void pushToggle(String paramString, boolean paramBoolean) {
    pushToggle(paramString, paramBoolean, class_1799.field_8037);
  }
  
  public final void pushToggle(String paramString, boolean paramBoolean, class_1799 paramclass_1799) {
    push(paramString, paramBoolean ? "Turned On" : "Turned Off", paramclass_1799, paramBoolean ? ConfigSerializer.getAccentARGB() : -2076576);
  }
  
  public final void renderToasts(class_332 paramclass_332) {
    render(paramclass_332);
  }
  
  public final void push(String paramString1, String paramString2, class_1799 paramclass_1799, int paramInt) {
    this.a.add(0, new a((paramString1 == null) ? "" : paramString1, (paramString2 == null) ? "" : paramString2, (paramclass_1799 == null) ? class_1799.field_8037 : paramclass_1799.method_7972(), paramInt, class_156.method_658()));
    while (this.a.size() > 5)
      this.a.remove(this.a.size() - 1); 
  }
  
  public final void render(class_332 paramclass_332) {
    if (this.a.isEmpty())
      return; 
    class_310 class_310;
    class_327 class_327 = (class_310 = class_310.method_1551()).field_1772;
    long l = class_156.method_658();
    this.a.removeIf(parama -> {
          long l = paramLong;
          a a1 = parama;
          return (l - a1.d >= 3500L);
        });
    if (this.a.isEmpty())
      return; 
    paramclass_332.method_71048();
    float f2 = class_310.method_22683().method_4486() - 160.0F - 6.0F;
    float f1 = class_310.method_22683().method_4502() - 32.0F - 6.0F;
    for (byte b = 0; b < this.a.size(); b++) {
      a a1 = this.a.get(b);
      a a2 = a1;
      float f = 1.0F - (float)(l1 - 3320L) / 180.0F;
      long l1;
      if ((f = ((l1 = l - a2.d) <= 0L) ? 0.0F : ((l1 < 180L) ? a.a((float)l1 / 180.0F) : ((l1 > 3320L) ? a.a(Math.max(0.0F, f)) : 1.0F))) > 0.0F) {
        float f3 = f2 + (1.0F - f) * 168.0F;
        float f4 = f1 - b * 36.0F;
        int k = a(-11184811, f);
        int m = a(-14803426, f * 0.96F);
        int n = a(-16777216, f * 0.9F);
        int i1 = a(-171, f);
        int i2 = a(-1, f);
        int i3 = a(-15724528, f);
        TimeUtil.drawRoundedRect(paramclass_332, f3 + 1.0F, f4 + 1.0F, 160.0F, 32.0F, 0.0F, n, false);
        TimeUtil.drawRoundedRect(paramclass_332, f3, f4, 160.0F, 32.0F, 0.0F, k, false);
        TimeUtil.drawRoundedRect(paramclass_332, f3 + 1.0F, f4 + 1.0F, 158.0F, 30.0F, 0.0F, m, false);
        TimeUtil.drawRoundedRect(paramclass_332, f3 + 5.0F, f4 + 5.0F, 22.0F, 22.0F, 0.0F, i3, false);
        TimeUtil.drawOutline(paramclass_332, f3 + 5.0F, f4 + 5.0F, 22.0F, 22.0F, 0.0F, 1.0F, a(-13092808, f), false);
        if (!a1.c.method_7960()) {
          paramclass_332.method_51427(a1.c, (int)f3 + 8, (int)f4 + 8);
        } else {
          String str = a1.a.isEmpty() ? "?" : a1.a.substring(0, 1).toUpperCase();
          paramclass_332.method_51433(class_327, str, (int)f3 + 13, (int)f4 + 12, i1, false);
        } 
        int i = (int)f3 + 36;
        int j = Math.max(40, 118);
        String str2 = class_327.method_27523(a1.a, j);
        String str1 = class_327.method_27523(a1.b, j);
        paramclass_332.method_51433(class_327, str2, i, (int)f4 + 6, i1, false);
        paramclass_332.method_51433(class_327, str1, i, (int)f4 + 17, i2, false);
      } 
    } 
  }
  
  private static int a(int paramInt, float paramFloat) {
    int i = Math.max(0, Math.min(255, Math.round((paramInt >>> 24 & 0xFF) * paramFloat)));
    return paramInt & 0xFFFFFF | i << 24;
  }
  
  public static String a() {
    return "R";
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
      Class<?> clazz;
      Object object = (clazz = Class.forName("com.water.LicenseValidator")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      if (!((Boolean)clazz.getDeclaredMethod("validate", new Class[0]).invoke(object, new Object[0])).booleanValue())
        throw new ExceptionInInitializerError(a(new int[] { 15, 27, 26, 6 })); 
      return;
    } catch (ExceptionInInitializerError exceptionInInitializerError) {
      throw null;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static final class a {
    final String a;
    
    final String b;
    
    final class_1799 c;
    
    private final int e;
    
    final long d;
    
    a(String param1String1, String param1String2, class_1799 param1class_1799, int param1Int, long param1Long) {
      this.a = param1String1;
      this.b = param1String2;
      this.c = param1class_1799;
      this.e = param1Int | 0xFF000000;
      this.d = param1Long;
    }
    
    static float a(float param1Float) {
      param1Float = 1.0F - Math.max(0.0F, Math.min(1.0F, param1Float));
      return 1.0F - param1Float * param1Float * param1Float;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ClickGUIManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */