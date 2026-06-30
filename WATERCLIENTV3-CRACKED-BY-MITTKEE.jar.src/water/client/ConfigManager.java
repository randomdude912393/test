package water.client;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import water.client.util.TimeUtil;

public final class ConfigManager {
  public static final ConfigManager INSTANCE = new ConfigManager();
  
  public final void render(class_332 paramclass_332) {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.field_1690 == null || class_310.method_53526().method_53536())
      return; 
    if (class_310.field_1755 instanceof com.water.gui.ClickGUI)
      return; 
    class_327 class_327 = class_310.field_1772;
    ArrayList<Module> arrayList = new ArrayList();
    Iterator<Module> iterator2 = ModuleManager.INSTANCE.getModules().iterator();
    while (iterator2.hasNext()) {
      Module module;
      if ((module = iterator2.next()).isEnabled())
        arrayList.add(module); 
    } 
    if (arrayList.isEmpty())
      return; 
    arrayList.sort(Comparator.<Module>comparingInt(paramModule -> paramclass_327.method_1727(paramModule.getName())).reversed());
    int i = class_310.method_22683().method_4486() - 10;
    int j = 72;
    Iterator<Module> iterator1 = arrayList.iterator();
    while (iterator1.hasNext()) {
      String str = ((Module)iterator1.next()).getName();
      int k = class_327.method_1727(str) + 14;
      int m = i - k;
      TimeUtil.drawRoundedRect(paramclass_332, m, j, k, 14.0F, 6.0F, -652993496, false);
      TimeUtil.drawOutline(paramclass_332, m, j, k, 14.0F, 6.0F, 1.0F, -869253035, false);
      TimeUtil.drawRoundedRect(paramclass_332, m, j, 2.0F, 14.0F, 2.0F, -9710683, false);
      paramclass_332.method_51433(class_327, str, m + 6, j + 3, -854277, false);
      j += 18;
    } 
  }
  
  public static String a() {
    return "E";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ConfigManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */