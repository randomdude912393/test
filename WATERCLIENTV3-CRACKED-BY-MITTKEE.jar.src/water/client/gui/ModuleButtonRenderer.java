package water.client.gui;

import com.water.module.Category;
import java.awt.Color;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.lwjgl.opengl.GL11;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class ModuleButtonRenderer extends Module {
  private final Setting<Float> a = new Setting("Sim Distance", Float.valueOf(7.0F), Float.valueOf(1.0F), Float.valueOf(32.0F));
  
  private final Setting<Float> d = new Setting("Min Cluster Size", Float.valueOf(14.0F), Float.valueOf(1.0F), Float.valueOf(20.0F));
  
  private final Setting<Boolean> e = new Setting("Chunk Mark", Boolean.TRUE);
  
  private final Setting<Color> f = new Setting("Chunk Color", new Color(180, 100, 255));
  
  private static ModuleButtonRenderer g;
  
  private final Map<class_1923, Set<class_2338>> h = new ConcurrentHashMap<>();
  
  private final Set<class_1923> i = ConcurrentHashMap.newKeySet();
  
  private int j = 0;
  
  public ModuleButtonRenderer() {
    super("Amethyst ESP", Category.RENDER);
    g = this;
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public static ModuleButtonRenderer instance() {
    return g;
  }
  
  public final void onEnable() {
    this.h.clear();
    this.i.clear();
    ModuleButtonRenderer moduleButtonRenderer = this;
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    class_1923 class_1923 = mc.field_1724.method_31476();
    int i;
    for (int j = -(i = ((Float)moduleButtonRenderer.a.getValue()).intValue()); j <= i; j++) {
      for (int k = -i; k <= i; k++) {
        class_2818 class_2818;
        if ((class_2818 = mc.field_1687.method_2935().method_12126(class_1923.field_9181 + j, class_1923.field_9180 + k, false)) != null)
          moduleButtonRenderer.a(class_2818); 
      } 
    } 
  }
  
  public final void onDisable() {
    this.h.clear();
    this.i.clear();
  }
  
  private void a(class_2818 paramclass_2818) {
    if (mc.field_1687 == null)
      return; 
    class_1923 class_1923 = paramclass_2818.method_12004();
    HashSet<class_2338> hashSet = new HashSet();
    int i = class_1923.field_9181 << 4;
    int j = class_1923.field_9180 << 4;
    for (byte b = -64; b <= 70; b++) {
      for (byte b1 = 0; b1 < 16; b1++) {
        for (byte b2 = 0; b2 < 16; b2++) {
          class_2338 class_2338 = new class_2338(i + b1, b, j + b2);
          if (b <= 50 && mc.field_1687.method_8314(class_1944.field_9282, class_2338) == 5 && a(class_2338))
            hashSet.add(class_2338.method_10062()); 
        } 
      } 
    } 
    if (hashSet.size() >= ((Float)this.d.getValue()).intValue()) {
      this.h.put(class_1923, hashSet);
      this.i.add(class_1923);
      return;
    } 
    this.h.remove(class_1923);
    this.i.remove(class_1923);
  }
  
  private static boolean a(class_2338 paramclass_2338) {
    for (byte b = -1; b <= 1; b++) {
      for (byte b1 = -1; b1 <= 1; b1++) {
        for (byte b2 = -1; b2 <= 1; b2++) {
          class_2680 class_2680;
          if ((class_2680 = mc.field_1687.method_8320(paramclass_2338.method_10069(b, b1, b2))).method_27852(class_2246.field_27161) || class_2680.method_27852(class_2246.field_27162) || class_2680.method_27852(class_2246.field_27163) || class_2680.method_27852(class_2246.field_27164) || class_2680.method_27852(class_2246.field_27160) || class_2680.method_27852(class_2246.field_27159))
            return true; 
        } 
      } 
    } 
    return false;
  }
  
  public final void onTick() {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    if (++this.j % 40 == 0) {
      class_1923 class_1923 = mc.field_1724.method_31476();
      int i;
      for (int j = -(i = ((Float)this.a.getValue()).intValue()); j <= i; j++) {
        for (int k = -i; k <= i; k++) {
          class_2818 class_2818;
          if ((class_2818 = mc.field_1687.method_2935().method_12126(class_1923.field_9181 + j, class_1923.field_9180 + k, false)) != null)
            a(class_2818); 
        } 
      } 
    } 
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null || this.h.isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_243 = ShaderUtil.getCameraPos(class_4184);
    ShaderUtil.getCameraForward(class_4184);
    ShaderUtil.getCameraRight(class_4184);
    Color color = (Color)this.f.getValue();
    color = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.min(255, 200));
    paramclass_4587.method_22903();
    GL11.glDisable(2929);
    ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
    GL11.glDisable(2929);
    Iterator<Map.Entry> iterator = this.h.entrySet().iterator();
    while (iterator.hasNext()) {
      Map.Entry<class_1923, ?> entry;
      class_1923 class_1923 = (entry = iterator.next()).getKey();
      if (!((Set)entry.getValue()).isEmpty() && ((Boolean)this.e.getValue()).booleanValue()) {
        double d1 = class_1923.method_8326() - class_243.field_1352;
        double d2 = class_1923.method_8328() - class_243.field_1350;
        double d3 = class_1923.method_8327() - class_243.field_1352 + 1.0D;
        double d4 = class_1923.method_8329() - class_243.field_1350 + 1.0D;
        double d5;
        double d6 = (d5 = 47.0D - class_243.field_1351) + 0.05D;
        b.renderFilledBox(d1, d5, d2, d3, d6, d4, color);
      } 
    } 
    b.flush();
    GL11.glEnable(2929);
    paramclass_4587.method_22909();
  }
  
  public static void onChunkData(int paramInt1, int paramInt2) {
    if (g == null || !g.isEnabled())
      return; 
    class_2818 class_2818;
    if ((class_2818 = (class_310.method_1551()).field_1687.method_2935().method_12126(paramInt1, paramInt2, false)) != null)
      g.a(class_2818); 
  }
  
  public static void onBlockUpdate(class_2338 paramclass_2338, class_2680 paramclass_2680) {
    onChunkData(paramclass_2338.method_10263() >> 4, paramclass_2338.method_10260() >> 4);
  }
  
  public static void onParticle(String paramString, double paramDouble1, double paramDouble2, double paramDouble3) {}
  
  public static void renderHud(class_332 paramclass_332, float paramFloat) {
    if (g == null || !g.isEnabled())
      return; 
    paramclass_332.method_51433((class_310.method_1551()).field_1772, "§dAmethystESP: §f" + g.h.size() + " Geoden", 10, 10, -1, true);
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\ModuleButtonRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */