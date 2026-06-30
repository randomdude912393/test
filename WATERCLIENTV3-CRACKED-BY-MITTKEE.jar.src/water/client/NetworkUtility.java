package water.client;

import com.water.module.Category;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_9334;
import org.lwjgl.glfw.GLFW;
import water.client.setting.Setting;

public final class NetworkUtility extends ModuleActivationKey {
  private final Setting<Float> d = new Setting("Switch Delay", Float.valueOf(0.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private final Setting<Float> e = new Setting("Glowstone Delay", Float.valueOf(0.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private final Setting<Float> f = new Setting("Explode Delay", Float.valueOf(0.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private final Setting<Float> g = new Setting("Totem Slot", Float.valueOf(1.0F), Float.valueOf(1.0F), Float.valueOf(9.0F));
  
  private final Setting<Boolean> h = new Setting("Switch Back", Boolean.FALSE);
  
  private int i;
  
  private int j;
  
  private int k;
  
  private boolean l = false;
  
  public NetworkUtility() {
    super("Anchor Macro", Category.COMBAT);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
  }
  
  public final void onEnable() {
    d();
    this.l = false;
    super.onEnable();
  }
  
  public final void onDisable() {
    d();
    this.l = false;
    super.onDisable();
  }
  
  public final void onPacketReceive(class_2596<?> paramclass_2596) {
    if (((Boolean)this.h.getValue()).booleanValue() && this.l && paramclass_2596 instanceof net.minecraft.class_2749) {
      this.l = false;
      int i;
      if (mc.field_1724 != null && (i = a(class_1802.field_23141)) != -1)
        mc.field_1724.method_31548().method_61496(i); 
    } 
  }
  
  public final void onTick() {
    class_3965 class_3965;
    if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1761 == null)
      return; 
    if (mc.field_1755 != null)
      return; 
    boolean bool1 = (mc.field_1724.method_6047().method_7909().method_57347().method_57832(class_9334.field_50075) || mc.field_1724.method_6079().method_7909().method_57347().method_57832(class_9334.field_50075)) ? true : false;
    boolean bool2 = (mc.field_1724.method_6047().method_7909() instanceof net.minecraft.class_1819 || mc.field_1724.method_6079().method_7909() instanceof net.minecraft.class_1819) ? true : false;
    boolean bool = c();
    if (((bool1 || bool2) && bool))
      return; 
    if (!c()) {
      d();
      return;
    } 
    NetworkUtility networkUtility = this;
    class_239 class_239;
    if (class_239 = mc.field_1765 instanceof class_3965) {
      class_3965 = (class_3965)class_239;
    } else {
      return;
    } 
    class_2338 class_2338 = class_3965.method_17777();
    class_2680 class_2680;
    if (class_3965.method_17783() == class_239.class_240.field_1332 && (class_2680 = mc.field_1687.method_8320(class_2338)).method_27852(class_2246.field_23152)) {
      mc.field_1690.field_1904.method_23481(false);
      if (((Integer)class_2680.method_11654((class_2769)class_4969.field_23153)).intValue() == 0) {
        if (!mc.field_1724.method_6047().method_31574(class_1802.field_8801)) {
          if (networkUtility.i < ((Float)networkUtility.d.getValue()).intValue()) {
            networkUtility.i++;
            return;
          } 
          networkUtility.i = 0;
          mc.field_1724.method_31548().method_61496(i);
          int i;
          if (((i = a(class_1802.field_8801)) != -1)) {
            if (mc.field_1724.method_6047().method_31574(class_1802.field_8801)) {
              if (networkUtility.j < ((Float)networkUtility.e.getValue()).intValue()) {
                networkUtility.j++;
                return;
              } 
              networkUtility.j = 0;
              a(class_3965);
            } 
            return;
          } 
          return;
        } 
      } else {
        int i = Math.max(0, Math.min(8, ((Float)networkUtility.g.getValue()).intValue() - 1));
        if (mc.field_1724.method_31548().method_67532() != i) {
          if (networkUtility.i < ((Float)networkUtility.d.getValue()).intValue()) {
            networkUtility.i++;
            return;
          } 
          networkUtility.i = 0;
          mc.field_1724.method_31548().method_61496(i);
        } 
        if (mc.field_1724.method_31548().method_67532() == i) {
          if (networkUtility.k < ((Float)networkUtility.f.getValue()).intValue()) {
            networkUtility.k++;
            return;
          } 
          networkUtility.k = 0;
          a(class_3965);
          if (((Boolean)networkUtility.h.getValue()).booleanValue())
            networkUtility.l = true; 
        } 
        return;
      } 
    } else {
      return;
    } 
    if (mc.field_1724.method_6047().method_31574(class_1802.field_8801)) {
      if (networkUtility.j < ((Float)networkUtility.e.getValue()).intValue()) {
        networkUtility.j++;
        return;
      } 
      networkUtility.j = 0;
      a(class_3965);
    } 
  }
  
  private static boolean c() {
    return (mc.method_22683() != null && GLFW.glfwGetMouseButton(mc.method_22683().method_4490(), 1) == 1);
  }
  
  private static int a(class_1792 paramclass_1792) {
    for (byte b = 0; b < 9; b++) {
      if (mc.field_1724.method_31548().method_5438(b).method_31574(paramclass_1792))
        return b; 
    } 
    return -1;
  }
  
  private static void a(class_3965 paramclass_3965) {
    mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, paramclass_3965);
    mc.field_1724.method_6104(class_1268.field_5808);
  }
  
  private void d() {
    this.i = 0;
    this.j = 0;
    this.k = 0;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\NetworkUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */