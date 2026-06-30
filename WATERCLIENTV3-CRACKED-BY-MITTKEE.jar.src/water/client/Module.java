package water.client;

import com.water.module.Category;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_4587;
import net.minecraft.class_6880;
import water.client.setting.Setting;

public abstract class Module {
  private final String a;
  
  private final Category d;
  
  boolean b;
  
  int c = 0;
  
  private boolean e = false;
  
  public boolean wasBindPressed = false;
  
  private final List<Setting<?>> f = new ArrayList<>();
  
  public static final class_310 mc = class_310.method_1551();
  
  private static final boolean g = a();
  
  public Module(String paramString, Category paramCategory) {
    this.a = paramString;
    this.d = paramCategory;
    this.b = false;
  }
  
  public void addSetting(Setting<?> paramSetting) {
    this.f.add(paramSetting);
  }
  
  public List<Setting<?>> getSettings() {
    return this.f;
  }
  
  public String getName() {
    return this.a;
  }
  
  public Category getCategory() {
    return this.d;
  }
  
  public void setEnabled(boolean paramBoolean) {
    this.b = paramBoolean;
    if (paramBoolean) {
      onEnable();
    } else {
      onDisable();
    } 
    try {
      class_310 class_3101;
      if ((class_3101 = class_310.method_1551()) != null && class_3101.field_1724 != null && class_3101.field_1687 != null)
        class_3101.field_1687.method_60511((class_1297)class_3101.field_1724, class_3101.field_1724.method_23317(), class_3101.field_1724.method_23318(), class_3101.field_1724.method_23321(), (class_6880)class_3417.field_15015, class_3419.field_15250, 1.0F, paramBoolean ? 1.2F : 0.8F); 
    } catch (Exception exception) {}
    ModuleManager.INSTANCE.saveConfig();
  }
  
  public boolean isEnabled() {
    return this.b;
  }
  
  public void toggle() {
    setEnabled(!this.b);
  }
  
  public void onBindPressed() {
    toggle();
  }
  
  public int getBind() {
    return this.c;
  }
  
  public void setBind(int paramInt) {
    this.c = paramInt;
    ModuleManager.INSTANCE.saveConfig();
  }
  
  public boolean isExpanded() {
    return this.e;
  }
  
  public void setExpanded(boolean paramBoolean) {
    this.e = paramBoolean;
  }
  
  public void onEnable() {}
  
  public void onDisable() {}
  
  public void onTick() {}
  
  public void onRender(class_4587 paramclass_4587, float paramFloat) {}
  
  public void onPacketReceive(class_2596<?> paramclass_2596) {}
  
  public boolean onPacketSend(class_2596<?> paramclass_2596) {
    return false;
  }
  
  public static String b() {
    return "_";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\Module.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */