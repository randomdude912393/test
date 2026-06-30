package water.client;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import water.client.setting.Setting;

public final class PlayerUtility extends Module {
  private static PlayerUtility a;
  
  private final Setting<String> d = new Setting("Names", "");
  
  private final Setting<Boolean> e = new Setting("Anti Triggerbot", Boolean.TRUE);
  
  private final Setting<Boolean> f = new Setting("ESP Color", Boolean.TRUE);
  
  private final Setting<Boolean> g = new Setting("Auto Log", Boolean.TRUE);
  
  private final Setting<Boolean> h = new Setting("Spawner Protect", Boolean.TRUE);
  
  private final Setting<Color> i = new Setting("Friend Color", new Color(0, 200, 255));
  
  public PlayerUtility() {
    super("Friends", Category.CLIENT);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
    a = this;
  }
  
  public static boolean isFriend(String paramString) {
    if (a == null || !a.isEnabled() || paramString == null || paramString.isEmpty())
      return false; 
    paramString = paramString.trim().toLowerCase(Locale.ROOT);
    Iterator<String> iterator = a((String)a.d.getValue()).iterator();
    while (iterator.hasNext()) {
      if (((String)iterator.next()).equalsIgnoreCase(paramString))
        return true; 
    } 
    return false;
  }
  
  public static boolean isAntiTriggerbot() {
    return (a != null && ((Boolean)a.e.getValue()).booleanValue());
  }
  
  public static boolean isEspColor() {
    return (a != null && ((Boolean)a.f.getValue()).booleanValue());
  }
  
  public static boolean isAutoLog() {
    return (a != null && ((Boolean)a.g.getValue()).booleanValue());
  }
  
  public static boolean isSpawnerProtect() {
    return (a != null && ((Boolean)a.h.getValue()).booleanValue());
  }
  
  public static Color getColor() {
    Color color;
    return (a == null) ? new Color(0, 200, 255) : (((color = (Color)a.i.getValue()) == null) ? new Color(0, 200, 255) : ((color.getAlpha() == 0) ? new Color(color.getRed(), color.getGreen(), color.getBlue(), 255) : color));
  }
  
  public static void refreshCache() {}
  
  public static List<String> getNames() {
    return (a == null) ? List.of() : a((String)a.d.getValue());
  }
  
  public static void setNames(List<String> paramList) {
    if (a == null)
      return; 
    StringBuilder stringBuilder = new StringBuilder();
    Iterator<String> iterator = paramList.iterator();
    while (iterator.hasNext()) {
      String str;
      if (!(str = ((str = iterator.next()) == null) ? "" : str.trim()).isEmpty()) {
        if (!stringBuilder.isEmpty())
          stringBuilder.append(", "); 
        stringBuilder.append(str);
      } 
    } 
    a.d.setValue((paramList == null || paramList.isEmpty()) ? "" : stringBuilder.toString());
  }
  
  private static List<String> a(String paramString) {
    if (paramString == null || paramString.isBlank())
      return List.of(); 
    paramString = paramString.replace('\n', ',').replace('\r', ',');
    LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
    String[] arrayOfString;
    int i = (arrayOfString = paramString.split(",")).length;
    for (byte b = 0; b < i; b++) {
      String str;
      if (!(str = ((str = arrayOfString[b]) == null) ? "" : str.trim()).isEmpty())
        linkedHashSet.add(str.toLowerCase(Locale.ROOT)); 
    } 
    return new ArrayList<>(linkedHashSet);
  }
  
  public static String a() {
    return "N";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\PlayerUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */