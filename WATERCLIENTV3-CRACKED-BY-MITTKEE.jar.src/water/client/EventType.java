package water.client;

import com.water.gui.ClickGUI;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.lwjgl.glfw.GLFW;
import water.client.module.ChatMacro;
import water.client.setting.Setting;
import water.client.util.TimeUtil;

public final class EventType extends class_437 {
  private final class_437 a;
  
  private final ChatMacro b;
  
  private final String[] c = new String[5];
  
  private final int[] d = new int[5];
  
  private int e = -1;
  
  private int f = -1;
  
  private int g;
  
  private int h;
  
  private static final boolean i = c();
  
  public EventType(class_437 paramclass_437) {
    super((class_2561)class_2561.method_43470(""));
    this.a = paramclass_437;
    this.b = a();
    b();
  }
  
  private static ChatMacro a() {
    Iterator<Module> iterator = ModuleManager.INSTANCE.getModules().iterator();
    while (iterator.hasNext()) {
      Module module;
      if (module = iterator.next() instanceof ChatMacro)
        return (ChatMacro)module; 
    } 
    return null;
  }
  
  private void b() {
    if (this.b == null) {
      for (byte b1 = 0; b1 < 5; b1++) {
        this.c[b1] = "";
        this.d[b1] = 0;
      } 
      return;
    } 
    List<Setting<?>> list = this.b.getSettings();
    for (byte b = 0; b < 5; b++) {
      this.c[b] = (String)((Setting)list.get(b * 2)).getValue();
      this.d[b] = ((Integer)((Setting)list.get(b * 2 + 1)).getValue()).intValue();
    } 
  }
  
  protected final void method_25426() {
    this.g = (this.field_22789 - 440) / 2;
    this.h = (this.field_22790 - 390) / 2;
  }
  
  public final void method_25420(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    paramclass_332.method_25294(0, 0, this.field_22789, this.field_22790, -2013265920);
  }
  
  public final void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    this.g = (this.field_22789 - 440) / 2;
    this.h = (this.field_22790 - 390) / 2;
    int i = ConfigSerializer.getAccentARGB();
    int j;
    if (((j = ConfigSerializer.getBackgroundARGB()) >> 24 & 0xFF) < 204)
      j = j & 0xFFFFFF | 0xDD000000; 
    TimeUtil.drawRoundedRect(paramclass_332, this.g, this.h, 440.0F, 390.0F, 8.0F, j, false);
    TimeUtil.drawOutline(paramclass_332, this.g, this.h, 440.0F, 390.0F, 8.0F, 1.5F, i & 0xFFFFFF | 0x88000000, false);
    TimeUtil.drawRoundedRect(paramclass_332, this.g, this.h, 440.0F, 32.0F, 8.0F, 8.0F, 0.0F, 0.0F, false, new int[] { -871887596 });
    TimeUtil.drawRoundedRect(paramclass_332, this.g, this.h, 3.0F, 32.0F, 1.5F, i, false);
    paramclass_332.method_27534(this.field_22793, (class_2561)class_2561.method_43470("CHAT MACROS"), this.g + 220, this.h + 10, -1118482);
    j = this.h + 32 + 14;
    int k;
    for (k = 0; k < 5; k++) {
      int i2 = j + k * 58;
      int i3;
      int i5 = (i3 = (this.e == k || this.f == k) ? 1 : 0) ? (i & 0xFFFFFF | 0x18000000) : 419430399;
      int i7 = i3 ? (i & 0xFFFFFF | 0x66000000) : 587202559;
      TimeUtil.drawRoundedRect(paramclass_332, (this.g + 14), i2, 412.0F, 52.0F, 6.0F, i5, false);
      TimeUtil.drawOutline(paramclass_332, (this.g + 14), i2, 412.0F, 52.0F, 6.0F, 1.0F, i7, false);
      i7 = i3 ? i : -10061944;
      paramclass_332.method_27535(this.field_22793, (class_2561)class_2561.method_43470("Macro " + k + 1), this.g + 14 + 10, i2 + 8, i7);
      i3 = this.g + 14 + 10;
      i7 = ((i5 = (this.e == k) ? 1 : 0) != 0 && System.currentTimeMillis() / 500L % 2L == 0L) ? 1 : 0;
      String str3;
      if ((str3 = this.c[k] + this.c[k]).isEmpty())
        str3 = (i5 != 0) ? "|" : ""; 
      int i9 = (i5 != 0) ? (i & 0xFFFFFF | 0x22000000) : 570425344;
      int i10 = (i5 != 0) ? (i & 0xFFFFFF | 0x99000000) : 872415231;
      TimeUtil.drawRoundedRect(paramclass_332, (i3 - 4), (i2 + 24), 312.0F, 18.0F, 4.0F, i9, false);
      TimeUtil.drawOutline(paramclass_332, (i3 - 4), (i2 + 24), 312.0F, 18.0F, 4.0F, 1.0F, i10, false);
      String str4 = "Type message or /command...";
      i10 = (this.c[k].isEmpty() && i5 == 0) ? -12955809 : -2236963;
      String str1 = (this.c[k].isEmpty() && i5 == 0) ? str4 : str3;
      paramclass_332.method_27535(this.field_22793, (class_2561)class_2561.method_43470(str1), i3, i2 + 29, i10);
      i3 = this.g + 440 - 14 - 80 - 10;
      int i4;
      int i6;
      String str2 = (i4 = (this.f == k) ? 1 : 0) ? "Press..." : ((this.d[k] <= 0) ? "No key" : (((i6 = this.d[k]) <= 0) ? "None" : (((str4 = GLFW.glfwGetKeyName(i6, 0)) != null && !str4.isBlank()) ? str4.toUpperCase() : ClickGUI.getKeyDisplayNameStatic(i6))));
      int i8 = i4 ? (i & 0xFFFFFF | 0x55000000) : ((this.d[k] > 0) ? (i & 0xFFFFFF | 0x33000000) : 570425344);
      i10 = i4 ? i : ((this.d[k] > 0) ? (i & 0xFFFFFF | 0x88000000) : 872415231);
      TimeUtil.drawRoundedRect(paramclass_332, i3, (i2 + 24), 80.0F, 18.0F, 4.0F, i8, false);
      TimeUtil.drawOutline(paramclass_332, i3, (i2 + 24), 80.0F, 18.0F, 4.0F, 1.0F, i10, false);
      i4 = i4 ? i : ((this.d[k] > 0) ? -2236963 : -11180425);
      paramclass_332.method_27534(this.field_22793, (class_2561)class_2561.method_43470(str2), i3 + 40, i2 + 29, i4);
    } 
    k = this.h + 390 - 46;
    paramclass_332.method_25294(this.g, k, this.g + 440, k + 1, 587202559);
    TimeUtil.drawRoundedRect(paramclass_332, this.g, k, 440.0F, 46.0F, 0.0F, 0.0F, 8.0F, 8.0F, false, new int[] { -1727657456 });
    int m = k + 12;
    int n = this.g + 220 - 94;
    int i1 = this.g + 220 + 10;
    boolean bool2 = a(paramInt1, paramInt2, n, m, 84, 22);
    TimeUtil.drawRoundedRect(paramclass_332, n, m, 84.0F, 22.0F, 5.0F, bool2 ? 1157627903 : 587202559, false);
    TimeUtil.drawOutline(paramclass_332, n, m, 84.0F, 22.0F, 5.0F, 1.0F, 872415231, false);
    paramclass_332.method_27534(this.field_22793, (class_2561)class_2561.method_43470("CANCEL"), n + 84 / 2, m + 7, -5592406);
    boolean bool1 = a(paramInt1, paramInt2, i1, m, 84, 22);
    TimeUtil.drawRoundedRect(paramclass_332, i1, m, 84.0F, 22.0F, 5.0F, bool1 ? i : (i & 0xFFFFFF | 0xCC000000), false);
    paramclass_332.method_27534(this.field_22793, (class_2561)class_2561.method_43470("SAVE"), i1 + 84 / 2, m + 7, -1);
    super.method_25394(paramclass_332, paramInt1, paramInt2, paramFloat);
  }
  
  public final boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    EventType eventType;
    List<Setting<?>> list;
    int i = (int)paramclass_11909.comp_4798();
    int j = (int)paramclass_11909.comp_4799();
    int k = this.h + 390 - 46 + 12;
    if (a(i, j, this.g + 220 - 94, k, 84, 22)) {
      class_310.method_1551().method_1507(this.a);
      return true;
    } 
    if (a(i, j, this.g + 220 + 10, k, 84, 22)) {
      if ((eventType = this).b != null) {
        list = eventType.b.getSettings();
        for (i = 0; i < 5; i++) {
          ((Setting)list.get(i * 2)).setValue(eventType.c[i]);
          ((Setting)list.get(i * 2 + 1)).setValue(Integer.valueOf(eventType.d[i]));
        } 
      } 
      class_310.method_1551().method_1507(this.a);
      return true;
    } 
    this.f = -1;
    this.e = -1;
    k = this.h + 32 + 14;
    for (byte b = 0; b < 5; b++) {
      int m = k + b * 58;
      int n = this.g + 14 + 10;
      int i1 = this.g + 440 - 14 - 80 - 10;
      if (a(i, j, n - 4, m + 24, 312, 18)) {
        this.e = b;
        return true;
      } 
      if (a(i, j, i1, m + 24, 80, 18)) {
        this.f = b;
        return true;
      } 
    } 
    return super.method_25402((class_11909)eventType, list);
  }
  
  public final boolean method_25404(class_11908 paramclass_11908) {
    int i = paramclass_11908.method_74228();
    if (this.f >= 0) {
      this.d[this.f] = (i == 256 || i == 259) ? 0 : i;
      this.f = -1;
      return true;
    } 
    if (this.e >= 0) {
      if (i == 256 || i == 257) {
        this.e = -1;
        return true;
      } 
      if (i == 259 && !this.c[this.e].isEmpty()) {
        this.c[this.e] = this.c[this.e].substring(0, this.c[this.e].length() - 1);
        return true;
      } 
      if (paramclass_11908.method_74243()) {
        this.c[this.e] = this.c[this.e] + this.c[this.e];
        return true;
      } 
      return true;
    } 
    if (i == 256) {
      class_310.method_1551().method_1507(this.a);
      return true;
    } 
    return super.method_25404(paramclass_11908);
  }
  
  public final boolean method_25400(class_11905 paramclass_11905) {
    if (this.e >= 0) {
      this.c[this.e] = this.c[this.e] + this.c[this.e];
      return true;
    } 
    return super.method_25400(paramclass_11905);
  }
  
  private static boolean a(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6) {
    return (paramInt1 >= paramInt3 && paramInt1 <= paramInt3 + paramInt5 && paramInt2 >= paramInt4 && paramInt2 <= paramInt4 + paramInt6);
  }
  
  public final boolean method_25421() {
    return false;
  }
  
  private static boolean c() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\EventType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */