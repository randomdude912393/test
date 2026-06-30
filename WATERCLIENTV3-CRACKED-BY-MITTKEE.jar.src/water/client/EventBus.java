package water.client;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_7923;
import water.client.gui.ScrollManager;
import water.client.util.TimeUtil;

public final class EventBus extends class_437 {
  private final ScrollManager a;
  
  private final class_437 b;
  
  private final Set<class_2248> c = new LinkedHashSet<>();
  
  private final Map<class_2248, Color> d = new LinkedHashMap<>();
  
  private final List<class_2248> e = new ArrayList<>();
  
  private List<class_2248> f = new ArrayList<>();
  
  private String g = "";
  
  private boolean h = false;
  
  private int i = 0;
  
  private class_2248 j = null;
  
  private int k;
  
  private int l;
  
  private boolean m = false;
  
  private boolean n = false;
  
  private boolean o = false;
  
  private float p = 0.0F;
  
  private long q = 0L;
  
  private int r = -1;
  
  public EventBus(ScrollManager paramScrollManager, class_437 paramclass_437) {
    super((class_2561)class_2561.method_43470(""));
    this.a = paramScrollManager;
    this.b = paramclass_437;
    this.c.addAll(paramScrollManager.getSelectedBlocks());
    class_7923.field_41175.forEach(paramclass_2248 -> {
          if (paramclass_2248 != class_2246.field_10124 && !(new class_1799((class_1935)paramclass_2248)).method_7960())
            this.e.add(paramclass_2248); 
        });
    this.e.sort(Comparator.comparing(paramclass_2248 -> {
            try {
              return paramclass_2248.method_9518().getString();
            } catch (Exception exception) {
              return "";
            } 
          }));
    Map map = paramScrollManager.getBlockColors();
    for (class_2248 class_22481 : this.c)
      this.d.put(class_22481, (Color)map.getOrDefault(class_22481, h())); 
    a(false);
  }
  
  private void a(boolean paramBoolean) {
    List<? extends class_2248> list = this.h ? new ArrayList<>(this.c) : this.e;
    if (this.g.isBlank()) {
      this.f = new ArrayList<>(list);
    } else {
      String str = this.g.trim().toLowerCase();
      this.f = new ArrayList<>();
      for (class_2248 class_22481 : list) {
        try {
          if (class_22481.method_9518().getString().toLowerCase().contains(str))
            this.f.add(class_22481); 
        } catch (Exception exception) {}
      } 
    } 
    if (!paramBoolean) {
      this.i = 0;
      return;
    } 
    this.i = Math.max(0, Math.min(g(), this.i));
  }
  
  private int a() {
    return (this.field_22789 - 480) / 2;
  }
  
  private int b() {
    return (this.field_22790 - 360) / 2;
  }
  
  private int c() {
    return a() + 150 + 10;
  }
  
  private int d() {
    return b() + 36 + 24 + 22 + 8;
  }
  
  private static int e() {
    return (int)Math.floor(222.0D / 27.0D);
  }
  
  private int f() {
    return (int)Math.ceil(this.f.size() / 10.0D);
  }
  
  private int g() {
    return Math.max(0, f() - e());
  }
  
  private Color a(class_2248 paramclass_2248) {
    return this.d.computeIfAbsent(paramclass_2248, paramclass_2248 -> (Color)this.a.getBlockColors().getOrDefault(paramclass_2248, h()));
  }
  
  public final void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    if (this.q == 0L)
      this.q = System.nanoTime(); 
    paramFloat = (float)(System.nanoTime() - this.q) / 1.0E9F;
    this.p = Math.min(1.0F, paramFloat / 0.18F);
    float f = this.p;
    paramFloat = 1.0F - (float)Math.pow((1.0F - Math.min(1.0F, f)), 3.0D);
    int i = a();
    int j = b();
    TimeUtil.drawRoundedRect(paramclass_332, i, j, 480.0F, 360.0F, 12.0F, a(-267908078, paramFloat), false);
    TimeUtil.drawOutline(paramclass_332, i, j, 480.0F, 360.0F, 12.0F, 1.0F, a(872415231, paramFloat), false);
    TimeUtil.drawRoundedRect(paramclass_332, i, j, 150.0F, 360.0F, 12.0F, a(-871558889, paramFloat), false);
    TimeUtil.drawRoundedRect(paramclass_332, (i + 150 - 1), j, 1.0F, 360.0F, 0.0F, a(587202559, paramFloat), false);
    TimeUtil.drawRoundedRect(paramclass_332, i, j, 480.0F, 36.0F, 12.0F, 12.0F, 0.0F, 0.0F, false, new int[] { a(-301330922, paramFloat) });
    TimeUtil.drawRoundedRect(paramclass_332, i, j, 3.0F, 36.0F, 1.5F, a(-10754352, paramFloat), false);
    paramclass_332.method_51439(this.field_22793, (class_2561)class_2561.method_43470("BLOCK ESP"), i + 10 + 8, j + 10, a(-2235153, paramFloat), false);
    String str1 = "" + this.c.size() + " selected";
    paramclass_332.method_51433(this.field_22793, str1, i + 10 + 8, j + 22, a(-11905688, paramFloat), false);
    int i2 = j;
    int i1 = i;
    class_332 class_3322 = paramclass_332;
    EventBus eventBus2 = this;
    int i4 = i1 + 10;
    i2 = i2 + 36 + 12;
    class_3322.method_51439(eventBus2.field_22793, (class_2561)class_2561.method_43470("SETTINGS"), i4, i2, a(-10754352, paramFloat), false);
    i2 += 18;
    class_3322.method_25294(i4, i2, i1 + 150 - 10, i2 + 1, a(587202559, paramFloat));
    i2 += 8;
    eventBus2.a(class_3322, i4, i2, "Tracers", eventBus2.a.isTracersEnabled(), paramFloat);
    i2 += 26;
    eventBus2.a(class_3322, i4, i2, "Notify", eventBus2.a.isNotifyEnabled(), paramFloat);
    int k = i + 150;
    int m = j + 36;
    300 / 2;
    i2 = (i1 = k + 10) + 150 + 10;
    b(paramclass_332, i1, m + 4, "ALL BLOCKS", !this.h, paramFloat);
    b(paramclass_332, i2, m + 4, "SELECTED (" + this.c.size() + ")", this.h, paramFloat);
    m = j + 36 + 24;
    k += 10;
    TimeUtil.drawRoundedRect(paramclass_332, k, (m + 2), 310.0F, 18.0F, 6.0F, a(-15920096, paramFloat), false);
    TimeUtil.drawOutline(paramclass_332, k, (m + 2), 310.0F, 18.0F, 6.0F, 1.0F, a(872415231, paramFloat), false);
    String str2 = this.g.isEmpty() ? "⌕ Search blocks..." : ("⌕ " + this.g + "_");
    i2 = this.g.isEmpty() ? a(-11905688, paramFloat) : a(-2235153, paramFloat);
    paramclass_332.method_51433(this.field_22793, str2, k + 8, m + 9 - 3, i2, false);
    TimeUtil.drawRoundedRect(paramclass_332, (c() - 4), (d() - 4), 318.0F, 230.0F, 8.0F, a(-872019441, paramFloat), false);
    class_332 class_3321 = paramclass_332;
    EventBus eventBus1;
    int n = (eventBus1 = this).c();
    int i3 = eventBus1.d();
    i2 = Math.min((i4 = eventBus1.i) + e() + 1, eventBus1.f());
    eventBus1.r = -1;
    int i5;
    for (i5 = i4; i5 < i2; i5++) {
      int i8;
      for (byte b = 0; b < 10 && (i8 = i5 * 10 + b) < eventBus1.f.size(); b++) {
        class_2248 class_22481 = eventBus1.f.get(i8);
        int i9 = n + b * 27;
        int i10;
        if ((i10 = i3 + (i5 - i4) * 27) + 24 >= i3 && i10 <= i3 + 222) {
          boolean bool = eventBus1.c.contains(class_22481);
          int i11;
          if (i11 = (paramInt1 >= i9 && paramInt1 < i9 + 24 && paramInt2 >= i10 && paramInt2 < i10 + 24) ? 1 : 0)
            eventBus1.r = i8; 
          i8 = bool ? a(-15065040, paramFloat) : (i11 ? a(-15065040, paramFloat) : a(-15657440, paramFloat));
          TimeUtil.drawRoundedRect(class_3321, i9, i10, 24.0F, 24.0F, 5.0F, i8, false);
          if (bool) {
            Color color = eventBus1.a(class_22481);
            i11 = 0x32000000 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
            TimeUtil.drawRoundedRect(class_3321, i9, i10, 24.0F, 24.0F, 5.0F, i11, false);
            int i12 = 0xFF000000 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
            TimeUtil.drawOutline(class_3321, i9, i10, 24.0F, 24.0F, 5.0F, (class_22481 == eventBus1.j) ? 2.5F : 1.5F, i12, false);
          } else if (i11 != 0) {
            TimeUtil.drawOutline(class_3321, i9, i10, 24.0F, 24.0F, 5.0F, 1.0F, a(1728053247, paramFloat), false);
          } 
          class_1799 class_1799;
          if (!(class_1799 = new class_1799((class_1935)class_22481)).method_7960()) {
            8 / 2;
            class_3321.method_51448().pushMatrix();
            class_3321.method_51448().translate((i9 + 4), (i10 + 4));
            class_3321.method_51448().scale(1.0F, 1.0F);
            class_3321.method_51427(class_1799, 0, 0);
            class_3321.method_51448().popMatrix();
          } 
          if (bool) {
            Color color = eventBus1.a(class_22481);
            int i12 = 0xFF000000 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
            TimeUtil.drawRoundedRect(class_3321, (i9 + 24 - 8), (i10 + 24 - 8), 6.0F, 6.0F, 3.0F, -16777216, false);
            TimeUtil.drawRoundedRect(class_3321, (i9 + 24 - 7), (i10 + 24 - 7), 4.0F, 4.0F, 2.0F, i12, false);
          } 
        } 
      } 
    } 
    class_3321 = paramclass_332;
    if ((eventBus1 = this).f() > e()) {
      i2 = eventBus1.c() + 310 + 6;
      n = eventBus1.d();
      float f1 = Math.max(20.0F, 222.0F * e() / eventBus1.f());
      float f2 = n + (222.0F - f1) * eventBus1.i / Math.max(1, eventBus1.g());
      TimeUtil.drawRoundedRect(class_3321, i2, n, 3.0F, 222.0F, 1.5F, a(587202559, paramFloat), false);
      TimeUtil.drawRoundedRect(class_3321, i2, (int)f2, 3.0F, (int)f1, 1.5F, a(-10754352, paramFloat), false);
    } 
    i2 = j;
    n = i;
    class_3321 = paramclass_332;
    eventBus1 = this;
    i4 = i2 + 360 - 40;
    TimeUtil.drawRoundedRect(class_3321, n, i4, 480.0F, 40.0F, 0.0F, 0.0F, 12.0F, 12.0F, false, new int[] { a(-301330922, paramFloat) });
    class_3321.method_25294(n, i4, n + 480, i4 + 1, a(587202559, paramFloat));
    i2 = i4 + 7;
    i5 = n + 10;
    boolean bool1 = a(paramInt1, paramInt2, i5, i2, 90);
    TimeUtil.drawRoundedRect(class_3321, i5, i2, 90.0F, 26.0F, 5.0F, bool1 ? a(-2076576, paramFloat) : a(870338656, paramFloat), false);
    TimeUtil.drawOutline(class_3321, i5, i2, 90.0F, 26.0F, 5.0F, 1.0F, a(-2076576, paramFloat * 0.6F), false);
    eventBus1.a(class_3321, "CLEAR ALL", i5, i2, 90, a(-2235153, paramFloat));
    int i6 = n + 480 - 10 - 80 - 10 - 80;
    boolean bool2 = a(paramInt1, paramInt2, i6, i2, 80);
    TimeUtil.drawRoundedRect(class_3321, i6, i2, 80.0F, 26.0F, 5.0F, bool2 ? a(872415231, paramFloat) : a(301989887, paramFloat), false);
    TimeUtil.drawOutline(class_3321, i6, i2, 80.0F, 26.0F, 5.0F, 1.0F, a(872415231, paramFloat), false);
    eventBus1.a(class_3321, "CANCEL", i6, i2, 80, a(-2235153, paramFloat));
    int i7 = n + 480 - 10 - 80;
    boolean bool3 = a(paramInt1, paramInt2, i7, i2, 80);
    TimeUtil.drawRoundedRect(class_3321, i7, i2, 80.0F, 26.0F, 5.0F, bool3 ? a(-10754352, paramFloat) : a(872415231, paramFloat * 0.8F), false);
    TimeUtil.drawOutline(class_3321, i7, i2, 80.0F, 26.0F, 5.0F, 1.0F, a(-10754352, paramFloat * 0.8F), false);
    eventBus1.a(class_3321, "SAVE", i7, i2, 80, a(bool3 ? -16777216 : -10754352, paramFloat));
    if (this.j != null)
      a(paramclass_332, paramFloat); 
  }
  
  private void a(class_332 paramclass_332, int paramInt1, int paramInt2, String paramString, boolean paramBoolean, float paramFloat) {
    int i = paramInt1 + 130 - 22;
    int j = paramBoolean ? a(-10754352, paramFloat * 0.8F) : a(-14011323, paramFloat);
    int k = paramBoolean ? (i + 12) : (i + 2);
    TimeUtil.drawRoundedRect(paramclass_332, i, (paramInt2 + 2), 20.0F, 8.0F, 4.0F, j, false);
    TimeUtil.drawRoundedRect(paramclass_332, k, (paramInt2 + 3), 6.0F, 6.0F, 3.0F, paramBoolean ? a(-2235153, paramFloat) : a(-11905688, paramFloat), false);
    paramclass_332.method_51433(this.field_22793, paramString, paramInt1, paramInt2 + 2, a(paramBoolean ? -2235153 : -11905688, paramFloat), false);
  }
  
  private void b(class_332 paramclass_332, int paramInt1, int paramInt2, String paramString, boolean paramBoolean, float paramFloat) {
    int j = paramBoolean ? a(-10754352, paramFloat * 0.18F) : a(301989887, paramFloat);
    int k = paramBoolean ? a(-10754352, paramFloat * 0.7F) : a(872415231, paramFloat);
    int i = paramBoolean ? a(-10754352, paramFloat) : a(-11905688, paramFloat);
    TimeUtil.drawRoundedRect(paramclass_332, paramInt1, paramInt2, 150.0F, 16.0F, 5.0F, j, false);
    TimeUtil.drawOutline(paramclass_332, paramInt1, paramInt2, 150.0F, 16.0F, 5.0F, 1.0F, k, false);
    paramclass_332.method_51433(this.field_22793, paramString, paramInt1 + (150 - this.field_22793.method_1727(paramString)) / 2, paramInt2 + 16 / 2 - 4, i, false);
  }
  
  private void a(class_332 paramclass_332, float paramFloat) {
    int j = this.k;
    int k = this.l;
    if (j + 128 + 8 > a() + 480)
      j = a() + 480 - 128 - 8; 
    if (k + 136 + 8 > b() + 360)
      k = b() + 360 - 136 - 8; 
    Color color;
    float f1 = a(color = a(this.j))[0];
    float f2 = a(color)[1];
    float f3 = a(color)[2];
    TimeUtil.drawRoundedRect(paramclass_332, (j - 4), (k - 4), 144.0F, 152.0F, 8.0F, a(-16381424, paramFloat), false);
    TimeUtil.drawRoundedRect(paramclass_332, j, k, 136.0F, 144.0F, 6.0F, a(-15919840, paramFloat), false);
    TimeUtil.drawOutline(paramclass_332, j, k, 136.0F, 144.0F, 6.0F, 1.0F, a(-10754352, paramFloat * 0.5F), false);
    int i = j + 4;
    j = k + 4;
    k = i + 100 + 6;
    100.0F / 14.0F;
    100.0F / 14.0F;
    int m;
    for (m = 0; m < 14; m++) {
      float f = 1.0F - m / 14.0F;
      for (byte b = 0; b < 14; b++) {
        float f4 = b / 14.0F;
        paramclass_332.method_25294((int)(i + b * 7.142857F), (int)(j + m * 7.142857F), (int)(i + (b + 1) * 7.142857F), (int)(j + (m + 1) * 7.142857F), 0xFF000000 | Color.HSBtoRGB(f1, f4, f) & 0xFFFFFF);
      } 
    } 
    TimeUtil.drawOutline(paramclass_332, i, j, 100.0F, 100.0F, 2.0F, 1.0F, 1157627903, false);
    m = i + (int)(f2 * 100.0F);
    int n = j + (int)((1.0F - f3) * 100.0F);
    TimeUtil.drawRoundedRect(paramclass_332, (m - 4), (n - 4), 8.0F, 8.0F, 4.0F, -2013265920, false);
    TimeUtil.drawOutline(paramclass_332, (m - 4), (n - 4), 8.0F, 8.0F, 4.0F, 2.0F, -1, false);
    int i1;
    for (i1 = 0; i1 < 100; i1++) {
      float f = i1 / 100.0F;
      paramclass_332.method_25294(k, j + i1, k + 14, j + i1 + 1, 0xFF000000 | Color.HSBtoRGB(f, 1.0F, 1.0F) & 0xFFFFFF);
    } 
    TimeUtil.drawOutline(paramclass_332, k, j, 14.0F, 100.0F, 2.0F, 1.0F, 1157627903, false);
    i1 = j + (int)(f1 * 100.0F);
    TimeUtil.drawRoundedRect(paramclass_332, (k - 2), (i1 - 1), 18.0F, 3.0F, 1.5F, -1, false);
    int i2 = j + 100 + 6;
    for (j = 0; j < 120; j++) {
      float f = j / 120.0F;
      m = Color.HSBtoRGB(f1, f2, f3) & 0xFFFFFF;
      paramclass_332.method_25294(i + j, i2, i + j + 1, i2 + 8, (int)(f * 255.0F) << 24 | m);
    } 
    TimeUtil.drawOutline(paramclass_332, i, i2, 120.0F, 8.0F, 2.0F, 1.0F, 1157627903, false);
    j = i + (int)(color.getAlpha() / 255.0F * 120.0F);
    TimeUtil.drawRoundedRect(paramclass_332, (j - 2), (i2 - 2), 4.0F, 12.0F, 2.0F, -1, false);
    k = i;
    m = i2 + 12;
    i = 0xFF000000 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
    TimeUtil.drawRoundedRect(paramclass_332, k, m, 120.0F, 6.0F, 2.0F, i, false);
    TimeUtil.drawOutline(paramclass_332, k, m, 120.0F, 6.0F, 2.0F, 1.0F, 872415231, false);
  }
  
  public final boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    int i;
    int j;
    class_2248 class_22481;
    int k = (int)paramclass_11909.comp_4798();
    int m = (int)paramclass_11909.comp_4799();
    int n = paramclass_11909.method_74245();
    int i1 = a();
    int i2 = b();
    if (this.j != null) {
      int i7 = this.k;
      i = this.l;
      if (i7 + 128 + 8 > i1 + 480)
        i7 = i1 + 480 - 128 - 8; 
      if (i + 136 + 8 > i2 + 360)
        i = i2 + 360 - 136 - 8; 
      int i8 = i7 + 4;
      int i9 = i + 4;
      int i10 = i8 + 100 + 6;
      j = i9 + 100 + 6;
      if (k >= i8 && k < i8 + 100 && m >= i9 && m < i9 + 100) {
        a(k, m, i8, i9);
        this.m = true;
        return true;
      } 
      if (k >= i10 && k < i10 + 14 && m >= i9 && m < i9 + 100) {
        a(m, i9);
        this.n = true;
        return true;
      } 
      if (k >= i8 && k < i8 + 120 && m >= j && m < j + 8) {
        b(k, i8);
        this.o = true;
        return true;
      } 
      if (k < i7 - 4 || k > i7 + 128 + 12 || m < i - 4 || m > i + 136 + 12)
        this.j = null; 
      return true;
    } 
    int i3 = i1 + 10;
    int i4 = i2 + 36 + 38;
    int i5 = i2 + 36 + 64;
    if (m >= i4 && m <= i4 + 14 && k >= i3 && k <= i3 + 130) {
      this.a.setTracersEnabled(!this.a.isTracersEnabled());
      return true;
    } 
    if (m >= i5 && m <= i5 + 14 && k >= i3 && k <= i3 + 130) {
      this.a.setNotifyEnabled(!this.a.isNotifyEnabled());
      return true;
    } 
    int i6 = i1 + 150;
    i3 = i2 + 36;
    300 / 2;
    i5 = (i4 = i6 + 10) + 150 + 10;
    if (m >= i3 + 4 && m <= i3 + 24 - 4) {
      if (k >= i4 && k <= i4 + 150) {
        this.h = false;
        a(false);
        return true;
      } 
      if (k >= i5 && k <= i5 + 150) {
        this.h = true;
        a(false);
        return true;
      } 
    } 
    i3 = c();
    i4 = d();
    if (k >= i3 && k < i3 + 310 && m >= i4 && m < i4 + 222) {
      i5 = (k - i3) / 27;
      int i7 = (i6 = (m - i4) / 27 + this.i) * 10 + i5;
      if (i5 < 10 && i7 >= 0 && i7 < this.f.size()) {
        class_22481 = this.f.get(i7);
        if (n == 0) {
          if (this.c.contains(class_22481)) {
            this.c.remove(class_22481);
          } else {
            this.c.add(class_22481);
            this.d.putIfAbsent(class_22481, h());
          } 
          a(true);
        } else if (n == 1) {
          if (!this.c.contains(class_22481)) {
            this.c.add(class_22481);
            this.d.putIfAbsent(class_22481, h());
            a(true);
          } 
          n = i3 + i5 * 27;
          i = i4 + (i6 - this.i) * 27;
          this.k = n + 24 + 6;
          this.l = i - 4;
          this.j = class_22481;
        } 
        return true;
      } 
    } 
    i6 = class_22481 + 360 - 40 + 7;
    if (m >= i6 && m <= i6 + 26) {
      int i8 = i1 + 10;
      int i7 = i1 + 480 - 10 - 80 - 10 - 80;
      n = i1 + 480 - 10 - 80;
      if (a(k, m, i8, i6, 90)) {
        this.c.clear();
        this.d.clear();
        a(false);
        return true;
      } 
      if (a(k, m, i7, i6, 80)) {
        this.field_22787.method_1507(this.b);
        return true;
      } 
      if (a(k, m, n, i6, 80)) {
        i();
        return true;
      } 
    } 
    return super.method_25402(i, j);
  }
  
  public final boolean method_25403(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    int i = (int)paramclass_11909.comp_4798();
    int j = (int)paramclass_11909.comp_4799();
    if (this.j != null) {
      int k = this.k;
      int m = this.l;
      if (k + 128 + 8 > a() + 480)
        k = a() + 480 - 128 - 8; 
      if (m + 136 + 8 > b() + 360)
        m = b() + 360 - 136 - 8; 
      k += 4;
      m += 4;
      if (this.m) {
        a(i, j, k, m);
        return true;
      } 
      if (this.n) {
        a(j, m);
        return true;
      } 
      if (this.o) {
        b(i, k);
        return true;
      } 
    } 
    return super.method_25403(paramclass_11909, paramDouble1, paramDouble2);
  }
  
  public final boolean method_25406(class_11909 paramclass_11909) {
    this.m = false;
    this.n = false;
    this.o = false;
    return super.method_25406(paramclass_11909);
  }
  
  public final boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    int i = c();
    int j = d();
    if (paramDouble1 >= i && paramDouble1 < (i + 310) && paramDouble2 >= j && paramDouble2 < (j + 222)) {
      this.i = Math.max(0, Math.min(g(), this.i + ((paramDouble4 > 0.0D) ? -1 : 1)));
      return true;
    } 
    return super.method_25401(paramDouble1, paramDouble2, paramDouble3, paramDouble4);
  }
  
  public final boolean method_25400(class_11905 paramclass_11905) {
    String str;
    if ((str = paramclass_11905.method_74226()) != null && !str.isEmpty()) {
      this.g += this.g;
      a(false);
      return true;
    } 
    return super.method_25400(paramclass_11905);
  }
  
  public final boolean method_25404(class_11908 paramclass_11908) {
    if (paramclass_11908.method_74228() == 259 && !this.g.isEmpty()) {
      this.g = this.g.substring(0, this.g.length() - 1);
      a(false);
      return true;
    } 
    if (paramclass_11908.method_74231()) {
      if (this.j != null) {
        this.j = null;
        return true;
      } 
      i();
      return true;
    } 
    return super.method_25404(paramclass_11908);
  }
  
  public final boolean method_25421() {
    return false;
  }
  
  public final void method_25420(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {}
  
  private void a(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (this.j == null)
      return; 
    Color color = a(this.j);
    float f1 = Math.max(0.0F, Math.min(1.0F, (paramInt1 - paramInt3) / 100.0F));
    float f2 = 1.0F - Math.max(0.0F, Math.min(1.0F, (paramInt2 - paramInt4) / 100.0F));
    int i = Color.HSBtoRGB(a(color)[0], f1, f2);
    this.d.put(this.j, new Color(i >> 16 & 0xFF, i >> 8 & 0xFF, i & 0xFF, color.getAlpha()));
  }
  
  private void a(int paramInt1, int paramInt2) {
    if (this.j == null)
      return; 
    Color color = a(this.j);
    paramInt1 = Color.HSBtoRGB(Math.max(0.0F, Math.min(1.0F, (paramInt1 - paramInt2) / 100.0F)), a(color)[1], a(color)[2]);
    this.d.put(this.j, new Color(paramInt1 >> 16 & 0xFF, paramInt1 >> 8 & 0xFF, paramInt1 & 0xFF, color.getAlpha()));
  }
  
  private void b(int paramInt1, int paramInt2) {
    if (this.j == null)
      return; 
    Color color = a(this.j);
    paramInt1 = (int)(Math.max(0.0F, Math.min(1.0F, (paramInt1 - paramInt2) / 120.0F)) * 255.0F);
    this.d.put(this.j, new Color(color.getRed(), color.getGreen(), color.getBlue(), paramInt1));
  }
  
  private static float[] a(Color paramColor) {
    return Color.RGBtoHSB(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), null);
  }
  
  private static Color h() {
    int i = Color.HSBtoRGB((float)Math.random(), 0.8F, 1.0F);
    return new Color(i >> 16 & 0xFF, i >> 8 & 0xFF, i & 0xFF, 180);
  }
  
  private static int a(int paramInt, float paramFloat) {
    return Math.max(0, Math.min(255, (int)((paramInt >> 24 & 0xFF) * paramFloat))) << 24 | paramInt & 0xFFFFFF;
  }
  
  private static boolean a(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
    return (paramInt1 >= paramInt3 && paramInt1 <= paramInt3 + paramInt5 && paramInt2 >= paramInt4 && paramInt2 <= paramInt4 + 26);
  }
  
  private void a(class_332 paramclass_332, String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    paramclass_332.method_51433(this.field_22793, paramString, paramInt1 + (paramInt3 - this.field_22793.method_1727(paramString)) / 2, paramInt2 + 18 / 2, paramInt4, false);
  }
  
  private void i() {
    this.a.setSelectedBlocks(this.c);
    this.a.setBlockColors(this.d);
    ModuleManager.INSTANCE.saveConfig();
    this.field_22787.method_1507(this.b);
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\EventBus.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */