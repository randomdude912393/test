package water.client.module;

import com.water.module.Category;
import water.client.Module;
import water.client.setting.Setting;

public final class SwingSpeed extends Module {
  public static SwingSpeed instance;
  
  private final Setting<Float> a = new Setting("Swing Speed", Float.valueOf(1.0F), Float.valueOf(0.1F), Float.valueOf(2.0F));
  
  public SwingSpeed() {
    super("SwingSpeed", Category.MISC);
    instance = this;
    addSetting(this.a);
  }
  
  public final float getSwingSpeed() {
    float f;
    return ((f = (this.a.getValue() == null) ? 1.0F : ((Float)this.a.getValue()).floatValue()) < 0.1F) ? 0.1F : Math.min(f, 2.0F);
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SwingSpeed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */