package water.client;

import com.water.module.Category;
import water.client.setting.Setting;

public final class RotationUtility extends Module {
  public static RotationUtility INSTANCE;
  
  public final Setting<Float> size = new Setting("Expand", Float.valueOf(1.0F), Float.valueOf(0.5F), Float.valueOf(2.0F));
  
  public RotationUtility() {
    super("Hitbox", Category.COMBAT);
    addSetting(this.size);
    INSTANCE = this;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\RotationUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */