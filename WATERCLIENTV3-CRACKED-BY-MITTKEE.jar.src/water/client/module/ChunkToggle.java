package water.client.module;

import com.water.module.Category;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.minecraft.class_315;
import net.minecraft.class_7172;
import water.client.Module;
import water.client.setting.Setting;

public final class ChunkToggle extends Module {
  private final Setting<Float> a = new Setting("Low Chunks", Float.valueOf(2.0F), Float.valueOf(2.0F), Float.valueOf(32.0F));
  
  private int d = -1;
  
  public ChunkToggle() {
    super("Chunk Toggle", Category.MISC);
    addSetting(this.a);
  }
  
  public final void onEnable() {
    if (mc.field_1690 == null)
      return; 
    this.d = a();
    if (this.d < 2)
      this.d = 32; 
    a(Math.max(2, ((Float)this.a.getValue()).intValue()));
  }
  
  public final void onDisable() {
    if (mc.field_1690 == null || this.d < 2)
      return; 
    a(this.d);
    this.d = -1;
  }
  
  private static int a() {
    try {
      Field[] arrayOfField;
      int i = (arrayOfField = class_315.class.getDeclaredFields()).length;
      for (byte b = 0; b < i; b++) {
        field.setAccessible(true);
        Object object;
        Field field;
        String str;
        if (!Modifier.isStatic((field = arrayOfField[b]).getModifiers()) && ((str = field.getName()).equals("viewDistance") || str.contains("viewDistance") || (str.contains("view") && str.contains("istance"))) && object = field.get(mc.field_1690) instanceof class_7172)
          return ((Integer)((class_7172)object).method_41753()).intValue(); 
      } 
    } catch (Exception exception) {}
    return mc.field_1690.method_38521();
  }
  
  private static void a(int paramInt) {
    try {
      class_7172 class_7172;
      (class_7172 = mc.field_1690.method_42503()).method_41748(Integer.valueOf(paramInt));
      if (((Integer)class_7172.method_41753()).intValue() == paramInt) {
        c();
        return;
      } 
      Field[] arrayOfField;
      int i = (arrayOfField = class_7172.class.getDeclaredFields()).length;
      for (byte b = 0; b < i; b++) {
        Field field;
        if (!Modifier.isStatic((field = arrayOfField[b]).getModifiers())) {
          field.setAccessible(true);
          try {
            if (field.get(class_7172) instanceof Integer) {
              field.set(class_7172, Integer.valueOf(paramInt));
              c();
              return;
            } 
          } catch (Exception exception) {}
        } 
      } 
    } catch (Exception exception) {}
    c();
  }
  
  private static void c() {
    try {
      if (mc.field_1769 != null)
        mc.field_1769.method_3292(); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\ChunkToggle.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */