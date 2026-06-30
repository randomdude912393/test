package water.client.module;

import com.water.module.Category;
import water.client.Module;

public final class Sprint extends Module {
  private boolean a = false;
  
  public Sprint() {
    super("Sprint", Category.MISC);
  }
  
  public final void onEnable() {
    if (mc == null || mc.field_1690 == null)
      return; 
    this.a = a();
    a(false);
  }
  
  public final void onDisable() {
    if (mc == null || mc.field_1690 == null)
      return; 
    a(this.a);
    try {
      mc.field_1690.field_1867.method_23481(false);
      return;
    } catch (Throwable throwable) {
      return;
    } 
  }
  
  public final void onTick() {
    if (mc == null || mc.field_1724 == null || mc.field_1690 == null)
      return; 
    a(false);
    try {
      mc.field_1690.field_1867.method_23481(true);
      return;
    } catch (Throwable throwable) {
      return;
    } 
  }
  
  private static boolean a() {
    try {
      Object object;
      return ((object = mc.field_1690.getClass().getMethod("getSprintToggled", new Class[0]).invoke(mc.field_1690, new Object[0])) == null) ? false : ((object = object.getClass().getMethod("getValue", new Class[0]).invoke(object, new Object[0]) instanceof Boolean && ((Boolean)object).booleanValue()));
    } catch (Throwable throwable) {
      return false;
    } 
  }
  
  private static void a(boolean paramBoolean) {
    try {
      Object object;
      if ((object = mc.field_1690.getClass().getMethod("getSprintToggled", new Class[0]).invoke(mc.field_1690, new Object[0])) == null)
        return; 
      object.getClass().getMethod("setValue", new Class[] { Object.class }).invoke(object, new Object[] { Boolean.valueOf(paramBoolean) });
      return;
    } catch (Throwable throwable) {
      return;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\Sprint.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */