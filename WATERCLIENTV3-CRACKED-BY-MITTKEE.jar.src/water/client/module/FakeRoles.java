package water.client.module;

import com.water.module.Category;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import water.client.Module;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;

public final class FakeRoles extends Module {
  public static FakeRoles instance;
  
  private final ModeSetting a = new ModeSetting("Role", "None", new String[] { "None", "SRMOD", "MEDIA", "SRADMIN" });
  
  private static final boolean d = a();
  
  public FakeRoles() {
    super("FakeRoles", Category.DONUT);
    instance = this;
    addSetting((Setting)this.a);
  }
  
  public static boolean isActive() {
    return (instance != null && instance.isEnabled() && !instance.a.is("None") && mc != null && mc.field_1724 != null);
  }
  
  public static String getActiveRole() {
    return !isActive() ? null : (String)instance.a.getValue();
  }
  
  public static String getPlayerName() {
    return (mc != null && mc.method_1548() != null) ? mc.method_1548().method_1676() : null;
  }
  
  public static class_2561 modifyChatText(class_2561 paramclass_2561) {
    int i;
    if (isActive() && paramclass_2561 != null) {
      String str;
      if ((str = getPlayerName()) != null && !str.isBlank()) {
        String str1;
        if (!(str1 = paramclass_2561.getString()).contains(str))
          return paramclass_2561; 
        paramclass_2561 = a(str);
        int j = str1.indexOf(str);
        class_5250 class_5250 = class_2561.method_43473();
        if (j > 0)
          class_5250.method_10852((class_2561)class_2561.method_43470(str1.substring(0, j))); 
        class_5250.method_10852(paramclass_2561);
        if ((i = j + str.length()) < str1.length())
          class_5250.method_10852((class_2561)class_2561.method_43470(str1.substring(i))); 
        return (class_2561)class_5250;
      } 
      return i;
    } 
    return i;
  }
  
  public static class_2561 buildPrefixedDisplayName(String paramString) {
    return (isActive() && paramString != null) ? a(paramString) : null;
  }
  
  public static String getPrefixedNameString() {
    String str;
    return !isActive() ? null : (((str = getPlayerName()) == null) ? null : a(str).getString());
  }
  
  public static class_2583 getRolePrefixStyle() {
    if (!isActive())
      return class_2583.field_24360; 
    switch ((String)instance.a.getValue()) {
      case "SRMOD":
        return a(5635925);
      case "MEDIA":
        return a(16733695);
      case "SRADMIN":
        return a(16733525);
    } 
    return class_2583.field_24360;
  }
  
  public static class_2583 getRoleBracketStyle() {
    return isActive() ? class_2583.field_24360.method_27703(class_5251.method_27717(8355711)).method_10982(Boolean.FALSE) : class_2583.field_24360;
  }
  
  public static class_2583 getRolePrefixStyleForChar(int paramInt) {
    return (paramInt != 91 && paramInt != 93 && !Character.isWhitespace(paramInt)) ? getRolePrefixStyle() : getRoleBracketStyle();
  }
  
  public static class_2583 getRoleNameStyle() {
    if (!isActive())
      return class_2583.field_24360; 
    switch ((String)instance.a.getValue()) {
      case "SRMOD":
        return a(5635925);
      case "MEDIA":
        return class_2583.field_24360.method_27703(class_5251.method_27717(16777215)).method_10982(Boolean.FALSE);
      case "SRADMIN":
        return a(16733525);
    } 
    return class_2583.field_24360;
  }
  
  public static String getRolePrefixString() {
    if (!isActive())
      return null; 
    switch ((String)instance.a.getValue()) {
      case "SRMOD":
        return "[SR.MOD] ";
      case "MEDIA":
        return "[MEDIA] ";
      case "SRADMIN":
        return "[SR.ADMIN] ";
    } 
    return null;
  }
  
  private static class_2561 a(String paramString) {
    switch ((String)instance.a.getValue()) {
      case "SRMOD":
        return b(paramString);
      case "MEDIA":
        return c(paramString);
      case "SRADMIN":
        return d(paramString);
    } 
    return (class_2561)class_2561.method_43470(paramString);
  }
  
  private static class_2561 b(String paramString) {
    class_5250 class_5250;
    a(class_5250 = class_2561.method_43473(), "SR.MOD", a(5635925));
    class_5250.method_10852((class_2561)class_2561.method_43470(paramString).method_10862(getRoleNameStyle()));
    return (class_2561)class_5250;
  }
  
  private static class_2561 c(String paramString) {
    class_5250 class_5250;
    a(class_5250 = class_2561.method_43473(), "MEDIA", a(16733695));
    class_5250.method_10852((class_2561)class_2561.method_43470(paramString).method_10862(getRoleNameStyle()));
    return (class_2561)class_5250;
  }
  
  private static class_2561 d(String paramString) {
    class_5250 class_5250;
    a(class_5250 = class_2561.method_43473(), "SR.ADMIN", a(16733525));
    class_5250.method_10852((class_2561)class_2561.method_43470(paramString).method_10862(getRoleNameStyle()));
    return (class_2561)class_5250;
  }
  
  private static void a(class_5250 paramclass_5250, String paramString, class_2583 paramclass_2583) {
    class_2583 class_25831 = class_2583.field_24360.method_27703(class_5251.method_27717(8355711)).method_10982(Boolean.FALSE);
    paramclass_5250.method_10852((class_2561)class_2561.method_43470("[").method_10862(class_25831));
    paramclass_5250.method_10852((class_2561)class_2561.method_43470(paramString).method_10862(paramclass_2583));
    paramclass_5250.method_10852((class_2561)class_2561.method_43470("] ").method_10862(class_25831));
  }
  
  private static class_2583 a(int paramInt) {
    return class_2583.field_24360.method_27703(class_5251.method_27717(paramInt)).method_10982(Boolean.TRUE);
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\FakeRoles.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */