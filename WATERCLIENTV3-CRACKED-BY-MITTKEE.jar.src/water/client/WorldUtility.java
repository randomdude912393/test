package water.client;

import com.water.module.Category;
import java.util.Random;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_437;
import net.minecraft.class_490;
import water.client.setting.Setting;

public final class WorldUtility extends Module {
  private final Setting<Float> a = new Setting("Delay", Float.valueOf(1.0F), Float.valueOf(0.0F), Float.valueOf(5.0F));
  
  private final Setting<Boolean> d = new Setting("Open Inventory", Boolean.TRUE);
  
  private final Random e = new Random();
  
  private int f = 0;
  
  private int g = 0;
  
  private boolean h = false;
  
  private static final boolean i = d();
  
  public WorldUtility() {
    super("Auto Totem", Category.COMBAT);
    addSetting(this.a);
    addSetting(this.d);
  }
  
  public final void onEnable() {
    this.f = 0;
    this.g = 0;
    this.h = false;
    super.onEnable();
  }
  
  public final void onDisable() {
    if (this.h && mc.field_1755 instanceof class_490) {
      mc.field_1724.method_7346();
      mc.method_1507(null);
    } 
    this.h = false;
    super.onDisable();
  }
  
  public final void onTick() {
    if (mc.field_1724 == null)
      return; 
    if (mc.field_1724.method_6079().method_7909() == class_1802.field_8288) {
      this.f = c();
      if (this.h && --this.g <= 0) {
        if (mc.field_1755 instanceof class_490) {
          mc.field_1724.method_7346();
          mc.method_1507(null);
        } 
        this.h = false;
      } 
      return;
    } 
    if (this.f-- > 0)
      return; 
    int i;
    if ((i = findItemSlot(class_1802.field_8288)) == -1)
      return; 
    if (((Boolean)this.d.getValue()).booleanValue() && !(mc.field_1755 instanceof class_490)) {
      mc.method_1507((class_437)new class_490((class_1657)mc.field_1724));
      this.h = true;
      this.g = 2 + this.e.nextInt(2) + 1;
      this.f = 1;
      return;
    } 
    if (!((Boolean)this.d.getValue()).booleanValue() || mc.field_1755 instanceof class_490) {
      mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, (i < 9) ? (36 + i) : i, 40, class_1713.field_7791, (class_1657)mc.field_1724);
      this.f = c();
    } 
  }
  
  private int c() {
    return 2 + this.e.nextInt(2) + ((Float)this.a.getValue()).intValue();
  }
  
  public final int findItemSlot(class_1792 paramclass_1792) {
    if (mc.field_1724 == null)
      return -1; 
    for (byte b = 0; b < 36; b++) {
      if (mc.field_1724.method_31548().method_5438(b).method_31574(paramclass_1792))
        return b; 
    } 
    return -1;
  }
  
  public static String a() {
    return "2";
  }
  
  private static boolean d() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\WorldUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */