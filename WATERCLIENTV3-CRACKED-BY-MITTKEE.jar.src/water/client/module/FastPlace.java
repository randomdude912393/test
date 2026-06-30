package water.client.module;

import com.water.mixin.MinecraftClientAccessor;
import com.water.module.Category;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_9334;
import water.client.Module;
import water.client.setting.Setting;

public final class FastPlace extends Module {
  private final Setting<Boolean> a = new Setting("Only XP", Boolean.FALSE);
  
  private final Setting<Boolean> d = new Setting("Blocks", Boolean.TRUE);
  
  private final Setting<Boolean> e = new Setting("Items", Boolean.TRUE);
  
  private final Setting<Float> f = new Setting("Delay", Float.valueOf(0.0F), Float.valueOf(0.0F), Float.valueOf(10.0F));
  
  public FastPlace() {
    super("Fast Place", Category.MISC);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.field_1755 != null)
      return; 
    if (!mc.field_1690.field_1904.method_1434())
      return; 
    class_1799 class_17991 = mc.field_1724.method_6047();
    class_1799 class_17992 = mc.field_1724.method_6079();
    class_1799 class_17993 = class_17992;
    class_17992 = class_17991;
    FastPlace fastPlace = this;
    boolean bool1 = class_17992.method_31574(class_1802.field_8287);
    boolean bool2 = class_17993.method_31574(class_1802.field_8287);
    class_1792 class_17921 = class_17992.method_7909();
    class_1792 class_17922 = class_17993.method_7909();
    if (!(((Boolean)fastPlace.a.getValue()).booleanValue() ? ((bool1 || bool2) ? 1 : 0) : ((a(class_17992) || a(class_17993)) ? 0 : ((class_17992.method_31574(class_1802.field_23141) || class_17992.method_31574(class_1802.field_8801) || class_17993.method_31574(class_1802.field_23141) || class_17993.method_31574(class_1802.field_8801)) ? 0 : ((class_17921 instanceof net.minecraft.class_1811 || class_17922 instanceof net.minecraft.class_1811) ? 0 : (((class_17921 instanceof net.minecraft.class_1747 || class_17922 instanceof net.minecraft.class_1747)) ? ((Boolean)fastPlace.d.getValue()).booleanValue() : ((Boolean)fastPlace.e.getValue()).booleanValue()))))))
      return; 
    MinecraftClientAccessor minecraftClientAccessor = (MinecraftClientAccessor)mc;
    int i = Math.max(0, ((Float)this.f.getValue()).intValue());
    if (minecraftClientAccessor.water$getItemUseCooldown() != i)
      minecraftClientAccessor.water$setItemUseCooldown(i); 
  }
  
  private static boolean a(class_1799 paramclass_1799) {
    return paramclass_1799.method_57353().method_57832(class_9334.field_50075);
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\FastPlace.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */