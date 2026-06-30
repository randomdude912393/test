package water.client.module;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2818;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.lwjgl.opengl.GL11;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class AutoTotem extends Module {
  private final Setting<Color> a = new Setting("Color", new Color(255, 80, 80));
  
  private final CopyOnWriteArrayList<class_2338> d = new CopyOnWriteArrayList<>();
  
  public static AutoTotem INSTANCE;
  
  private final Set<class_2338> e = ConcurrentHashMap.newKeySet();
  
  private long f = 0L;
  
  private int g = 0;
  
  public AutoTotem() {
    super("Spawner Notifier", Category.RENDER);
    addSetting(this.a);
    INSTANCE = this;
  }
  
  public final void onEnable() {
    this.d.clear();
    this.e.clear();
    this.g = 0;
  }
  
  public final void onDisable() {
    this.d.clear();
    this.e.clear();
  }
  
  public final void onTick() {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    this.g++;
    if (this.g % 40 != 0)
      return; 
    this.g = 0;
    class_1923 class_1923 = mc.field_1724.method_31476();
    int i = Math.min(mc.field_1690.method_38521(), 8);
    ArrayList<class_2338> arrayList = new ArrayList();
    for (int j = -i; j <= i; j++) {
      for (int k = -i; k <= i; k++) {
        class_2818 class_2818;
        if ((class_2818 = mc.field_1687.method_2935().method_12126(class_1923.field_9181 + j, class_1923.field_9180 + k, false)) != null) {
          Iterator<class_2586> iterator = class_2818.method_12214().values().iterator();
          while (iterator.hasNext()) {
            class_2586 class_2586;
            if (class_2586 = iterator.next() instanceof class_2636) {
              class_2338 class_2338 = ((class_2636)class_2586).method_11016();
              arrayList.add(class_2338);
              if (!this.e.contains(class_2338)) {
                this.e.add(class_2338);
                long l;
                if ((l = System.currentTimeMillis()) - this.f > 5000L) {
                  this.f = l;
                  mc.field_1687.method_43128((class_1297)mc.field_1724, mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321(), class_3417.field_14627, class_3419.field_15250, 1.0F, 1.2F);
                } 
                String str = "§a[SpawnerNotifier] §fSpawner found at §e" + class_2338.method_10263() + ", " + class_2338.method_10264() + ", " + class_2338.method_10260();
                for (byte b = 0; b < 4; b++)
                  mc.field_1705.method_1743().method_1812((class_2561)class_2561.method_43470(str)); 
              } 
            } 
          } 
        } 
      } 
    } 
    this.e.retainAll(new HashSet(arrayList));
    this.d.clear();
    this.d.addAll(arrayList);
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null || this.d.isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    null = ShaderUtil.getCameraPos(class_4184);
    ArrayList<class_2338> arrayList = new ArrayList<>(this.d);
    paramclass_4587.method_22903();
    GL11.glDisable(2929);
    try {
      Iterator<class_2338> iterator = arrayList.iterator();
      while (iterator.hasNext()) {
        class_2338 class_2338;
        double d1 = (class_2338 = iterator.next()).method_10263() + 0.5D - null.field_1352;
        double d2 = class_2338.method_10264() + 0.5D - null.field_1351;
        double d3 = class_2338.method_10260() + 0.5D - null.field_1350;
        class_4587 class_45871 = paramclass_4587;
        Color color = (Color)this.a.getValue();
        class_243 class_2431 = new class_243(d1, d2, d3);
        class_243 class_2432 = new class_243(d1, d2 + 500.0D, d3);
        ShaderUtil.renderLine(class_45871, color, class_2431, class_2432, 8.0F);
      } 
      return;
    } finally {
      GL11.glEnable(2929);
      paramclass_4587.method_22909();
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\AutoTotem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */