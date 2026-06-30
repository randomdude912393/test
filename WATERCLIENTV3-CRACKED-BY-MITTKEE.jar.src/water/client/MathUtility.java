package water.client;

import com.water.mixin.HandledScreenAccessor;
import com.water.module.Category;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1802;
import net.minecraft.class_437;
import net.minecraft.class_465;

public final class MathUtility extends Module {
  private int a = -1;
  
  public MathUtility() {
    super("Hover Totem", Category.COMBAT);
  }
  
  public final void onDisable() {
    this.a = -1;
    super.onDisable();
  }
  
  public final void onTick() {
    class_465 class_465;
    if (mc.field_1724 == null || mc.field_1761 == null)
      return; 
    class_437 class_437;
    if (class_437 = mc.field_1755 instanceof class_465) {
      class_465 = (class_465)class_437;
    } else {
      this.a = -1;
      return;
    } 
    class_1735 class_1735;
    if ((class_1735 = ((HandledScreenAccessor)class_465).water$getFocusedSlot()) == null || class_1735.method_7677().method_7960()) {
      this.a = -1;
      return;
    } 
    if (!class_1735.method_7677().method_31574(class_1802.field_8288)) {
      this.a = -1;
      return;
    } 
    if (mc.field_1724.method_6079().method_31574(class_1802.field_8288))
      return; 
    if (class_1735.field_7874 == this.a)
      return; 
    int i = mc.field_1724.field_7512.field_7763;
    mc.field_1761.method_2906(i, class_1735.field_7874, 40, class_1713.field_7791, (class_1657)mc.field_1724);
    this.a = class_1735.field_7874;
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\MathUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */