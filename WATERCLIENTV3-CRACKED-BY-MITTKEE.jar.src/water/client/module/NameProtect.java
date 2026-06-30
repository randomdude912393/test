package water.client.module;

import com.water.module.Category;
import water.client.Module;
import water.client.setting.Setting;

public class NameProtect extends Module {
  public final Setting<String> fakeName = new Setting("FakeName", "Player");
  
  public static NameProtect instance;
  
  private static final boolean a = a();
  
  public NameProtect() {
    super("NameProtect", Category.MISC);
    instance = this;
    addSetting(this.fakeName);
  }
  
  public String getFakeName() {
    return (String)this.fakeName.getValue();
  }
  
  private static boolean a() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\NameProtect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */