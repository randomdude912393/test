package water.client.gui;

import com.water.module.Category;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import water.client.ClickGUIManager;
import water.client.Module;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;

public final class PanelRenderer extends Module {
  private final ModeSetting a = new ModeSetting("Notification Mode", "Both", new String[] { "Chat", "Toast", "Both" });
  
  private final Setting<Boolean> d = new Setting("Notify Thunder", Boolean.TRUE);
  
  private Boolean e = null;
  
  private Boolean f = null;
  
  public PanelRenderer() {
    super("WeatherNotifier", Category.MISC);
    addSetting((Setting)this.a);
    addSetting(this.d);
  }
  
  public final void onEnable() {
    this.e = null;
    this.f = null;
  }
  
  public final void onDisable() {
    this.e = null;
    this.f = null;
  }
  
  public final void onTick() {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    boolean bool1 = mc.field_1687.method_8419();
    boolean bool2 = mc.field_1687.method_8546();
    if (this.e == null) {
      this.e = Boolean.valueOf(bool1);
      this.f = Boolean.valueOf(bool2);
      return;
    } 
    if (bool1 && !this.e.booleanValue()) {
      a("The rain started.", "Rain Started", -10835482);
    } else if (!bool1 && this.e.booleanValue()) {
      a("The rain stopped.", "Rain Stopped", -340971);
    } 
    if (((Boolean)this.d.getValue()).booleanValue())
      if (bool2 && !this.f.booleanValue()) {
        a("A thunderstorm started.", "Thunder Started", -4879105);
      } else if (!bool2 && this.f.booleanValue()) {
        a("The thunderstorm ended.", "Thunder Ended", -340971);
      }  
    this.e = Boolean.valueOf(bool1);
    this.f = Boolean.valueOf(bool2);
  }
  
  private void a(String paramString1, String paramString2, int paramInt) {
    String str = (String)this.a.getValue();
    boolean bool2 = ("Chat".equalsIgnoreCase(str) || "Both".equalsIgnoreCase(str)) ? true : false;
    boolean bool1 = ("Toast".equalsIgnoreCase(str) || "Both".equalsIgnoreCase(str)) ? true : false;
    if (bool2)
      try {
        mc.field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[WeatherNotifier] " + paramString1));
      } catch (Throwable throwable) {} 
    if (bool1)
      ClickGUIManager.INSTANCE.push("WeatherNotifier", paramString2, class_1799.field_8037, paramInt); 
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\PanelRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */