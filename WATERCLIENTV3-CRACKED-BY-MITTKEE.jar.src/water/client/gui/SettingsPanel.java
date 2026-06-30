package water.client.gui;

import com.water.module.Category;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.minecraft.class_7172;
import water.client.Module;

public final class SettingsPanel extends Module {
  private double a = 1.0D;
  
  private boolean d = false;
  
  private static Field e;
  
  public SettingsPanel() {
    super("FullBright", Category.RENDER);
  }
  
  public final void onEnable() {
    if (mc.field_1690 == null)
      return; 
    this.a = ((Double)mc.field_1690.method_42473().method_41753()).doubleValue();
    a(10.0D);
    this.d = true;
  }
  
  public final void onDisable() {
    if (!this.d)
      return; 
    a(this.a);
    this.d = false;
  }
  
  public final void onTick() {
    if (!this.d || mc.field_1690 == null)
      return; 
    try {
      if (Math.abs(((Double)mc.field_1690.method_42473().method_41753()).doubleValue() - 10.0D) > 1.0E-4D)
        a(10.0D); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static void a(double paramDouble) {
    class_7172<?> class_7172 = mc.field_1690.method_42473();
    Field field;
    if ((field = e) == null)
      e = field = a(class_7172); 
    if (field != null)
      try {
        field.set(class_7172, Double.valueOf(paramDouble));
        Double double_;
        if ((double_ = (Double)class_7172.method_41753()) != null && Math.abs(double_.doubleValue() - paramDouble) <= 1.0E-4D)
          return; 
        e = null;
      } catch (Exception exception) {} 
    try {
      class_7172.method_41748(Double.valueOf(paramDouble));
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static Field a(class_7172<?> paramclass_7172) {
    Object object;
    try {
      object = paramclass_7172.method_41753();
    } catch (Exception exception) {
      object = null;
    } 
    Field field = null;
    Field[] arrayOfField;
    int i = (arrayOfField = class_7172.class.getDeclaredFields()).length;
    for (byte b = 0; b < i; b++) {
      Field field1;
      if (!Modifier.isStatic((field1 = arrayOfField[b]).getModifiers())) {
        if ("value".equals(field1.getName()))
          field = field1; 
        field1.setAccessible(true);
        try {
          Object object1 = field1.get(paramclass_7172);
          if ((object == null) ? (object1 == null) : object.equals(object1))
            return field1; 
        } catch (Exception exception) {}
      } 
    } 
    if (field != null) {
      field.setAccessible(true);
      return field;
    } 
    return null;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\SettingsPanel.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */