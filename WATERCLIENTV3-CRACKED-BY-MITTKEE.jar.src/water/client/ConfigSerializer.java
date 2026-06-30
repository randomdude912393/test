package water.client;

import com.water.module.Category;
import java.awt.Color;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;

public final class ConfigSerializer extends Module {
  private static ConfigSerializer a;
  
  private final Setting<Color> d = new Setting("Color", new Color(255, 0, 200, 255));
  
  private final Setting<Color> e = new Setting("Background", new Color(30, 15, 40, 255));
  
  private final Setting<Boolean> f = new Setting("Animations", Boolean.TRUE);
  
  private final Setting<Double> g = new Setting("Tracer Width", Double.valueOf(2.0D), Double.valueOf(1.0D), Double.valueOf(6.0D));
  
  private final ModeSetting h = new ModeSetting("Menu Size", "3", new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10" });
  
  public ConfigSerializer() {
    super("Water +", Category.CLIENT);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    a = this;
  }
  
  public static int getAccentARGB() {
    Color color;
    return (color = getAccentColor()).getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
  }
  
  public static Color getAccentColor() {
    return (a == null) ? new Color(255, 0, 200, 255) : (Color)a.d.getValue();
  }
  
  public static int getBackgroundARGB() {
    Color color;
    return (color = getBackgroundColor()).getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
  }
  
  public static Color getBackgroundColor() {
    Color color;
    return (a == null) ? new Color(30, 15, 40, 255) : (((color = (Color)a.e.getValue()) == null) ? new Color(30, 15, 40, 255) : ((color.getAlpha() < 200) ? new Color(color.getRed(), color.getGreen(), color.getBlue(), 255) : color));
  }
  
  public static boolean animationsEnabled() {
    return (a == null) ? true : ((Boolean)a.f.getValue()).booleanValue();
  }
  
  public static int menuSizePercent() {
    if (a == null)
      return 5; 
    try {
      return Integer.parseInt((String)a.h.getValue());
    } catch (Exception exception) {
      return 5;
    } 
  }
  
  public static float tracerLineWidth() {
    if (a == null)
      return 2.0F; 
    double d = 2.0D;
    try {
      d = ((Double)a.g.getValue()).doubleValue();
    } catch (Exception exception) {}
    if (Double.isNaN(d) || Double.isInfinite(d))
      d = 1.0D; 
    if (d < 1.0D)
      d = 1.0D; 
    if (d > 6.0D)
      d = 6.0D; 
    return (float)d;
  }
  
  public static String a() {
    return "I";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ConfigSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */