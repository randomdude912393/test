package water.client.module;

import com.water.module.Category;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;
import water.client.Module;
import water.client.setting.Setting;

public final class ChatMacro extends Module {
  private final Setting<String> a = new Setting("Macro 1 Text", "");
  
  private final Setting<Integer> d = new Setting("Macro 1 Key", Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(348));
  
  private final Setting<String> e = new Setting("Macro 2 Text", "");
  
  private final Setting<Integer> f = new Setting("Macro 2 Key", Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(348));
  
  private final Setting<String> g = new Setting("Macro 3 Text", "");
  
  private final Setting<Integer> h = new Setting("Macro 3 Key", Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(348));
  
  private final Setting<String> i = new Setting("Macro 4 Text", "");
  
  private final Setting<Integer> j = new Setting("Macro 4 Key", Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(348));
  
  private final Setting<String> k = new Setting("Macro 5 Text", "");
  
  private final Setting<Integer> l = new Setting("Macro 5 Key", Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(348));
  
  private final Map<Integer, Boolean> m = new HashMap<>();
  
  public ChatMacro() {
    super("Chat Macro", Category.MISC);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
    addSetting(this.j);
    addSetting(this.k);
    addSetting(this.l);
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.field_1755 != null)
      return; 
    a(((Integer)this.d.getValue()).intValue(), (String)this.a.getValue());
    a(((Integer)this.f.getValue()).intValue(), (String)this.e.getValue());
    a(((Integer)this.h.getValue()).intValue(), (String)this.g.getValue());
    a(((Integer)this.j.getValue()).intValue(), (String)this.i.getValue());
    a(((Integer)this.l.getValue()).intValue(), (String)this.k.getValue());
  }
  
  private void a(int paramInt, String paramString) {
    if (paramInt <= 0 || paramString == null || paramString.isBlank())
      return; 
    boolean bool1 = a(paramInt);
    boolean bool2 = ((Boolean)this.m.getOrDefault(Integer.valueOf(paramInt), Boolean.FALSE)).booleanValue();
    if (bool1 && !bool2)
      a(paramString.trim()); 
    this.m.put(Integer.valueOf(paramInt), Boolean.valueOf(bool1));
  }
  
  private static boolean a(int paramInt) {
    if (mc.method_22683() == null)
      return false; 
    try {
      return (GLFW.glfwGetKey(mc.method_22683().method_4490(), paramInt) == 1);
    } catch (Exception exception) {
      return false;
    } 
  }
  
  private static void a(String paramString) {
    mc.execute(() -> {
          if (mc.field_1724 == null || mc.method_1562() == null)
            return; 
          if (paramString.startsWith("/")) {
            mc.method_1562().method_45730(paramString.substring(1));
            return;
          } 
          mc.method_1562().method_45729(paramString);
        });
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
      if (!((Boolean)Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass().getDeclaredMethod("validate", new Class[0]).invoke(Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0])).booleanValue())
        System.exit(1); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\ChatMacro.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */