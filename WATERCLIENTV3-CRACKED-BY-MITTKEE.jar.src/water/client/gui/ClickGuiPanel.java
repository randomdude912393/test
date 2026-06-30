package water.client.gui;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_12249;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_638;
import net.minecraft.class_9799;
import org.lwjgl.opengl.GL11;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class ClickGuiPanel extends Module {
  private final Setting<Double> a = new Setting("Fill Alpha", Double.valueOf(60.0D), Double.valueOf(0.0D), Double.valueOf(255.0D));
  
  private final Setting<Color> d = new Setting("Color", new Color(255, 100, 0));
  
  private final Setting<Double> e = new Setting("Range", Double.valueOf(64.0D), Double.valueOf(16.0D), Double.valueOf(128.0D));
  
  private final Setting<Boolean> f = new Setting("Gradient Fill", Boolean.TRUE);
  
  private final Map<Long, b> g = new ConcurrentHashMap<>();
  
  private final Queue<Long> h = new ArrayDeque<>();
  
  private final Set<Long> i = ConcurrentHashMap.newKeySet();
  
  private final Set<a> j = ConcurrentHashMap.newKeySet();
  
  private ExecutorService k;
  
  private class_638 l;
  
  public ClickGuiPanel() {
    super("Hole ESP", Category.RENDER);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public final void onEnable() {
    this.l = mc.field_1687;
    c();
    a();
  }
  
  public final void onDisable() {
    ClickGuiPanel clickGuiPanel;
    ExecutorService executorService = (clickGuiPanel = this).k;
    clickGuiPanel.k = null;
    if (executorService != null) {
      executorService.shutdown();
      try {
        if (!executorService.awaitTermination(500L, TimeUnit.MILLISECONDS))
          executorService.shutdownNow(); 
      } catch (InterruptedException interruptedException) {
        executorService.shutdownNow();
        Thread.currentThread().interrupt();
      } 
    } 
    a();
    this.l = null;
  }
  
  public final void onTick() {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    if (mc.field_1687 != this.l) {
      this.l = mc.field_1687;
      a();
    } 
    c();
    ClickGuiPanel clickGuiPanel1 = this;
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    Iterator iterator = clickGuiPanel1.g.values().iterator();
    while (iterator.hasNext())
      ((b)iterator.next()).a = false; 
    int i = Math.max(1, class_3532.method_15340((int)Math.round(((Double)clickGuiPanel1.e.getValue()).doubleValue()), 16, 128) / 16);
    int j = (mc.field_1724.method_31476()).field_9181;
    int k = (mc.field_1724.method_31476()).field_9180;
    int m;
    for (m = j - i; m <= j + i; m++) {
      for (int n = k - i; n <= k + i; n++) {
        if (mc.field_1687.method_2935().method_12126(m, n, false) != null) {
          long l = class_1923.method_8331(m, n);
          b b;
          if ((b = clickGuiPanel1.g.get(Long.valueOf(l))) != null) {
            b.a = true;
          } else if (clickGuiPanel1.i.add(Long.valueOf(l))) {
            clickGuiPanel1.h.add(Long.valueOf(l));
          } 
        } 
      } 
    } 
    ClickGuiPanel clickGuiPanel2;
    if ((clickGuiPanel2 = clickGuiPanel1).k != null && mc.field_1687 != null) {
      j = 0;
      while (!clickGuiPanel2.h.isEmpty() && j < 200) {
        clickGuiPanel2.i.remove(long_);
        m = class_1923.method_8325(long_.longValue());
        int n = class_1923.method_8332(long_.longValue());
        Long long_;
        class_2818 class_2818;
        if ((long_ = clickGuiPanel2.h.poll()) != null && (class_2818 = mc.field_1687.method_2935().method_12126(m, n, false)) != null) {
          clickGuiPanel2.g.put(long_, new b(m, n));
          clickGuiPanel2.k.execute(() -> {
                class_2818 class_28181 = paramclass_2818;
                ClickGuiPanel clickGuiPanel = this;
                class_638 class_6381;
                if ((class_6381 = mc.field_1687) == null || class_6381 != clickGuiPanel.l || !clickGuiPanel.isEnabled())
                  return; 
                class_2826[] arrayOfClass_2826 = class_28181.method_12006();
                int j = class_6381.method_31607();
                int i = class_6381.method_31607() + class_6381.method_31605();
                int k = j;
                int m = arrayOfClass_2826.length;
                for (byte b = 0; b < m; b++) {
                  class_2826 class_2826;
                  if ((class_2826 = arrayOfClass_2826[b]) != null && !class_2826.method_38292())
                    for (byte b1 = 0; b1 < 16; b1++) {
                      for (byte b2 = 0; b2 < 16; b2++) {
                        for (byte b3 = 0; b3 < 16; b3++) {
                          int n;
                          if ((n = k + b3) > j && n < i) {
                            class_2338 class_2338 = new class_2338(class_28181.method_12004().method_8326() + b2, n, class_28181.method_12004().method_8328() + b1);
                            clickGuiPanel.a(class_2338);
                            clickGuiPanel.b(class_2338);
                          } 
                        } 
                      } 
                    }  
                  k += 16;
                } 
              });
          j++;
        } 
      } 
    } 
    clickGuiPanel1.g.entrySet().removeIf(paramEntry -> !((b)paramEntry.getValue()).a);
    Set<Long> set = clickGuiPanel1.g.keySet();
    clickGuiPanel1.j.removeIf(parama -> {
          Set set = paramSet;
          class_238 class_238;
          int j = (int)Math.floor(((class_238 = parama.a).method_1005()).field_1352) >> 4;
          int i = (int)Math.floor((class_238.method_1005()).field_1350) >> 4;
          return !set.contains(Long.valueOf(class_1923.method_8331(j, i)));
        });
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null || this.j.isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_243 = ShaderUtil.getCameraPos(class_4184);
    int i = class_3532.method_15340((int)Math.round(((Double)this.a.getValue()).doubleValue()), 0, 255);
    boolean bool1 = ((Boolean)this.f.getValue()).booleanValue();
    class_9799 class_9799;
    class_4597.class_4598 class_4598;
    class_4588 class_4588 = (class_4598 = class_4597.method_22991(class_9799 = new class_9799(2097152))).method_73477(class_12249.method_76019());
    class_4587.class_4665 class_4665 = paramclass_4587.method_23760();
    boolean bool = false;
    Iterator<a> iterator = this.j.iterator();
    while (iterator.hasNext()) {
      class_238 class_238;
      if (ShaderUtil.isWorldBoxVisible((class_238 = ((a)iterator.next()).a).field_1323, class_238.field_1322, class_238.field_1321, class_238.field_1320, class_238.field_1325, class_238.field_1324)) {
        Color color1;
        Color color2 = a(color1 = (Color)this.d.getValue(), i);
        class_238 = new class_238(class_238.field_1323 - class_243.field_1352, class_238.field_1322 - class_243.field_1351, class_238.field_1321 - class_243.field_1350, class_238.field_1320 - class_243.field_1352, class_238.field_1325 - class_243.field_1351, class_238.field_1324 - class_243.field_1350);
        if (bool1) {
          a(class_4588, class_4665, class_238, color1, i);
        } else {
          int j = a(color2);
          class_238 = class_238;
          class_4587.class_4665 class_46651 = class_4665;
          class_4588 class_45881 = class_4588;
          float f2 = (float)class_238.field_1323;
          float f3 = (float)class_238.field_1322;
          float f4 = (float)class_238.field_1321;
          float f5 = (float)class_238.field_1320;
          float f6 = (float)class_238.field_1325;
          float f1 = (float)class_238.field_1324;
          a(class_45881, class_46651, f2, f3, f4, f5, f3, f4, f5, f3, f1, f2, f3, f1, j);
          a(class_45881, class_46651, f2, f6, f4, f2, f6, f1, f5, f6, f1, f5, f6, f4, j);
          a(class_45881, class_46651, f2, f3, f4, f2, f6, f4, f5, f6, f4, f5, f3, f4, j);
          a(class_45881, class_46651, f2, f3, f1, f5, f3, f1, f5, f6, f1, f2, f6, f1, j);
          a(class_45881, class_46651, f2, f3, f4, f2, f3, f1, f2, f6, f1, f2, f6, f4, j);
          a(class_45881, class_46651, f5, f3, f4, f5, f6, f4, f5, f6, f1, f5, f3, f1, j);
        } 
        bool = true;
      } 
    } 
    if (!bool) {
      class_9799.close();
      return;
    } 
    boolean bool2 = GL11.glIsEnabled(2929);
    GL11.glDisable(2929);
    GL11.glDepthMask(false);
    class_4598.method_22993();
    GL11.glDepthMask(true);
    if (bool2)
      GL11.glEnable(2929); 
    class_9799.close();
  }
  
  private static void a(class_4588 paramclass_4588, class_4587.class_4665 paramclass_4665, class_238 paramclass_238, Color paramColor, int paramInt) {
    double d = Math.max(0.001D, paramclass_238.field_1325 - paramclass_238.field_1322);
    int i = Math.max(1, class_3532.method_15384(d));
    int j = Math.max(6, Math.round(paramInt * 0.18F));
    float f1 = (float)paramclass_238.field_1323;
    float f2 = (float)paramclass_238.field_1321;
    float f3 = (float)paramclass_238.field_1320;
    float f4 = (float)paramclass_238.field_1324;
    int k = 0;
    int m = 0;
    for (byte b = 0; b < i; b++) {
      double d1 = b / i;
      double d2 = (b + 1) / i;
      float f5 = (float)class_3532.method_16436(d1, paramclass_238.field_1322, paramclass_238.field_1325);
      float f6 = (float)class_3532.method_16436(d2, paramclass_238.field_1322, paramclass_238.field_1325);
      float f7 = 1.0F - b / Math.max(1, i - 1);
      float f8 = 1.0F - (b + 1) / Math.max(1, i);
      int n = a(a(paramColor, Math.max(j, Math.round(paramInt * f7))));
      int i1 = a(a(paramColor, Math.max(j, Math.round(paramInt * f8))));
      if (b == 0)
        m = n; 
      if (b == i - 1)
        k = i1; 
      a(paramclass_4588, paramclass_4665, f1, f5, f2, f1, f6, f2, f3, f6, f2, f3, f5, f2, n, i1);
      a(paramclass_4588, paramclass_4665, f1, f5, f4, f3, f5, f4, f3, f6, f4, f1, f6, f4, n, i1);
      a(paramclass_4588, paramclass_4665, f1, f5, f2, f1, f5, f4, f1, f6, f4, f1, f6, f2, n, i1);
      a(paramclass_4588, paramclass_4665, f3, f5, f2, f3, f6, f2, f3, f6, f4, f3, f5, f4, n, i1);
    } 
    a(paramclass_4588, paramclass_4665, f1, (float)paramclass_238.field_1325, f2, f1, (float)paramclass_238.field_1325, f4, f3, (float)paramclass_238.field_1325, f4, f3, (float)paramclass_238.field_1325, f2, k);
    a(paramclass_4588, paramclass_4665, f1, (float)paramclass_238.field_1322, f2, f3, (float)paramclass_238.field_1322, f2, f3, (float)paramclass_238.field_1322, f4, f1, (float)paramclass_238.field_1322, f4, m);
  }
  
  private static void a(class_4588 paramclass_4588, class_4587.class_4665 paramclass_4665, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, int paramInt1, int paramInt2) {
    paramclass_4588.method_56824(paramclass_4665, paramFloat1, paramFloat2, paramFloat3).method_39415(paramInt1);
    paramclass_4588.method_56824(paramclass_4665, paramFloat4, paramFloat5, paramFloat6).method_39415(paramInt2);
    paramclass_4588.method_56824(paramclass_4665, paramFloat7, paramFloat8, paramFloat9).method_39415(paramInt2);
    paramclass_4588.method_56824(paramclass_4665, paramFloat10, paramFloat11, paramFloat12).method_39415(paramInt1);
  }
  
  private static void a(class_4588 paramclass_4588, class_4587.class_4665 paramclass_4665, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, int paramInt) {
    paramclass_4588.method_56824(paramclass_4665, paramFloat1, paramFloat2, paramFloat3).method_39415(paramInt);
    paramclass_4588.method_56824(paramclass_4665, paramFloat4, paramFloat5, paramFloat6).method_39415(paramInt);
    paramclass_4588.method_56824(paramclass_4665, paramFloat7, paramFloat8, paramFloat9).method_39415(paramInt);
    paramclass_4588.method_56824(paramclass_4665, paramFloat10, paramFloat11, paramFloat12).method_39415(paramInt);
  }
  
  private void a(class_2338 paramclass_2338) {
    if (!d(paramclass_2338) || d(paramclass_2338.method_10084()))
      return; 
    class_2338.class_2339 class_2339 = paramclass_2338.method_25503();
    while (d((class_2338)class_2339))
      class_2339.method_10098(class_2350.field_11033); 
    int i;
    if ((i = paramclass_2338.method_10264() - class_2339.method_10264()) < 7)
      return; 
    class_238 class_238 = new class_238(paramclass_2338.method_10263(), (class_2339.method_10264() + 1), paramclass_2338.method_10260(), (paramclass_2338.method_10263() + 1), (paramclass_2338.method_10264() + 1), (paramclass_2338.method_10260() + 1));
    if (!a(class_238))
      this.j.add(new a(class_238, i, true)); 
  }
  
  private void b(class_2338 paramclass_2338) {
    if (e(paramclass_2338) && !e(paramclass_2338.method_10084())) {
      class_2338.class_2339 class_2339 = paramclass_2338.method_25503();
      while (e((class_2338)class_2339))
        class_2339.method_10098(class_2350.field_11033); 
      int i;
      if ((i = paramclass_2338.method_10264() - class_2339.method_10264()) >= 7) {
        class_238 class_238 = new class_238(paramclass_2338.method_10263(), (class_2339.method_10264() + 1), paramclass_2338.method_10260(), (paramclass_2338.method_10263() + 3), (paramclass_2338.method_10264() + 1), (paramclass_2338.method_10260() + 1));
        if (!a(class_238))
          this.j.add(new a(class_238, i, false)); 
      } 
    } 
    if (f(paramclass_2338) && !f(paramclass_2338.method_10084())) {
      class_2338.class_2339 class_2339 = paramclass_2338.method_25503();
      while (f((class_2338)class_2339))
        class_2339.method_10098(class_2350.field_11033); 
      int i;
      if ((i = paramclass_2338.method_10264() - class_2339.method_10264()) >= 7) {
        class_238 class_238 = new class_238(paramclass_2338.method_10263(), (class_2339.method_10264() + 1), paramclass_2338.method_10260(), (paramclass_2338.method_10263() + 1), (paramclass_2338.method_10264() + 1), (paramclass_2338.method_10260() + 3));
        if (!a(class_238))
          this.j.add(new a(class_238, i, false)); 
      } 
    } 
  }
  
  private boolean a(class_238 paramclass_238) {
    Iterator<a> iterator = this.j.iterator();
    while (iterator.hasNext()) {
      a a;
      if ((a = iterator.next()).a.equals(paramclass_238) || a.a.method_994(paramclass_238))
        return true; 
    } 
    return false;
  }
  
  private static boolean c(class_2338 paramclass_2338) {
    class_2680 class_2680;
    return (mc.field_1687 == null) ? false : ((!(class_2680 = mc.field_1687.method_8320(paramclass_2338)).method_26215() && !((class_2680.method_26204() == class_2246.field_10503 || class_2680.method_26204() == class_2246.field_9988 || class_2680.method_26204() == class_2246.field_10539 || class_2680.method_26204() == class_2246.field_10335 || class_2680.method_26204() == class_2246.field_10098 || class_2680.method_26204() == class_2246.field_10035 || class_2680.method_26204() == class_2246.field_42731 || class_2680.method_26204() == class_2246.field_37551 || class_2680.method_26204() == class_2246.field_28673 || class_2680.method_26204() == class_2246.field_28674 || class_2680.method_26204() == class_2246.field_10033 || class_2680.method_26204() == class_2246.field_10285 || class_2680.method_26204() == class_2246.field_10597 || class_2680.method_26204() == class_2246.field_28675 || class_2680.method_26204() == class_2246.field_28676 || class_2680.method_26204() == class_2246.field_22123 || class_2680.method_26204() == class_2246.field_22124 || class_2680.method_26204() == class_2246.field_23078 || class_2680.method_26204() == class_2246.field_23079 || class_2680.method_26204() == class_2246.field_28411 || class_2680.method_26204() == class_2246.field_28686 || class_2680.method_26204() == class_2246.field_28677 || class_2680.method_26204() == class_2246.field_10211 || class_2680.method_26204() == class_2246.field_10108 || class_2680.method_26204() == class_2246.field_9993 || class_2680.method_26204() == class_2246.field_10463 || class_2680.method_26204() == class_2246.field_10376 || class_2680.method_26204() == class_2246.field_10238 || class_2680.method_26204() == class_2246.field_10479 || class_2680.method_26204() == class_2246.field_10214 || class_2680.method_26204() == class_2246.field_10112 || class_2680.method_26204() == class_2246.field_10313 || class_2680.method_26204() == class_2246.field_10424 || class_2680.method_26204() == class_2246.field_10428 || class_2680.method_26204() == class_2246.field_16999) ? 1 : 0)));
  }
  
  private static boolean d(class_2338 paramclass_2338) {
    return (g(paramclass_2338) && c(paramclass_2338.method_10095()) && c(paramclass_2338.method_10072()) && c(paramclass_2338.method_10078()) && c(paramclass_2338.method_10067()));
  }
  
  private static boolean e(class_2338 paramclass_2338) {
    return (g(paramclass_2338) && g(paramclass_2338.method_10078()) && g(paramclass_2338.method_10089(2)) && c(paramclass_2338.method_10095()) && c(paramclass_2338.method_10072()) && c(paramclass_2338.method_10067()) && c(paramclass_2338.method_10089(3)));
  }
  
  private static boolean f(class_2338 paramclass_2338) {
    return (g(paramclass_2338) && g(paramclass_2338.method_10072()) && g(paramclass_2338.method_10077(2)) && c(paramclass_2338.method_10078()) && c(paramclass_2338.method_10067()) && c(paramclass_2338.method_10095()) && c(paramclass_2338.method_10077(3)));
  }
  
  private static boolean g(class_2338 paramclass_2338) {
    if (mc.field_1687 == null)
      return false; 
    if (!mc.field_1687.method_8320(paramclass_2338).method_26215())
      return false; 
    class_2680 class_26802 = mc.field_1687.method_8320(paramclass_2338.method_10074());
    class_2680 class_26801 = mc.field_1687.method_8320(paramclass_2338.method_10084());
    return (!a(class_26802) && !a(class_26801) && !b(class_26802) && !b(class_26801));
  }
  
  private static boolean a(class_2680 paramclass_2680) {
    return (paramclass_2680.method_26204() == class_2246.field_9993 || paramclass_2680.method_26204() == class_2246.field_10463 || paramclass_2680.method_26204() == class_2246.field_10376 || paramclass_2680.method_26204() == class_2246.field_10238 || paramclass_2680.method_26204() == class_2246.field_10597 || paramclass_2680.method_26204() == class_2246.field_28675 || paramclass_2680.method_26204() == class_2246.field_28676 || paramclass_2680.method_26204() == class_2246.field_22123 || paramclass_2680.method_26204() == class_2246.field_22124 || paramclass_2680.method_26204() == class_2246.field_23078 || paramclass_2680.method_26204() == class_2246.field_23079 || paramclass_2680.method_26204() == class_2246.field_28411 || paramclass_2680.method_26204() == class_2246.field_28686 || paramclass_2680.method_26204() == class_2246.field_28677);
  }
  
  private static boolean b(class_2680 paramclass_2680) {
    return (paramclass_2680.method_26204() == class_2246.field_10167 || paramclass_2680.method_26204() == class_2246.field_10425 || paramclass_2680.method_26204() == class_2246.field_10025 || paramclass_2680.method_26204() == class_2246.field_10546 || paramclass_2680.method_26204() == class_2246.field_10620 || paramclass_2680.method_26204() == class_2246.field_10132 || paramclass_2680.method_26204() == class_2246.field_10020 || paramclass_2680.method_26204() == class_2246.field_10343);
  }
  
  private void a() {
    this.g.clear();
    this.h.clear();
    this.i.clear();
    this.j.clear();
  }
  
  private void c() {
    if (this.k != null && !this.k.isShutdown())
      return; 
    this.k = Executors.newFixedThreadPool(2, paramRunnable -> {
          (paramRunnable = new Thread(paramRunnable, "water-hole-esp")).setDaemon(true);
          return (Thread)paramRunnable;
        });
  }
  
  private static Color a(Color paramColor, int paramInt) {
    return new Color(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), class_3532.method_15340(paramInt, 0, 255));
  }
  
  private static int a(Color paramColor) {
    return paramColor.getAlpha() << 24 | paramColor.getRed() << 16 | paramColor.getGreen() << 8 | paramColor.getBlue();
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
  
  private static final class a {
    final class_238 a;
    
    private final int b;
    
    private final boolean c;
    
    private final long d;
    
    a(class_238 param1class_238, int param1Int, boolean param1Boolean) {
      this.a = param1class_238;
      this.b = param1Int;
      this.c = param1Boolean;
      this.d = System.currentTimeMillis();
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (param1Object instanceof a) {
        param1Object = param1Object;
      } else {
        return false;
      } 
      return Objects.equals(this.a, ((a)param1Object).a);
    }
    
    public final int hashCode() {
      return Objects.hash(new Object[] { this.a });
    }
  }
  
  private static final class b {
    private final int b;
    
    private final int c;
    
    boolean a;
    
    b(int param1Int1, int param1Int2) {
      this.b = param1Int1;
      this.c = param1Int2;
      this.a = true;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\ClickGuiPanel.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */