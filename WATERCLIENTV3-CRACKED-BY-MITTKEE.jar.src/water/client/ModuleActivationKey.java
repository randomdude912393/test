package water.client;

import com.water.module.Category;

public abstract class ModuleActivationKey extends Module {
  int a = 0;
  
  public boolean wasActivationKeyPressed = false;
  
  private static final boolean d = c();
  
  public ModuleActivationKey(String paramString, Category paramCategory) {
    super(paramString, paramCategory);
  }
  
  public void onActivationKeyPressed() {
    toggle();
  }
  
  public int getActivationKey() {
    return this.a;
  }
  
  public void setActivationKey(int paramInt) {
    this.a = paramInt;
    ModuleManager.INSTANCE.saveConfig();
  }
  
  public static String a() {
    return "C";
  }
  
  private static boolean c() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ModuleActivationKey.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */