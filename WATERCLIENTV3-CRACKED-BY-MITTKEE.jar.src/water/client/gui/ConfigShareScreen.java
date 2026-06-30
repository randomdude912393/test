package water.client.gui;

import com.water.module.Category;
import net.minecraft.class_1959;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import water.client.Module;
import water.client.setting.Setting;

public final class ConfigShareScreen extends Module {
  public static ConfigShareScreen instance;
  
  private final Setting<Boolean> a = new Setting("Rain", Boolean.TRUE);
  
  private final Setting<Boolean> d = new Setting("Snow", Boolean.TRUE);
  
  private final Setting<Boolean> e = new Setting("Thunder", Boolean.TRUE);
  
  private static final boolean f = a();
  
  public ConfigShareScreen() {
    super("NoRender", Category.RENDER);
    instance = this;
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
  }
  
  public static boolean isActive() {
    return (instance != null && instance.isEnabled() && mc != null && mc.field_1687 != null);
  }
  
  public static boolean hideRain() {
    return (isActive() && ((Boolean)instance.a.getValue()).booleanValue());
  }
  
  public static boolean hideSnow() {
    return (isActive() && ((Boolean)instance.d.getValue()).booleanValue());
  }
  
  public static boolean hideThunder() {
    return (isActive() && ((Boolean)instance.e.getValue()).booleanValue());
  }
  
  public static boolean hideAllPrecipitation() {
    return (hideRain() && hideSnow());
  }
  
  public static boolean hideRainGradient() {
    return hideAllPrecipitation();
  }
  
  public static class_1959.class_1963 filterPrecipitation(class_1959.class_1963 paramclass_1963) {
    return (!isActive() || paramclass_1963 == null) ? paramclass_1963 : ((paramclass_1963 == class_1959.class_1963.field_9382 && hideRain()) ? class_1959.class_1963.field_9384 : ((paramclass_1963 == class_1959.class_1963.field_9383 && hideSnow()) ? class_1959.class_1963.field_9384 : paramclass_1963));
  }
  
  public static boolean shouldCancelWeatherSound(class_3414 paramclass_3414) {
    return (!isActive() || paramclass_3414 == null) ? false : ((hideRain() && (paramclass_3414 == class_3417.field_14946 || paramclass_3414 == class_3417.field_15020)) ? true : ((hideThunder() && (paramclass_3414 == class_3417.field_14865 || paramclass_3414 == class_3417.field_14956))));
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\ConfigShareScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */