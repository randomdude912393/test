package water.client.module;

import com.water.module.Category;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import water.client.Module;
import water.client.setting.Setting;

public final class ShieldBreaker extends Module {
  private final Setting<Boolean> a = new Setting("Switch Back", Boolean.TRUE);
  
  private final Setting<Float> d = new Setting("Switch Delay", Float.valueOf(0.0F), Float.valueOf(0.0F), Float.valueOf(500.0F));
  
  private boolean e = false;
  
  private long f = -1L;
  
  private boolean g = false;
  
  private boolean h = false;
  
  private int i = -1;
  
  private static final boolean j = c();
  
  public ShieldBreaker() {
    super("Shield Breaker", Category.COMBAT);
    addSetting(this.a);
    addSetting(this.d);
  }
  
  public final void onEnable() {
    a();
    super.onEnable();
  }
  
  public final void onDisable() {
    if (this.g && ((Boolean)this.a.getValue()).booleanValue() && this.h && mc.field_1724 != null)
      a(this.i); 
    a();
    super.onDisable();
  }
  
  private void a() {
    this.e = false;
    this.f = -1L;
    this.g = false;
    this.h = false;
    this.i = -1;
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.field_1687 == null)
      return; 
    class_1657 class_16571;
    class_1297 class_1297;
    class_1657 class_16572;
    if ((class_16571 = (class_1657)((mc.field_1765 != null && mc.field_1765.method_17783() == class_239.class_240.field_1331 && class_1297 = ((class_3966)mc.field_1765).method_17782() instanceof class_1657 && (class_16572 = (class_1657)class_1297) != mc.field_1724) ? class_16572 : null)) != null && class_16571.method_6039()) {
      if (!this.e) {
        this.e = true;
        this.f = System.currentTimeMillis();
      } 
      long l = ((Float)this.d.getValue()).longValue();
      if (!this.g && this.f >= 0L && System.currentTimeMillis() - this.f >= l) {
        byte b1 = -1;
        byte b2 = -1;
        for (byte b = 0; b < 9; b++) {
          class_1799 class_1799;
          if ((class_1799 = mc.field_1724.method_31548().method_5438(b)).method_7909() instanceof net.minecraft.class_1743) {
            boolean bool;
            if ((bool = class_1799.method_31574(class_1802.field_22025) ? true : (class_1799.method_31574(class_1802.field_8556) ? true : (class_1799.method_31574(class_1802.field_8475) ? true : (class_1799.method_31574(class_1802.field_8825) ? true : (class_1799.method_31574(class_1802.field_8062) ? true : (class_1799.method_31574(class_1802.field_8406) ? true : false)))))) > b1) {
              b1 = bool;
              b2 = b;
            } 
          } 
        } 
        if ((b1 = b2) != -1) {
          this.i = mc.field_1724.method_31548().method_67532();
          if (this.i != b1) {
            a(b1);
            this.h = true;
          } 
          mc.field_1761.method_2918((class_1657)mc.field_1724, (class_1297)class_16571);
          mc.field_1724.method_6104(class_1268.field_5808);
          this.g = true;
        } 
      } 
      return;
    } 
    if (this.e) {
      this.e = false;
      this.f = -1L;
    } 
    if (this.g) {
      if (((Boolean)this.a.getValue()).booleanValue() && this.h && this.i != -1)
        a(this.i); 
      this.g = false;
      this.h = false;
      this.i = -1;
    } 
  }
  
  private static void a(int paramInt) {
    if (mc.field_1724 == null)
      return; 
    if (paramInt < 0 || paramInt > 8)
      return; 
    mc.field_1724.method_31548().method_61496(paramInt);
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\ShieldBreaker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */