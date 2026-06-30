package water.client.gui;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.lwjgl.opengl.GL11;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class HudEditorRenderer extends Module {
  private final Setting<Integer> a = new Setting("Scan Radius", Integer.valueOf(1), Integer.valueOf(1), Integer.valueOf(5));
  
  private final Setting<Integer> d = new Setting("Amethyst Blocks", Integer.valueOf(30), Integer.valueOf(1), Integer.valueOf(200));
  
  private final Setting<Color> e = new Setting("Fill color", new Color(255, 30, 30, 80));
  
  private final Set<class_1923> f = ConcurrentHashMap.newKeySet();
  
  private final Set<class_1923> g = ConcurrentHashMap.newKeySet();
  
  private ExecutorService h;
  
  private final AtomicBoolean i = new AtomicBoolean(false);
  
  private int j = 0;
  
  public HudEditorRenderer() {
    super("FutureDebug", Category.RENDER);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
  }
  
  public final void onEnable() {
    this.f.clear();
    this.g.clear();
    this.j = 0;
    this.i.set(false);
  }
  
  public final void onDisable() {
    this.f.clear();
    this.g.clear();
    if (this.h != null)
      this.h.shutdownNow(); 
  }
  
  public final void onTick() {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    class_1923 class_1923 = mc.field_1724.method_31476();
    int i = ((Integer)this.a.getValue()).intValue() * 5;
    this.f.removeIf(paramclass_19232 -> (Math.abs(paramclass_19232.field_9181 - paramclass_19231.field_9181) > paramInt + 2 || Math.abs(paramclass_19232.field_9180 - paramclass_19231.field_9180) > paramInt + 2));
    this.g.removeIf(paramclass_19232 -> (Math.abs(paramclass_19232.field_9181 - paramclass_19231.field_9181) > paramInt + 2 || Math.abs(paramclass_19232.field_9180 - paramclass_19231.field_9180) > paramInt + 2));
    if (++this.j % 5 != 0)
      return; 
    if (!this.i.compareAndSet(false, true))
      return; 
    if (this.h == null || this.h.isShutdown())
      this.h = Executors.newSingleThreadExecutor(paramRunnable -> {
            (paramRunnable = new Thread(paramRunnable, "futuredebug-scan")).setDaemon(true);
            return (Thread)paramRunnable;
          }); 
    ArrayList<class_1923> arrayList = new ArrayList();
    ArrayList<class_2818> arrayList1 = new ArrayList();
    int j = ((Integer)this.d.getValue()).intValue();
    for (int k = -i; k <= i; k++) {
      for (int m = -i; m <= i; m++) {
        class_1923 class_19231 = new class_1923(class_1923.field_9181 + k, class_1923.field_9180 + m);
        class_2818 class_2818;
        if ((class_2818 = mc.field_1687.method_2935().method_12126(class_19231.field_9181, class_19231.field_9180, false)) != null && !class_2818.method_12223()) {
          arrayList.add(class_19231);
          arrayList1.add(class_2818);
        } 
      } 
    } 
    this.h.submit(() -> {
          try {
            HashSet<class_1923> hashSet1 = new HashSet();
            HashSet<class_1923> hashSet2 = new HashSet();
            byte b = 0;
            while (b < paramList1.size()) {
              class_1923 class_1923 = paramList1.get(b);
              class_2818 class_28181 = paramList2.get(b);
              class_2818 class_28183 = class_28181;
              HudEditorRenderer hudEditorRenderer = this;
              byte b1 = 0;
              class_2826[] arrayOfClass_2826 = class_28183.method_12006();
              int i = class_28183.method_31607();
              byte b2;
              for (b2 = 0; b2 < arrayOfClass_2826.length && i + b2 * 16 <= 32; b2++) {
                class_2826 class_2826;
                if ((class_2826 = arrayOfClass_2826[b2]) != null && !class_2826.method_38292() && class_2826.method_19523(hudEditorRenderer::a))
                  for (byte b3 = 0; b3 < 16; b3++) {
                    for (byte b4 = 0; b4 < 16; b4++) {
                      for (byte b5 = 0; b5 < 16; b5++) {
                        if (hudEditorRenderer.a(class_2826.method_12254(b3, b4, b5)))
                          b1++; 
                      } 
                    } 
                  }  
              } 
              if (b1 >= paramInt)
                hashSet1.add(class_1923); 
              class_2818 class_28182 = class_28181;
              b1 = 0;
              arrayOfClass_2826 = class_28182.method_12006();
              i = class_28182.method_31607();
              int j;
              for (b2 = 0; b2 < arrayOfClass_2826.length && (j = i + b2 * 16) < 0; b2++) {
                class_2826 class_2826;
                if ((class_2826 = arrayOfClass_2826[b2]) != null && !class_2826.method_38292() && class_2826.method_19523(paramclass_2680 -> (paramclass_2680.method_27852(class_2246.field_10034) || paramclass_2680.method_27852(class_2246.field_10380)))) {
                  j = Math.min(15, -j - 1);
                  byte b3;
                  label85: for (b3 = 0; b3 < 16; b3++) {
                    for (byte b4 = 0; b4 < 16; b4++) {
                      byte b5 = 0;
                      while (b5 <= j) {
                        class_2680 class_2680;
                        if (((class_2680 = class_2826.method_12254(b3, b5, b4)).method_27852(class_2246.field_10034) || class_2680.method_27852(class_2246.field_10380)) && ++b1 >= 10) {
                          if (true) {
                            hashSet2.add(class_1923);
                            break label85;
                          } 
                        } else {
                          b5++;
                          continue;
                        } 
                        b++;
                      } 
                    } 
                  } 
                } 
              } 
              continue;
            } 
            for (class_1923 class_1923 : hashSet2) {
              if (hashSet1.isEmpty()) {
                hashSet1.add(class_1923);
                continue;
              } 
              Iterator<class_1923> iterator = hashSet1.iterator();
              while (iterator.hasNext()) {
                class_1923 class_19231;
                Math.abs((class_19231 = iterator.next()).field_9181 - class_1923.field_9181);
                Math.abs(class_19231.field_9180 - class_1923.field_9180);
              } 
            } 
            this.f.clear();
            this.f.addAll(hashSet1);
            this.g.clear();
            return;
          } catch (Exception exception) {
            return;
          } finally {
            this.i.set(false);
          } 
        });
  }
  
  private boolean a(class_2680 paramclass_2680) {
    return (paramclass_2680.method_27852(class_2246.field_27161) || paramclass_2680.method_27852(class_2246.field_27162) || paramclass_2680.method_27852(class_2246.field_27163) || paramclass_2680.method_27852(class_2246.field_27164) || paramclass_2680.method_27852(class_2246.field_27160) || paramclass_2680.method_27852(class_2246.field_27159));
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    if (this.f.isEmpty() && this.g.isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_243 = ShaderUtil.getCameraPos(class_4184);
    double d1;
    double d2 = (d1 = 47.0D - class_243.field_1351) + 0.1D;
    paramclass_4587.method_22903();
    GL11.glDisable(2929);
    ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
    Color color = (Color)this.e.getValue();
    HashSet<class_1923> hashSet = new HashSet();
    Iterator<class_1923> iterator = this.f.iterator();
    while (iterator.hasNext()) {
      class_1923 class_1923;
      int i = Math.abs((class_1923 = iterator.next()).hashCode());
      Random random = new Random(i);
      double d3 = 1.2D + random.nextDouble() * 1.8D;
      double d4 = 1.2D + random.nextDouble() * 1.8D;
      int j;
      for (int k = -(j = (int)Math.ceil(Math.max(d3, d4))); k <= j; k++) {
        for (int m = -j; m <= j; m++) {
          if ((k * k) / d3 * d3 + (m * m) / d4 * d4 <= 1.0D) {
            double d5;
            double d6 = ((d5 = Math.sqrt((k * k) / d3 * d3 + (m * m) / d4 * d4)) > 0.65D) ? ((1.0D - d5) * 3.0D) : 1.0D;
            if ((new Random((class_1923.field_9181 * 31 + k) * 1000L + (class_1923.field_9180 * 17 + m))).nextDouble() < d6)
              hashSet.add(new class_1923(class_1923.field_9181 + k, class_1923.field_9180 + m)); 
          } 
        } 
      } 
    } 
    iterator = hashSet.iterator();
    while (iterator.hasNext()) {
      class_1923 class_1923;
      double d3 = ((class_1923 = iterator.next()).field_9181 << 4) - class_243.field_1352;
      double d4 = (class_1923.field_9180 << 4) - class_243.field_1350;
      double d5 = d3 + 16.0D;
      double d6 = d4 + 16.0D;
      b.renderFilledBox(d3, d1, d4, d5, d2, d6, color);
    } 
    b.flush();
    GL11.glEnable(2929);
    paramclass_4587.method_22909();
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\HudEditorRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */