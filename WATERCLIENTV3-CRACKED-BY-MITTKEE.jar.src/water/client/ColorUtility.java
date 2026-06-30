package water.client;

import com.water.module.Category;
import java.util.Random;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1802;
import net.minecraft.class_437;
import net.minecraft.class_490;
import water.client.setting.Setting;

public final class ColorUtility extends Module {
  private final Setting<Float> a = new Setting("Delay", Float.valueOf(2.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private final Setting<Boolean> d = new Setting("Hotbar", Boolean.FALSE);
  
  private final Setting<Float> e = new Setting("Totem Slot", Float.valueOf(1.0F), Float.valueOf(1.0F), Float.valueOf(9.0F));
  
  private final Setting<Boolean> f = new Setting("Force Totem", Boolean.FALSE);
  
  private final Setting<Boolean> g = new Setting("Auto Open", Boolean.FALSE);
  
  private final Setting<Float> h = new Setting("Close Delay", Float.valueOf(3.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private int i = 0;
  
  private int j = 0;
  
  private boolean k = true;
  
  private final Random l = new Random();
  
  private static final boolean m = e();
  
  public ColorUtility() {
    super("Auto Inv Totem", Category.COMBAT);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
  }
  
  public final void onEnable() {
    this.i = 0;
    this.j = 0;
    this.k = true;
    super.onEnable();
  }
  
  public final void onDisable() {
    this.i = 0;
    this.j = 0;
    super.onDisable();
  }
  
  public final void onTick() {
    ColorUtility colorUtility;
    if (mc.field_1724 == null || mc.field_1761 == null)
      return; 
    class_1661 class_1661 = mc.field_1724.method_31548();
    boolean bool = (mc.field_1724.method_6079().method_7909() == class_1802.field_8288) ? true : false;
    if (((Boolean)this.g.getValue()).booleanValue()) {
      boolean bool1 = bool;
      class_1661 class_16611 = class_1661;
      switch ((colorUtility = this).i) {
        case 0:
          if (((colorUtility.k && !bool1) || (!bool1 && !(mc.field_1755 instanceof class_490))) && c(class_16611) != -1) {
            colorUtility.i = 1;
            colorUtility.j = colorUtility.d();
          } 
          break;
        case 1:
          if (colorUtility.j-- <= 0) {
            if (!(mc.field_1755 instanceof class_490))
              mc.method_1507((class_437)new class_490((class_1657)mc.field_1724)); 
            colorUtility.i = 2;
            colorUtility.j = colorUtility.c();
          } 
          break;
        case 2:
          if (mc.field_1755 instanceof class_490) {
            if (colorUtility.j-- <= 0) {
              boolean bool3 = (!bool1 && a(class_16611)) ? true : false;
              boolean bool2 = (((Boolean)colorUtility.d.getValue()).booleanValue() && colorUtility.b(class_16611)) ? true : false;
              colorUtility.i = 3;
              colorUtility.j = (bool3 || bool2 || bool1) ? (((Float)colorUtility.h.getValue()).intValue() + colorUtility.d()) : 1;
            } 
            break;
          } 
          colorUtility.i = 0;
          break;
        case 3:
          if (colorUtility.j-- <= 0) {
            if (mc.field_1755 instanceof class_490) {
              mc.field_1724.method_7346();
              mc.method_1507(null);
            } 
          } else {
            break;
          } 
          colorUtility.i = 0;
          break;
      } 
      this.k = bool;
      return;
    } 
    this.k = bool;
    if (!(mc.field_1755 instanceof class_490)) {
      this.j = 0;
      return;
    } 
    if (this.j < c()) {
      this.j++;
      return;
    } 
    if (!bool)
      a((class_1661)colorUtility); 
    if (((Boolean)this.d.getValue()).booleanValue())
      b((class_1661)colorUtility); 
    this.j = 0;
  }
  
  private int c() {
    return 2 + this.l.nextInt(2) + ((Float)this.a.getValue()).intValue();
  }
  
  private int d() {
    return 2 + this.l.nextInt(2);
  }
  
  private static boolean a(class_1661 paramclass_1661) {
    int i;
    if ((i = c(paramclass_1661)) == -1)
      return false; 
    mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, a(i), 40, class_1713.field_7791, (class_1657)mc.field_1724);
    return true;
  }
  
  private boolean b(class_1661 paramclass_1661) {
    int j = ((Float)this.e.getValue()).intValue() - 1;
    if (paramclass_1661.method_5438(j).method_7909() == class_1802.field_8288)
      return false; 
    if (!paramclass_1661.method_5438(j).method_7960() && !((Boolean)this.f.getValue()).booleanValue())
      return false; 
    int i;
    if ((i = d(paramclass_1661)) == -1)
      return false; 
    mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, a(i), j, class_1713.field_7791, (class_1657)mc.field_1724);
    return true;
  }
  
  private static int c(class_1661 paramclass_1661) {
    byte b;
    for (b = 9; b < 36; b++) {
      if (paramclass_1661.method_5438(b).method_7909() == class_1802.field_8288)
        return b; 
    } 
    for (b = 0; b < 9; b++) {
      if (paramclass_1661.method_5438(b).method_7909() == class_1802.field_8288)
        return b; 
    } 
    return -1;
  }
  
  private static int d(class_1661 paramclass_1661) {
    for (byte b = 9; b < 36; b++) {
      if (paramclass_1661.method_5438(b).method_7909() == class_1802.field_8288)
        return b; 
    } 
    return -1;
  }
  
  private static int a(int paramInt) {
    return (paramInt < 9) ? (36 + paramInt) : paramInt;
  }
  
  public static String a() {
    return "0";
  }
  
  private static boolean e() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ColorUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */