package water.client;

import com.water.module.Category;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2596;
import net.minecraft.class_3965;
import water.client.setting.Setting;

public final class ChatUtility extends ModuleActivationKey {
  private final Setting<Float> d = new Setting("Delay", Float.valueOf(0.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private final Setting<Float> e = new Setting("Totem Slot", Float.valueOf(1.0F), Float.valueOf(1.0F), Float.valueOf(9.0F));
  
  private final Setting<Boolean> f = new Setting("Switch Back", Boolean.FALSE);
  
  private int g = 0;
  
  private int h = 0;
  
  private boolean i = false;
  
  private class_2338 j = null;
  
  private boolean k = false;
  
  public ChatUtility() {
    super("Double Anchor", Category.COMBAT);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public final void onEnable() {
    c();
    this.i = false;
    this.k = false;
    this.j = null;
    super.onEnable();
  }
  
  public final void onDisable() {
    c();
    this.i = false;
    this.k = false;
    this.j = null;
    super.onDisable();
  }
  
  public final void onBindPressed() {
    super.onBindPressed();
  }
  
  public final void onActivationKeyPressed() {
    if (!isEnabled())
      return; 
    c();
    this.i = true;
    this.k = false;
    this.j = null;
  }
  
  public final void onPacketReceive(class_2596<?> paramclass_2596) {
    if (((Boolean)this.f.getValue()).booleanValue() && this.k && paramclass_2596 instanceof net.minecraft.class_2749) {
      this.k = false;
      int i;
      if (mc.field_1724 != null && (i = a(class_1802.field_23141)) != -1)
        mc.field_1724.method_31548().method_61496(i); 
    } 
  }
  
  public final void onTick() {
    class_3965 class_3965;
    if (!this.i)
      return; 
    if (mc.field_1755 != null)
      return; 
    if (mc.field_1724 == null || mc.field_1687 == null)
      return; 
    boolean bool1 = false;
    boolean bool2 = false;
    for (byte b = 0; b < 9; b++) {
      class_1799 class_1799;
      if ((class_1799 = mc.field_1724.method_31548().method_5438(b)).method_31574(class_1802.field_23141))
        bool1 = true; 
      if (class_1799.method_31574(class_1802.field_8801))
        bool2 = true; 
    } 
    if (!((bool1 && bool2) ? 1 : 0)) {
      this.i = false;
      c();
      return;
    } 
    class_239 class_239;
    if (class_239 = mc.field_1765 instanceof class_3965) {
      class_3965 = (class_3965)class_239;
    } else {
      this.i = false;
      c();
      return;
    } 
    if (mc.field_1687.method_8320(class_3965.method_17777()).method_27852(class_2246.field_10124)) {
      this.i = false;
      c();
      return;
    } 
    int i = Math.max(0, ((Float)this.d.getValue()).intValue());
    if (this.g < i) {
      this.g++;
      return;
    } 
    if (this.h == 0) {
      b(class_1802.field_23141);
    } else if (this.h == 1) {
      a(class_3965);
    } else if (this.h == 2) {
      b(class_1802.field_8801);
    } else if (this.h == 3) {
      a(class_3965);
    } else if (this.h == 4) {
      b(class_1802.field_23141);
    } else if (this.h == 5) {
      a(class_3965);
      a(class_3965);
    } else if (this.h == 6) {
      b(class_1802.field_8801);
    } else if (this.h == 7) {
      a(class_3965);
    } else if (this.h == 8) {
      if ((i = ((Float)this.e.getValue()).intValue() - 1) >= 0 && i <= 8)
        mc.field_1724.method_31548().method_61496(i); 
      this.j = class_3965.method_17777();
    } else if (this.h == 9) {
      a(class_3965);
      if (((Boolean)this.f.getValue()).booleanValue())
        this.k = true; 
    } else if (this.h == 10) {
      this.i = false;
      c();
      return;
    } 
    this.h++;
  }
  
  private void c() {
    this.g = 0;
    this.h = 0;
  }
  
  private static int a(class_1792 paramclass_1792) {
    for (byte b = 0; b < 9; b++) {
      if (mc.field_1724.method_31548().method_5438(b).method_31574(paramclass_1792))
        return b; 
    } 
    return -1;
  }
  
  private static void b(class_1792 paramclass_1792) {
    int i;
    if ((i = a(paramclass_1792)) != -1)
      mc.field_1724.method_31548().method_61496(i); 
  }
  
  private static void a(class_3965 paramclass_3965) {
    mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, paramclass_3965);
    mc.field_1724.method_6104(class_1268.field_5808);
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ChatUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */