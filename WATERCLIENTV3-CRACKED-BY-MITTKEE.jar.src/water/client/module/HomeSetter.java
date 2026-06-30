package water.client.module;

import com.water.module.Category;
import net.minecraft.class_2561;
import net.minecraft.class_634;
import water.client.Module;
import water.client.setting.Setting;

public final class HomeSetter extends Module {
  private final Setting<Boolean> a = new Setting("Chat Feedback", Boolean.TRUE);
  
  private final Setting<Float> d = new Setting("Home Slot", Float.valueOf(1.0F), Float.valueOf(1.0F), Float.valueOf(5.0F));
  
  private volatile boolean e = false;
  
  public HomeSetter() {
    super("HomeSetter", Category.MISC);
    addSetting(this.a);
    addSetting(this.d);
  }
  
  public final void onEnable() {
    super.onEnable();
    if (this.e)
      return; 
    if (mc == null || mc.field_1724 == null || mc.field_1687 == null) {
      toggle();
      return;
    } 
    this.e = true;
    int i = Math.round(((Float)this.d.getValue()).floatValue());
    mc.execute(() -> {
          a("/delhome " + paramInt);
          (new Thread((), "HomeSetter-DelayThread")).start();
        });
  }
  
  public final void onDisable() {
    super.onDisable();
    this.e = false;
  }
  
  private static void a(String paramString) {
    if (mc == null)
      return; 
    class_634 class_634 = null;
    try {
      if (mc.field_1724 != null)
        class_634 = mc.field_1724.field_3944; 
    } catch (Throwable throwable) {}
    if (class_634 == null)
      try {
        class_634 = mc.method_1562();
      } catch (Throwable throwable) {} 
    if (class_634 == null)
      return; 
    String str = paramString.startsWith("/") ? paramString.substring(1) : paramString;
    try {
      class_634.method_45730(str);
      return;
    } catch (Throwable throwable) {
      try {
        class_634.method_45729(paramString);
        return;
      } catch (Throwable throwable1) {
        return;
      } 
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\HomeSetter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */