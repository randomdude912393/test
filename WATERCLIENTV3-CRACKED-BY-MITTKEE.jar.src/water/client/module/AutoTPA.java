package water.client.module;

import com.water.module.Category;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2596;
import net.minecraft.class_2743;
import water.client.Module;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;

public final class AutoTPA extends Module {
  private final Setting<String> a = new Setting("Player", "Player");
  
  private final ModeSetting d = new ModeSetting("Mode", "tpahere", new String[] { "tpa", "tpahere" });
  
  private final Setting<Float> e = new Setting("Min Delay", Float.valueOf(10.0F), Float.valueOf(1.0F), Float.valueOf(100.0F));
  
  private final Setting<Float> f = new Setting("Max Delay", Float.valueOf(30.0F), Float.valueOf(1.0F), Float.valueOf(100.0F));
  
  private int g = 0;
  
  private int h = 0;
  
  private boolean i = false;
  
  private int j = -1;
  
  private int k = -1;
  
  public AutoTPA() {
    super("AutoTPA", Category.MISC);
    addSetting(this.a);
    addSetting((Setting)this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public final void onEnable() {
    this.g = 0;
    this.h = 0;
    this.i = false;
    this.j = (mc.field_1724 != null) ? mc.field_1724.method_6117() : -1;
    this.k = (mc.field_1724 != null) ? mc.field_1724.method_6083() : -1;
  }
  
  public final void onDisable() {
    this.g = 0;
    this.h = 0;
    this.i = false;
    this.j = -1;
    this.k = -1;
  }
  
  public final void onPacketReceive(class_2596<?> paramclass_2596) {
    if (mc.field_1724 == null)
      return; 
    if (paramclass_2596 instanceof class_2743 && ((class_2743)paramclass_2596).method_11818() == mc.field_1724.method_5628())
      a(); 
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.method_1562() == null)
      return; 
    this.j = j;
    int j;
    class_1657 class_1657;
    class_1309 class_1309;
    if ((j = mc.field_1724.method_6117()) > 0 && j != this.j && class_1309 = mc.field_1724.method_49107() instanceof class_1657 && (class_1657 = (class_1657)class_1309) != mc.field_1724 && !class_1657.method_7325())
      a(); 
    int i;
    if ((i = mc.field_1724.method_6083()) > 0 && i != this.k) {
      this.k = i;
      a();
    } 
    if (this.i) {
      if (this.h > 0) {
        this.h--;
        return;
      } 
      this.i = false;
      this.g = 0;
    } 
    if (this.g > 0) {
      this.g--;
      return;
    } 
    mc.method_1562().method_45730((String)this.d.getValue() + " " + (String)this.d.getValue());
    int k = Math.max(i = ((Float)this.e.getValue()).intValue(), ((Float)this.f.getValue()).intValue());
    this.g = i + (int)(Math.random() * (k - i + 1));
  }
  
  private void a() {
    this.i = true;
    this.h = 400;
    this.g = 0;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\AutoTPA.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */