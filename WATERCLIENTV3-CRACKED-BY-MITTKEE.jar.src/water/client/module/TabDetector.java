package water.client.module;

import com.water.module.Category;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_640;
import water.client.ClickGUIManager;
import water.client.Module;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;

public final class TabDetector extends Module {
  private final ModeSetting a = new ModeSetting("Detect", "List", new String[] { "Any", "List" });
  
  private final Setting<String> d = new Setting("Target Players", "");
  
  private final ModeSetting e = new ModeSetting("Notification Mode", "Both", new String[] { "Chat", "Toast", "Both" });
  
  private final Setting<Boolean> f = new Setting("Log Offline", Boolean.TRUE);
  
  private final Set<String> g = new HashSet<>();
  
  private final Set<String> h = new HashSet<>();
  
  public TabDetector() {
    super("TabDetector", Category.MISC);
    this.d.visibleWhen(() -> Boolean.valueOf(this.a.is("List")));
    addSetting((Setting)this.a);
    addSetting(this.d);
    addSetting((Setting)this.e);
    addSetting(this.f);
  }
  
  public final void onEnable() {
    this.g.clear();
    this.h.clear();
    Set<String> set = this.h;
    TabDetector tabDetector = this;
    set.clear();
    if (mc.method_1562() != null) {
      boolean bool;
      tabDetector = (bool = tabDetector.a.is("Any")) ? (TabDetector)Set.of() : (TabDetector)a((String)tabDetector.d.getValue());
      if (bool || !tabDetector.isEmpty()) {
        Iterator<class_640> iterator = mc.method_1562().method_2880().iterator();
        while (iterator.hasNext()) {
          String str;
          if (!(str = a(iterator.next())).isEmpty() && (mc.field_1724 == null || !str.equalsIgnoreCase(mc.field_1724.method_5477().getString())) && (bool || a((Set<String>)tabDetector, str)))
            set.add(str); 
        } 
      } 
    } 
  }
  
  public final void onDisable() {
    this.g.clear();
    this.h.clear();
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.field_1687 == null || mc.method_1562() == null)
      return; 
    boolean bool;
    Set<String> set = (Set<String>)((bool = this.a.is("Any")) ? Set.of() : a((String)this.d.getValue()));
    if (!bool && set.isEmpty()) {
      this.g.clear();
      this.h.clear();
      return;
    } 
    this.g.clear();
    Iterator<class_640> iterator = mc.method_1562().method_2880().iterator();
    while (iterator.hasNext()) {
      String str;
      if (!(str = a(iterator.next())).isEmpty() && (mc.field_1724 == null || !str.equalsIgnoreCase(mc.field_1724.method_5477().getString())) && (bool || a(set, str)))
        this.g.add(str); 
    } 
    HashSet<String> hashSet;
    (hashSet = new HashSet<>(this.g)).removeAll(this.h);
    if (!hashSet.isEmpty()) {
      set = hashSet;
      TabDetector tabDetector = this;
      String str = String.join(", ", (Iterable)set);
      str = (set.size() == 1) ? ("Target player joined: " + str) : ("Target players joined: " + str);
      tabDetector.a(str, (set.size() == 1) ? "Target Player Joined!" : "Target Players Joined!", -1938838);
    } 
    if (((Boolean)this.f.getValue()).booleanValue()) {
      HashSet<String> hashSet1;
      (hashSet1 = new HashSet<>(this.h)).removeAll(this.g);
      if (!hashSet1.isEmpty()) {
        set = hashSet1;
        TabDetector tabDetector = this;
        String str = String.join(", ", (Iterable)set);
        str = (set.size() == 1) ? ("Target player left: " + str) : ("Target players left: " + str);
        tabDetector.a(str, (set.size() == 1) ? "Target Player Left!" : "Target Players Left!", -11152222);
      } 
    } 
    this.h.clear();
    this.h.addAll(this.g);
  }
  
  private void a(String paramString1, String paramString2, int paramInt) {
    String str = (String)this.e.getValue();
    boolean bool2 = ("Chat".equalsIgnoreCase(str) || "Both".equalsIgnoreCase(str)) ? true : false;
    boolean bool1 = ("Toast".equalsIgnoreCase(str) || "Both".equalsIgnoreCase(str)) ? true : false;
    if (bool2)
      try {
        mc.field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[TabDetector] " + paramString1));
      } catch (Throwable throwable) {} 
    if (bool1)
      ClickGUIManager.INSTANCE.push("TabDetector", paramString2, class_1799.field_8037, paramInt); 
  }
  
  private static String a(class_640 paramclass_640) {
    try {
      if (paramclass_640 == null || paramclass_640.method_2966() == null)
        return ""; 
      try {
        String str;
        return ((str = paramclass_640.method_2966().name()) == null) ? "" : str;
      } catch (Throwable throwable) {
        return "";
      } 
    } catch (Throwable throwable) {
      return "";
    } 
  }
  
  private static boolean a(Set<String> paramSet, String paramString) {
    return paramSet.contains(paramString.toLowerCase(Locale.ROOT));
  }
  
  private static Set<String> a(String paramString) {
    if (paramString == null || paramString.isBlank())
      return Set.of(); 
    paramString = paramString.replace('\n', ',').replace('\r', ',');
    LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
    String[] arrayOfString;
    int i = (arrayOfString = paramString.split(",")).length;
    for (byte b = 0; b < i; b++) {
      String str;
      if (!(str = ((str = arrayOfString[b]) == null) ? "" : str.trim()).isEmpty())
        linkedHashSet.add(str.toLowerCase(Locale.ROOT)); 
    } 
    return linkedHashSet;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\TabDetector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */