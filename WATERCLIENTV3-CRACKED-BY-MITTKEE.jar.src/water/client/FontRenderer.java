package water.client;

import com.water.module.Category;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import net.minecraft.class_1293;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;
import water.client.util.TimeUtil;

public final class FontRenderer {
  public static final FontRenderer INSTANCE = new FontRenderer();
  
  private String a = null;
  
  private int b;
  
  private int c;
  
  private boolean d = false;
  
  public final boolean onMouseClick(double paramDouble1, double paramDouble2, int paramInt) {
    if (paramInt != 0) {
      this.a = null;
      this.d = false;
      return false;
    } 
    HudRenderer.a[] arrayOfA;
    int i = (arrayOfA = HudRenderer.a.values()).length;
    for (byte b = 0; b < i; b++) {
      HudRenderer.a a;
      if (HudRenderer.isElementVisible(a = arrayOfA[b])) {
        int[] arrayOfInt = a(a);
        int j = b(a);
        int k = c(a);
        if (paramDouble1 >= arrayOfInt[0] && paramDouble1 <= (arrayOfInt[0] + j) && paramDouble2 >= arrayOfInt[1] && paramDouble2 <= (arrayOfInt[1] + k)) {
          this.a = a.name();
          this.b = (int)(paramDouble1 - arrayOfInt[0]);
          this.c = (int)(paramDouble2 - arrayOfInt[1]);
          this.d = true;
          return true;
        } 
      } 
    } 
    this.a = null;
    this.d = false;
    return false;
  }
  
  public final boolean isDragging() {
    return (this.a != null && this.d);
  }
  
  public final void onMouseDrag(double paramDouble1, double paramDouble2) {
    if (this.a == null || !this.d)
      return; 
    class_310 class_310;
    long l;
    if ((class_310 = class_310.method_1551()) != null && class_310.method_22683() != null && (l = class_310.method_22683().method_4490()) != 0L && GLFW.glfwGetMouseButton(l, 0) != 1) {
      onMouseRelease();
      return;
    } 
    try {
      HudRenderer.a a = HudRenderer.a.valueOf(this.a);
      int j = (int)Math.round(paramDouble1 - this.b);
      int i = (int)Math.round(paramDouble2 - this.c);
      if (class_310 != null && class_310.method_22683() != null) {
        int k = class_310.method_22683().method_4486();
        int m = class_310.method_22683().method_4502();
        int n = b(a);
        int i1 = c(a);
        if (n <= 0)
          n = 1; 
        if (i1 <= 0)
          i1 = 1; 
        if (k > 0) {
          k = Math.max(0, k - n);
          if (j < 0) {
            j = 0;
          } else if (j > k) {
            j = k;
          } 
        } 
        if (m > 0) {
          k = Math.max(0, m - i1);
          if (i < 0) {
            i = 0;
          } else if (i > k) {
            i = k;
          } 
        } 
      } 
      if (a == HudRenderer.a.MODULE_LIST) {
        HudRenderer.setElementPos(a, j + b(a), i);
        return;
      } 
      HudRenderer.setElementPos(a, j, i);
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  public final void onMouseRelease() {
    this.a = null;
    this.d = false;
  }
  
  public final boolean onMouseScroll(double paramDouble1, double paramDouble2, double paramDouble3) {
    if (paramDouble3 == 0.0D)
      return false; 
    if (!HudRenderer.isElementVisible(HudRenderer.a.SPOTIFY_HUD))
      return false; 
    int[] arrayOfInt = HudRenderer.getElementPos(HudRenderer.a.SPOTIFY_HUD);
    int i = InfoRenderer.getCardW();
    int j = InfoRenderer.getCardH();
    if (paramDouble1 < arrayOfInt[0] || paramDouble1 > (arrayOfInt[0] + i) || paramDouble2 < arrayOfInt[1] || paramDouble2 > (arrayOfInt[1] + j))
      return false; 
    float f = (float)(paramDouble3 * 0.08D);
    InfoRenderer.setScale(InfoRenderer.getScale() + f);
    return true;
  }
  
  private static int[] a(HudRenderer.a parama) {
    int i;
    float f = (parama == HudRenderer.a.SPOTIFY_HUD) ? 1.0F : HudRenderer.getHudScale();
    if (parama == HudRenderer.a.MODULE_LIST) {
      int[] arrayOfInt1 = HudRenderer.getModuleListBounds();
      int[] arrayOfInt2 = HudRenderer.getElementPos(HudRenderer.a.MODULE_LIST);
      i = Math.round(arrayOfInt1[2] * f);
      return new int[] { arrayOfInt2[0] - i, Math.round(arrayOfInt2[1] * 1.0F) };
    } 
    int[] arrayOfInt = HudRenderer.getElementBounds(i);
    return new int[] { Math.round(arrayOfInt[0] * f), Math.round(arrayOfInt[1] * f) };
  }
  
  private static int b(HudRenderer.a parama) {
    float f = (parama == HudRenderer.a.SPOTIFY_HUD) ? 1.0F : HudRenderer.getHudScale();
    return (parama == HudRenderer.a.MODULE_LIST) ? Math.round(HudRenderer.getModuleListBounds()[2] * f) : ((parama == HudRenderer.a.SPOTIFY_HUD) ? InfoRenderer.getCardW() : ((class_310.method_1551() == null) ? 80 : Math.round(HudRenderer.getElementBounds(parama)[2] * f)));
  }
  
  private static int c(HudRenderer.a parama) {
    float f = (parama == HudRenderer.a.SPOTIFY_HUD) ? 1.0F : HudRenderer.getHudScale();
    return (parama == HudRenderer.a.MODULE_LIST) ? Math.round(HudRenderer.getModuleListBounds()[3] * f) : ((parama == HudRenderer.a.SPOTIFY_HUD) ? InfoRenderer.getCardH() : Math.round(HudRenderer.getElementBounds(parama)[3] * f));
  }
  
  public final void render(class_332 paramclass_332, int paramInt1, int paramInt2) {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null)
      return; 
    paramInt2 = ConfigSerializer.getAccentARGB();
    HudRenderer.a[] arrayOfA;
    int i = (arrayOfA = HudRenderer.a.values()).length;
    for (byte b = 0; b < i; b++) {
      HudRenderer.a a;
      if (HudRenderer.isElementVisible(a = arrayOfA[b])) {
        Iterator<Module> iterator;
        int[] arrayOfInt = a(a);
        int j = b(a);
        int k = c(a);
        boolean bool = a.name().equals(this.a);
        if (a == HudRenderer.a.MODULE_LIST) {
          class_327 class_327 = class_310.field_1772;
          ArrayList<Module> arrayList = new ArrayList();
          Iterator<Module> iterator1 = ModuleManager.INSTANCE.getModules().iterator();
          while (iterator1.hasNext()) {
            Module module;
            if ((module = iterator1.next()).isEnabled() && module.getCategory() != Category.CLIENT)
              arrayList.add(module); 
          } 
          if (arrayList.isEmpty()) {
            if (bool)
              TimeUtil.drawOutline(paramclass_332, arrayOfInt[0], arrayOfInt[1], j, k, 6.0F, 1.0F, paramInt2, false); 
          } else {
            arrayList.sort(Comparator.<Module>comparingInt(paramModule -> paramclass_327.method_1727(paramModule.getName())).reversed());
            int[] arrayOfInt1;
            int m = (arrayOfInt1 = HudRenderer.getElementPos(HudRenderer.a.MODULE_LIST))[1];
            iterator = arrayList.iterator();
            while (iterator.hasNext()) {
              String str = ((Module)iterator.next()).getName();
              int n = class_327.method_1727(str) + 14;
              j = arrayOfInt1[0] - n;
              TimeUtil.drawOutline(paramclass_332, j, m, n, 14.0F, 6.0F, 1.0F, paramInt2, false);
              m += 18;
            } 
          } 
        } else {
          Iterator<?> iterator1;
          int m;
          if (iterator == HudRenderer.a.POTION_EFFECTS) {
            class_327 class_327 = class_310.field_1772;
            ArrayList<?> arrayList;
            if (!(arrayList = new ArrayList(class_310.field_1724.method_6026())).isEmpty()) {
              arrayList.sort(Comparator.comparingInt(paramclass_1293 -> paramclass_327.method_1727(HudRenderer.getEffectName(paramclass_1293))));
              int[] arrayOfInt1;
              int n = (arrayOfInt1 = HudRenderer.getElementPos(HudRenderer.a.POTION_EFFECTS))[1];
              iterator1 = arrayList.iterator();
              while (iterator1.hasNext()) {
                String str = HudRenderer.getEffectName((class_1293)iterator1.next());
                m = class_327.method_1727(str) + 14;
                TimeUtil.drawOutline(paramclass_332, arrayOfInt1[0], n, m, 14.0F, 5.0F, 1.0F, paramInt2, false);
                n += 17;
              } 
            } 
          } else {
            float f = (iterator1 == HudRenderer.a.WATERMARK) ? 6.0F : 5.0F;
            if (iterator1 == HudRenderer.a.SPOTIFY_HUD)
              f = 2.0F * InfoRenderer.getScale(); 
            TimeUtil.drawOutline(paramclass_332, m[0], m[1], j, k, f, 1.0F, paramInt2, false);
          } 
        } 
      } 
    } 
  }
  
  public static String a() {
    return "A";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\FontRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */