package water.client.module;

import com.water.module.Category;
import java.util.Iterator;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import water.client.Module;
import water.client.setting.Setting;

public final class SpearSwap extends Module {
  public static SpearSwap INSTANCE;
  
  private final Setting<Boolean> a = new Setting("Lunge", Boolean.TRUE);
  
  private final Setting<Boolean> d = new Setting("Sharpness", Boolean.FALSE);
  
  private final Setting<Boolean> e = new Setting("Only Sword", Boolean.FALSE);
  
  private final Setting<Boolean> f = new Setting("Only Axe", Boolean.FALSE);
  
  private final Setting<Boolean> g = new Setting("Switch Back", Boolean.TRUE);
  
  private final Setting<Float> h = new Setting("Switch Delay", Float.valueOf(1.0F), Float.valueOf(1.0F), Float.valueOf(20.0F));
  
  private int i = -1;
  
  private int j = 0;
  
  private boolean k = false;
  
  public SpearSwap() {
    super("SpearSwap", Category.COMBAT);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    INSTANCE = this;
  }
  
  public final void preAttack() {
    if (mc.field_1724 == null)
      return; 
    boolean bool = this.k;
    this.k = true;
    if (bool)
      return; 
    if (this.j > 0)
      return; 
    class_1661 class_1661 = mc.field_1724.method_31548();
    int i;
    if ((i = a()) < 0)
      return; 
    if (class_1661.method_67532() == i)
      return; 
    this.i = class_1661.method_67532();
    class_1661.method_61496(i);
    this.j = Math.max(1, ((Float)this.h.getValue()).intValue());
  }
  
  public final void noAttack() {
    this.k = false;
  }
  
  public final void onEnable() {
    this.i = -1;
    this.j = 0;
  }
  
  public final void onDisable() {
    this.i = -1;
    this.j = 0;
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.field_1690 == null)
      return; 
    class_1661 class_1661 = mc.field_1724.method_31548();
    if (this.j > 0) {
      this.j--;
      if (this.j == 0) {
        if (((Boolean)this.g.getValue()).booleanValue() && this.i >= 0 && this.i < 9 && class_1661.method_67532() != this.i)
          class_1661.method_61496(this.i); 
        this.i = -1;
      } 
    } 
    if (mc.field_1690.field_1886.method_1434()) {
      preAttack();
      return;
    } 
    noAttack();
  }
  
  private int a() {
    class_1661 class_1661 = mc.field_1724.method_31548();
    boolean bool1 = ((Boolean)this.e.getValue()).booleanValue();
    boolean bool2 = ((Boolean)this.f.getValue()).booleanValue();
    boolean bool3 = ((Boolean)this.a.getValue()).booleanValue();
    boolean bool4 = ((Boolean)this.d.getValue()).booleanValue();
    byte b = -1;
    int i = Integer.MIN_VALUE;
    for (byte b1 = 0; b1 < 9; b1++) {
      class_1799 class_1799;
      if (!(class_1799 = class_1661.method_5438(b1)).method_7960()) {
        String str1 = class_7923.field_41178.method_10221(class_1799.method_7909()).method_12832();
        String str2 = "";
        try {
          str2 = class_1799.method_7964().getString().toLowerCase();
        } catch (Throwable throwable) {}
        boolean bool6 = str1.endsWith("_sword");
        boolean bool7 = class_1799.method_7909() instanceof net.minecraft.class_1743;
        boolean bool = (class_1799.method_7909() == class_1802.field_8547 || class_1799.method_7909() == class_1802.field_49814 || str1.contains("spear") || str2.contains("spear")) ? true : false;
        boolean bool5 = a(class_1799);
        bool5 = (bool3 && bool5);
        if ((!bool1 || bool6) && (!bool2 || bool7) && (bool1 || bool2 || bool6 || bool7 || bool || bool5)) {
          int j = 0;
          if (bool5)
            j += true; 
          if (bool) {
            j += true;
          } else if (bool6) {
            j += true;
          } else if (bool7) {
            j += true;
          } 
          if (bool4)
            j += b(class_1799) * 60; 
          if (j > i) {
            i = j;
            b = b1;
          } 
        } 
      } 
    } 
    return b;
  }
  
  private static boolean a(class_1799 paramclass_1799) {
    try {
      class_9304 class_9304;
      if ((class_9304 = (class_9304)paramclass_1799.method_58694(class_9334.field_49633)) == null)
        return false; 
      Iterator<class_6880> iterator = class_9304.method_57534().iterator();
      while (iterator.hasNext()) {
        class_5321 class_5321;
        if ((class_5321 = ((class_6880)iterator.next()).method_40230().orElse(null)) != null) {
          if (class_5321.equals(class_1893.field_50159) || class_5321.equals(class_1893.field_50157) || class_5321.equals(class_1893.field_9104))
            return true; 
          if (class_5321.method_29177().toString().toLowerCase().contains("lunge"))
            return true; 
        } 
      } 
    } catch (Throwable throwable) {}
    return false;
  }
  
  private static int b(class_1799 paramclass_1799) {
    try {
      class_9304 class_9304;
      if ((class_9304 = (class_9304)paramclass_1799.method_58694(class_9334.field_49633)) == null)
        return 0; 
      Iterator<class_6880> iterator = class_9304.method_57534().iterator();
      while (iterator.hasNext()) {
        class_6880 class_6880;
        class_5321 class_5321;
        if ((class_5321 = (class_6880 = iterator.next()).method_40230().orElse(null)) != null && class_5321.equals(class_1893.field_9118))
          return class_9304.method_57536(class_6880); 
      } 
    } catch (Throwable throwable) {}
    return 0;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SpearSwap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */