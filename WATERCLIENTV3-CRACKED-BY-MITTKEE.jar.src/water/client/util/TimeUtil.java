package water.client.util;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderPass;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1041;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.opengl.GL11;
import water.client.gui.ModuleDescription;
import water.client.gui.ModuleSearchField;
import water.client.gui.SearchField;
import water.client.gui.SettingColor;
import water.client.gui.SettingMode;
import water.client.gui.SettingSlider;
import water.client.gui.SettingToggle;

public final class TimeUtil {
  private static final List<Runnable> a = new ArrayList<>();
  
  private static boolean b = false;
  
  private static int c;
  
  private static int d;
  
  private static int e;
  
  private static int f;
  
  public static int getFixedScaledWidth() {
    return (int)Math.ceil(class_310.method_1551().method_22683().method_4480() / 1.0D);
  }
  
  public static int getFixedScaledHeight() {
    return (int)Math.ceil(class_310.method_1551().method_22683().method_4507() / 1.0D);
  }
  
  public static float getScaleFactor() {
    return class_310.method_1551().method_22683().method_4495() / 1.0F;
  }
  
  public static float convertX(float paramFloat) {
    return paramFloat * getScaleFactor();
  }
  
  public static float convertY(float paramFloat) {
    return paramFloat * getScaleFactor();
  }
  
  public static float convertSize(float paramFloat) {
    return paramFloat * getScaleFactor();
  }
  
  public static Matrix4f createProjection() {
    return (new Matrix4f()).ortho(0.0F, getFixedScaledWidth(), getFixedScaledHeight(), 0.0F, -1000.0F, 1000.0F);
  }
  
  public static Matrix4f createProjection(class_332 paramclass_332) {
    class_1041 class_1041 = class_310.method_1551().method_22683();
    Matrix3x2fStack matrix3x2fStack = paramclass_332.method_51448();
    return (new Matrix4f()).ortho(0.0F, class_1041.method_4486(), class_1041.method_4502(), 0.0F, -1000.0F, 1000.0F).mul((Matrix4fc)new Matrix4f(((Matrix3x2f)matrix3x2fStack).m00, ((Matrix3x2f)matrix3x2fStack).m01, 0.0F, 0.0F, ((Matrix3x2f)matrix3x2fStack).m10, ((Matrix3x2f)matrix3x2fStack).m11, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, ((Matrix3x2f)matrix3x2fStack).m20, ((Matrix3x2f)matrix3x2fStack).m21, 0.0F, 1.0F));
  }
  
  public static boolean hasScreenOpen() {
    class_310 class_310;
    return ((class_310 = class_310.method_1551()).field_1755 != null && !(class_310.field_1755 instanceof net.minecraft.class_408));
  }
  
  public static void drawRoundedRect(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt, boolean paramBoolean) {
    drawRoundedRect(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramInt, paramBoolean);
  }
  
  public static void drawRoundedRect(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, boolean paramBoolean, int... paramVarArgs) {
    drawRoundedRect(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat5, paramFloat5, paramFloat5, paramBoolean, paramVarArgs);
  }
  
  public static void drawRoundedRect(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, boolean paramBoolean, int... paramVarArgs) {
    drawRoundedRect(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramBoolean, paramVarArgs);
  }
  
  public static void drawRoundedRect(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt, boolean paramBoolean) {
    drawRoundedRect(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat5, paramFloat5, paramFloat5, paramBoolean, new int[] { paramInt });
  }
  
  public static void drawRoundedRect(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, boolean paramBoolean, int... paramVarArgs) {
    if (paramBoolean) {
      a.add(() -> SettingMode.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, 0.0F, paramArrayOfint));
      return;
    } 
    SettingMode.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, 0.0F, paramVarArgs);
  }
  
  public static void drawRoundedRect(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, boolean paramBoolean, int... paramVarArgs) {
    drawRoundedRect(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat5, paramFloat5, paramFloat5, paramBoolean, paramVarArgs);
  }
  
  public static void drawOutline(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt, boolean paramBoolean) {
    drawOutline(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat5, paramFloat5, paramFloat5, paramFloat6, paramInt, paramBoolean);
  }
  
  public static void drawOutline(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, int paramInt, boolean paramBoolean) {
    drawOutline(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramFloat9, paramInt, paramBoolean);
  }
  
  public static void drawOutline(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, boolean paramBoolean, int... paramVarArgs) {
    drawOutline(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat5, paramFloat5, paramFloat5, paramFloat6, paramBoolean, paramVarArgs);
  }
  
  public static void drawOutline(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, boolean paramBoolean, int... paramVarArgs) {
    drawOutline(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramFloat9, paramBoolean, paramVarArgs);
  }
  
  public static void drawOutline(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt, boolean paramBoolean) {
    drawOutline(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat5, paramFloat5, paramFloat5, paramFloat6, paramInt, paramBoolean);
  }
  
  public static void drawOutline(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, int paramInt, boolean paramBoolean) {
    if (paramBoolean) {
      a.add(() -> SettingToggle.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramFloat9, 0.0F, new int[] { paramInt }));
      return;
    } 
    SettingToggle.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramFloat9, 0.0F, new int[] { paramInt });
  }
  
  public static void drawOutline(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, boolean paramBoolean, int... paramVarArgs) {
    drawOutline(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat5, paramFloat5, paramFloat5, paramFloat6, paramBoolean, paramVarArgs);
  }
  
  public static void drawOutline(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, boolean paramBoolean, int... paramVarArgs) {
    if (paramBoolean) {
      a.add(() -> SettingToggle.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramFloat9, 0.0F, paramArrayOfint));
      return;
    } 
    SettingToggle.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramFloat8, paramFloat9, 0.0F, paramVarArgs);
  }
  
  public static void drawBlur(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, boolean paramBoolean) {
    Matrix4f matrix4f = createProjection(paramclass_332);
    if (paramBoolean) {
      a.add(() -> SettingSlider.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, 0.0F));
      return;
    } 
    SettingSlider.draw(matrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, 0.0F);
  }
  
  public static void drawArc(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt, boolean paramBoolean) {
    drawArc(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramInt, paramBoolean);
  }
  
  public static void drawArc(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, boolean paramBoolean, int... paramVarArgs) {
    drawArc(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramBoolean, paramVarArgs);
  }
  
  public static void drawArc(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt, boolean paramBoolean) {
    if (paramBoolean) {
      a.add(() -> ModuleDescription.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, 0.0F, new int[] { paramInt }));
      return;
    } 
    ModuleDescription.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, 0.0F, new int[] { paramInt });
  }
  
  public static void drawArc(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, boolean paramBoolean, int... paramVarArgs) {
    if (paramBoolean) {
      a.add(() -> ModuleDescription.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, 0.0F, paramArrayOfint));
      return;
    } 
    ModuleDescription.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, 0.0F, paramVarArgs);
  }
  
  public static void arcOutline(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, int paramInt1, int paramInt2, boolean paramBoolean) {
    arcOutline(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramInt1, paramInt2, paramBoolean);
  }
  
  public static void arcOutline(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, int paramInt1, int paramInt2, boolean paramBoolean) {
    if (paramBoolean) {
      a.add(() -> ModuleSearchField.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramInt1, paramInt2, 0.0F));
      return;
    } 
    ModuleSearchField.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat6, paramFloat7, paramInt1, paramInt2, 0.0F);
  }
  
  public static void drawTexture(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, class_2960 paramclass_2960, int paramInt, float paramFloat4, boolean paramBoolean) {
    drawTexture(createProjection(paramclass_332), paramFloat1, paramFloat2, paramFloat3, paramclass_2960, paramInt, paramFloat4, paramBoolean);
  }
  
  public static void drawTexture(Matrix4f paramMatrix4f, float paramFloat1, float paramFloat2, float paramFloat3, class_2960 paramclass_2960, int paramInt, float paramFloat4, boolean paramBoolean) {
    class_1044 class_1044;
    if ((class_1044 = class_310.method_1551().method_1531().method_4619(paramclass_2960)) != null) {
      if (paramBoolean) {
        a.add(() -> SettingColor.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramclass_1044.method_71659(), paramInt, paramFloat4, 0.0F));
        return;
      } 
      SettingColor.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, class_1044.method_71659(), paramInt, paramFloat4, 0.0F);
    } 
  }
  
  public static void drawLiquidGlass(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, int paramInt, boolean paramBoolean) {
    Matrix4f matrix4f = createProjection(paramclass_332);
    float[] arrayOfFloat = { paramFloat7 * paramFloat5 / 2.0F, paramFloat7 * paramFloat5 / 2.0F, paramFloat7 * paramFloat5 / 2.0F, paramFloat7 * paramFloat5 / 2.0F };
    float f1 = (paramInt >> 24 & 0xFF) / 255.0F;
    float f2 = (paramFloat4 == 240.0F) ? 100.0F : 50.0F;
    int i = paramInt | 0xFF000000;
    if (paramBoolean) {
      a.add(() -> SearchField.draw(paramMatrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramArrayOffloat, paramInt1, paramFloat5, paramFloat6, paramInt2, paramFloat7, paramBoolean, paramFloat8, paramFloat9, paramFloat10, 0.0F));
      return;
    } 
    SearchField.draw(matrix4f, paramFloat1, paramFloat2, paramFloat3, paramFloat4, arrayOfFloat, paramInt, f1, f2, i, 1.0F, true, 0.0F, paramFloat6, paramFloat5, 0.0F);
  }
  
  public static void addOverrideTask(Runnable paramRunnable) {
    a.add(paramRunnable);
  }
  
  public static void renderOverrides(class_332 paramclass_332) {
    if (a.isEmpty())
      return; 
    GL11.glDisable(2929);
    a.forEach(Runnable::run);
    a.clear();
    GL11.glEnable(2929);
    b = false;
    GlStateManager._disableScissorTest();
  }
  
  public static void clearOverrideTasks() {
    a.clear();
  }
  
  public static boolean hasOverrideTasks() {
    return !a.isEmpty();
  }
  
  public static void setScissor(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, boolean paramBoolean) {
    if (paramBoolean) {
      a.add(() -> a(paramFloat1, paramFloat2, paramFloat3, paramFloat4));
      return;
    } 
    a(paramFloat1, paramFloat2, paramFloat3, paramFloat4);
  }
  
  private static void a(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    class_1041 class_1041;
    double d = (class_1041 = class_310.method_1551().method_22683()).method_4495();
    int i3 = class_1041.method_4489();
    int n = class_1041.method_4506();
    b = true;
    c = (int)paramFloat1;
    d = (int)paramFloat2;
    e = (int)paramFloat3;
    f = (int)paramFloat4;
    int i = (int)Math.round(c * d);
    int j = (int)Math.round(d * d);
    int k = (int)Math.round(e * d);
    int m = (int)Math.round(f * d);
    j = n - j + m;
    int i1 = Math.max(0, i);
    int i2 = Math.max(0, j);
    i = Math.min(i3, i + k);
    j = Math.min(n, j + m);
    i = Math.max(0, i - i1);
    j = Math.max(0, j - i2);
    if (i == 0 || j == 0) {
      b = false;
      GlStateManager._disableScissorTest();
      return;
    } 
    GlStateManager._enableScissorTest();
    GlStateManager._scissorBox(i1, i2, i, j);
  }
  
  public static void applyScissor(RenderPass paramRenderPass) {
    if (b)
      paramRenderPass.enableScissor(c, d, c + e, d + f); 
  }
  
  public static void clearScissor(boolean paramBoolean) {
    if (paramBoolean) {
      a.add(() -> {
            b = false;
            GlStateManager._disableScissorTest();
          });
      return;
    } 
    b = false;
    GlStateManager._disableScissorTest();
  }
  
  public static boolean isOverrideActive() {
    class_310 class_310;
    return ((class_310 = class_310.method_1551()).field_1755 == null || class_310.field_1755 instanceof net.minecraft.class_408);
  }
  
  public static void unscaledProjection(class_332 paramclass_332) {
    double d = class_310.method_1551().method_22683().method_4495();
    paramclass_332.method_51448().scale((float)(1.0D / d), (float)(1.0D / d));
  }
  
  public static void scaledProjection(class_332 paramclass_332) {
    double d = class_310.method_1551().method_22683().method_4495();
    paramclass_332.method_51448().scale((float)d, (float)d);
  }
  
  public static int multiplyColor(int paramInt, float paramFloat) {
    int k = paramInt & 0xFF000000;
    float f2 = (paramInt >> 16 & 0xFF) / 255.0F;
    float f3 = (paramInt >> 8 & 0xFF) / 255.0F;
    float f1 = (paramInt & 0xFF) / 255.0F;
    f2 = Math.min(f2 * paramFloat, 1.0F);
    f3 = Math.min(f3 * paramFloat, 1.0F);
    f1 = Math.min(f1 * paramFloat, 1.0F);
    int j = (int)(f2 * 255.0F);
    int m = (int)(f3 * 255.0F);
    int i = (int)(f1 * 255.0F);
    return k | j << 16 | m << 8 | i;
  }
  
  public static int interpolateColor(int paramInt1, int paramInt2, float paramFloat) {
    int i = paramInt1 >> 24 & 0xFF;
    int j = paramInt1 >> 16 & 0xFF;
    int k = paramInt1 >> 8 & 0xFF;
    paramInt1 &= 0xFF;
    int m = paramInt2 >> 24 & 0xFF;
    int n = paramInt2 >> 16 & 0xFF;
    int i1 = paramInt2 >> 8 & 0xFF;
    paramInt2 &= 0xFF;
    i = (int)(i + (m - i) * paramFloat);
    j = (int)(j + (n - j) * paramFloat);
    k = (int)(k + (i1 - k) * paramFloat);
    paramInt1 = (int)(paramInt1 + (paramInt2 - paramInt1) * paramFloat);
    return i << 24 | j << 16 | k << 8 | paramInt1;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\TimeUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */