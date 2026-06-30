package water.client.module;

import com.water.module.Category;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import org.lwjgl.glfw.GLFW;
import water.client.ModuleActivationKey;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;

public final class FreeLook extends ModuleActivationKey {
  public static FreeLook instance;
  
  private final ModeSetting d = new ModeSetting("Mode", "Hold", new String[] { "Activation Mode" }, new String[] { "Hold", "Toggle" });
  
  private final Setting<Float> e = new Setting("Distance", Float.valueOf(4.0F), Float.valueOf(1.0F), Float.valueOf(15.0F));
  
  private final Setting<Boolean> f = new Setting("Wall Clip", Boolean.TRUE);
  
  private final Setting<Float> g = new Setting("Sensitivity", Float.valueOf(1.0F), Float.valueOf(0.1F), Float.valueOf(3.0F));
  
  private final Setting<Boolean> h = new Setting("Invert Y", Boolean.FALSE);
  
  private boolean i;
  
  private class_5498 j;
  
  private boolean k;
  
  private float l;
  
  private float m;
  
  public FreeLook() {
    super("FreeLook", Category.MISC);
    instance = this;
    addSetting((Setting)this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
  }
  
  public final void onEnable() {
    this.i = false;
    this.j = null;
  }
  
  public final void onDisable() {
    g();
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.field_1690 == null || mc.method_22683() == null) {
      g();
      return;
    } 
    if (d()) {
      int i;
      if (((i = getActivationKey()) != 0 && GLFW.glfwGetKey(mc.method_22683().method_4490(), i) == 1)) {
        e();
        return;
      } 
      g();
      return;
    } 
    if (this.i)
      f(); 
  }
  
  public final void onActivationKeyPressed() {
    if (!isEnabled() || d())
      return; 
    if (this.i) {
      g();
      return;
    } 
    e();
  }
  
  public final boolean isCameraActive() {
    return (isEnabled() && this.i && mc.field_1724 != null);
  }
  
  public final void consumeMouseDelta(double paramDouble1, double paramDouble2) {
    if (!isCameraActive())
      return; 
    double d1 = ((Boolean)this.h.getValue()).booleanValue() ? -1.0D : 1.0D;
    double d2 = 0.15D * getSensitivity();
    this.l = class_3532.method_15393(this.l + (float)(paramDouble1 * d2));
    this.m = class_3532.method_15363(this.m + (float)(paramDouble2 * d2 * d1), -90.0F, 90.0F);
  }
  
  public final float getCameraYaw() {
    return this.l;
  }
  
  public final float getCameraPitch() {
    return this.m;
  }
  
  public final float getDistance() {
    return class_3532.method_15363(((Float)this.e.getValue()).floatValue(), 1.0F, 15.0F);
  }
  
  public final boolean shouldWallClip() {
    return ((Boolean)this.f.getValue()).booleanValue();
  }
  
  public final float getSensitivity() {
    return class_3532.method_15363(((Float)this.g.getValue()).floatValue(), 0.1F, 3.0F);
  }
  
  private boolean d() {
    return this.d.is("Hold");
  }
  
  private void e() {
    if (this.i || mc.field_1724 == null || mc.field_1690 == null) {
      f();
      return;
    } 
    this.j = mc.field_1690.method_31044();
    this.k = mc.field_1730;
    mc.field_1690.method_31043(class_5498.field_26665);
    mc.field_1730 = false;
    this.l = mc.field_1724.method_36454();
    this.m = mc.field_1724.method_36455();
    this.i = true;
  }
  
  private void f() {
    if (!this.i || mc.field_1690 == null)
      return; 
    if (!mc.field_1690.method_31044().method_31035() && !mc.field_1690.method_31044().method_31034())
      return; 
    mc.field_1690.method_31043(class_5498.field_26665);
    mc.field_1730 = false;
  }
  
  private void g() {
    if (!this.i)
      return; 
    this.i = false;
    if (mc.field_1690 != null)
      mc.field_1690.method_31043((this.j == null) ? class_5498.field_26664 : this.j); 
    mc.field_1730 = this.k;
  }
  
  public static String c() {
    return "2";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\FreeLook.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */