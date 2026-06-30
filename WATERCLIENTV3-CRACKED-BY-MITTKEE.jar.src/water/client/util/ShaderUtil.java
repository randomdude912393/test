package water.client.util;

import java.awt.Color;
import java.lang.reflect.Method;
import java.util.function.Supplier;
import net.minecraft.class_12249;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_310;
import net.minecraft.class_3545;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_9799;
import net.minecraft.class_9974;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public class ShaderUtil {
  private static final Matrix4f a = new Matrix4f();
  
  private static final FrustumIntersection b = new FrustumIntersection();
  
  private static boolean c;
  
  private static double d;
  
  private static double e;
  
  private static double f;
  
  private static final ThreadLocal<a> g = ThreadLocal.withInitial(a::new);
  
  private static Method h;
  
  public static b beginWorldBatch(class_4587 paramclass_4587) {
    return new b(paramclass_4587);
  }
  
  public static void updateFrustum(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2, class_243 paramclass_243) {
    if (paramMatrix4f1 == null || paramMatrix4f2 == null || paramclass_243 == null) {
      c = false;
      return;
    } 
    paramMatrix4f2.mul((Matrix4fc)paramMatrix4f1, a);
    b.set((Matrix4fc)a);
    d = paramclass_243.field_1352;
    e = paramclass_243.field_1351;
    f = paramclass_243.field_1350;
    c = true;
  }
  
  public static boolean isWorldBoxVisible(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6) {
    if (!c)
      return true; 
    float f1 = (float)(paramDouble1 - d);
    float f2 = (float)(paramDouble2 - e);
    float f3 = (float)(paramDouble3 - f);
    float f4 = (float)(paramDouble4 - d);
    float f5 = (float)(paramDouble5 - e);
    float f6 = (float)(paramDouble6 - f);
    int i;
    return ((i = b.intersectAab(f1, f2, f3, f4, f5, f6)) == -1 || i == -2);
  }
  
  public static class_4184 getCamera() {
    return (class_310.method_1551()).field_1773.method_19418();
  }
  
  public static class_243 getCameraPos(class_4184 paramclass_4184) {
    if (h == null) {
      Method[] arrayOfMethod;
      int i = (arrayOfMethod = class_4184.class.getMethods()).length;
      for (byte b = 0; b < i; b++) {
        Method method;
        if ((method = arrayOfMethod[b]).getReturnType() == class_243.class && method.getParameterCount() == 0) {
          h = method;
          break;
        } 
      } 
    } 
    try {
      return (class_243)h.invoke(paramclass_4184, new Object[0]);
    } catch (Exception exception) {
      return (class_310.method_1551()).field_1724.method_5836(1.0F);
    } 
  }
  
  public static void renderFilledBox(class_4587 paramclass_4587, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, Color paramColor) {
    a a2;
    (a2 = g.get()).a(paramclass_4587);
    Color color = paramColor;
    double d3 = paramDouble3;
    double d2 = paramDouble2;
    double d1 = paramDouble1;
    a a1;
    class_4588 class_4588 = (a1 = a2).a.method_73477(class_12249.method_76019());
    int i = color.getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
    class_4587.class_4665 class_4665 = a1.b.method_23760();
    float f1 = (float)d1;
    float f2 = (float)d2;
    float f3 = (float)d3;
    float f4 = (float)paramDouble4;
    float f5 = (float)paramDouble5;
    float f6 = (float)paramDouble6;
    class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
    a1.c = true;
    a2.a();
  }
  
  public static void renderOutlineBox(class_4587 paramclass_4587, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, Color paramColor) {
    a a2;
    (a2 = g.get()).a(paramclass_4587);
    Color color = paramColor;
    double d = paramDouble1;
    a a1;
    class_4588 class_4588 = (a1 = a2).a.method_73477(class_12249.method_76015());
    int i = color.getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
    class_9974.method_62296(a1.b, class_4588, class_259.method_1081(d, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6), 0.0D, 0.0D, 0.0D, i, 2.0F);
    a1.c = true;
    a2.a();
  }
  
  public static void renderLine(class_4587 paramclass_4587, Color paramColor, class_243 paramclass_2431, class_243 paramclass_2432) {
    renderLine(paramclass_4587, paramColor, paramclass_2431, paramclass_2432, 2.0F);
  }
  
  public static void renderLine(class_4587 paramclass_4587, Color paramColor, class_243 paramclass_2431, class_243 paramclass_2432, float paramFloat) {
    a a2;
    (a2 = g.get()).a(paramclass_4587);
    a a1;
    class_4588 class_4588 = (a1 = a2).a.method_73477(class_12249.method_76015());
    int i = paramColor.getAlpha() << 24 | paramColor.getRed() << 16 | paramColor.getGreen() << 8 | paramColor.getBlue();
    class_4587.class_4665 class_4665 = a1.b.method_23760();
    Vector3f vector3f = (new Vector3f((float)(paramclass_2432.field_1352 - paramclass_2431.field_1352), (float)(paramclass_2432.field_1351 - paramclass_2431.field_1351), (float)(paramclass_2432.field_1350 - paramclass_2431.field_1350))).normalize();
    paramFloat = Math.max(1.0F, paramFloat);
    class_4588.method_56824(class_4665, (float)paramclass_2431.field_1352, (float)paramclass_2431.field_1351, (float)paramclass_2431.field_1350).method_39415(i).method_61959(class_4665, vector3f).method_75298(paramFloat);
    class_4588.method_56824(class_4665, (float)paramclass_2432.field_1352, (float)paramclass_2432.field_1351, (float)paramclass_2432.field_1350).method_39415(i).method_61959(class_4665, vector3f).method_75298(paramFloat);
    a1.c = true;
    a2.a();
  }
  
  public static class_243 getCameraForward(class_4184 paramclass_4184) {
    return (new class_243(0.0D, 0.0D, 1.0D)).method_1037(-((float)Math.toRadians(paramclass_4184.method_19329()))).method_1024(-((float)Math.toRadians(paramclass_4184.method_19330()))).method_1029();
  }
  
  public static class_243 getCameraRight(class_4184 paramclass_4184) {
    return (new class_243(1.0D, 0.0D, 0.0D)).method_1024(-((float)Math.toRadians(paramclass_4184.method_19330()))).method_1029();
  }
  
  public static class_243 getCameraUp(class_243 paramclass_2431, class_243 paramclass_2432) {
    return paramclass_2431.method_1036(paramclass_2432).method_1029();
  }
  
  public static class_243 getSpreadTracerEnd(double paramDouble1, double paramDouble2, double paramDouble3, class_243 paramclass_2431, class_243 paramclass_2432, class_243 paramclass_2433, double paramDouble4, double paramDouble5) {
    double d1 = paramDouble1 * paramclass_2432.field_1352 + paramDouble2 * paramclass_2432.field_1351 + paramDouble3 * paramclass_2432.field_1350;
    double d2 = paramDouble1 * paramclass_2433.field_1352 + paramDouble2 * paramclass_2433.field_1351 + paramDouble3 * paramclass_2433.field_1350;
    double d3;
    double d4 = Math.max(Math.abs(d3 = paramDouble1 * paramclass_2431.field_1352 + paramDouble2 * paramclass_2431.field_1351 + paramDouble3 * paramclass_2431.field_1350), 0.25D);
    double d5 = d1 / d4;
    double d6 = d2 / d4;
    double d7;
    if (d3 <= 0.0D && (d7 = Math.hypot(d5, d6)) < paramDouble5)
      if (d7 < 1.0E-4D) {
        d5 = paramDouble5;
        d6 = 0.0D;
      } else {
        double d = paramDouble5 / d7;
        d5 *= d;
        d6 *= d;
      }  
    return paramclass_2431.method_1019(paramclass_2432.method_1021(d5)).method_1019(paramclass_2433.method_1021(d6)).method_1029().method_1021(paramDouble4);
  }
  
  public static class_243 getSpreadTracerEnd(class_243 paramclass_2431, class_243 paramclass_2432, class_243 paramclass_2433, class_243 paramclass_2434, double paramDouble1, double paramDouble2) {
    return getSpreadTracerEnd(paramclass_2431.field_1352, paramclass_2431.field_1351, paramclass_2431.field_1350, paramclass_2432, paramclass_2433, paramclass_2434, paramDouble1, paramDouble2);
  }
  
  public static class_243 getClampedTracerEnd(class_243 paramclass_2431, class_243 paramclass_2432, class_243 paramclass_2433, class_243 paramclass_2434, class_243 paramclass_2435, double paramDouble) {
    class_310 class_310;
    int m = (class_310 = class_310.method_1551()).method_22683().method_4486();
    int k = class_310.method_22683().method_4502();
    class_243 class_2433;
    class_3545<class_243, Boolean> class_3545;
    if ((class_3545 = ProjectionUtil.project(ProjectionUtil.modelViewMatrix, ProjectionUtil.projectionMatrix, paramclass_2432)) != null && ((Boolean)class_3545.method_15441()).booleanValue() && (class_2433 = (class_243)class_3545.method_15442()).field_1352 >= 0.0D && class_2433.field_1352 <= m && class_2433.field_1351 >= 0.0D && class_2433.field_1351 <= k)
      return paramclass_2431; 
    Vector3f vector3f;
    if ((vector3f = ProjectionUtil.projectWithClamp(ProjectionUtil.modelViewMatrix, ProjectionUtil.projectionMatrix, paramclass_2432)) == null)
      return paramclass_2431; 
    class_243 class_2432 = paramclass_2435;
    class_243 class_2431 = paramclass_2434;
    paramclass_2435 = paramclass_2433;
    int j = k;
    int i = m;
    float f = vector3f.y;
    double d1 = (vector3f.x / i) * 2.0D - 1.0D;
    double d2 = 1.0D - (f / j) * 2.0D;
    double d3 = (ProjectionUtil.projectionMatrix.m11() / ProjectionUtil.projectionMatrix.m00());
    double d4 = 1.0D / ProjectionUtil.projectionMatrix.m11();
    return paramclass_2435.method_1019(class_2431.method_1021(d1 * d3 * d4)).method_1019(class_2432.method_1021(d2 * d4)).method_1029().method_1021(paramDouble);
  }
  
  public static String a() {
    return "D";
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
  
  public static final class b {
    private final class_4587 a;
    
    private final class_9799 b;
    
    private final class_4597.class_4598 c;
    
    private boolean d;
    
    private boolean e;
    
    b(class_4587 param1class_4587) {
      this.a = param1class_4587;
      this.b = new class_9799(2097152);
      this.c = class_4597.method_22991(this.b);
    }
    
    public final void renderFilledBox(double param1Double1, double param1Double2, double param1Double3, double param1Double4, double param1Double5, double param1Double6, Color param1Color) {
      class_4588 class_4588 = this.c.method_73477(class_12249.method_76019());
      int i = param1Color.getAlpha() << 24 | param1Color.getRed() << 16 | param1Color.getGreen() << 8 | param1Color.getBlue();
      class_4587.class_4665 class_4665 = this.a.method_23760();
      float f1 = (float)param1Double1;
      float f2 = (float)param1Double2;
      float f3 = (float)param1Double3;
      float f4 = (float)param1Double4;
      float f5 = (float)param1Double5;
      float f6 = (float)param1Double6;
      class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
      class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
      class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
      class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
      class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
      class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
      class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
      class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
      class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
      class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
      class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
      class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
      class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
      class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
      class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
      class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
      class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
      this.d = true;
    }
    
    public final void renderOutlineBox(double param1Double1, double param1Double2, double param1Double3, double param1Double4, double param1Double5, double param1Double6, Color param1Color) {
      class_4588 class_4588 = this.c.method_73477(class_12249.method_76015());
      int i = param1Color.getAlpha() << 24 | param1Color.getRed() << 16 | param1Color.getGreen() << 8 | param1Color.getBlue();
      class_9974.method_62296(this.a, class_4588, class_259.method_1081(param1Double1, param1Double2, param1Double3, param1Double4, param1Double5, param1Double6), 0.0D, 0.0D, 0.0D, i, 2.0F);
      this.d = true;
    }
    
    public final void renderLine(Color param1Color, class_243 param1class_2431, class_243 param1class_2432, float param1Float) {
      class_4588 class_4588 = this.c.method_73477(class_12249.method_76015());
      int i = param1Color.getAlpha() << 24 | param1Color.getRed() << 16 | param1Color.getGreen() << 8 | param1Color.getBlue();
      class_4587.class_4665 class_4665 = this.a.method_23760();
      Vector3f vector3f = (new Vector3f((float)(param1class_2432.field_1352 - param1class_2431.field_1352), (float)(param1class_2432.field_1351 - param1class_2431.field_1351), (float)(param1class_2432.field_1350 - param1class_2431.field_1350))).normalize();
      param1Float = Math.max(1.0F, param1Float);
      class_4588.method_56824(class_4665, (float)param1class_2431.field_1352, (float)param1class_2431.field_1351, (float)param1class_2431.field_1350).method_39415(i).method_61959(class_4665, vector3f).method_75298(param1Float);
      class_4588.method_56824(class_4665, (float)param1class_2432.field_1352, (float)param1class_2432.field_1351, (float)param1class_2432.field_1350).method_39415(i).method_61959(class_4665, vector3f).method_75298(param1Float);
      this.d = true;
    }
    
    public final void flush() {
      if (this.e)
        return; 
      try {
        if (this.d) {
          GL11.glDisable(2929);
          this.c.method_22993();
          GL11.glEnable(2929);
          this.d = false;
        } 
        return;
      } finally {
        this.b.close();
        this.e = true;
      } 
    }
  }
  
  private static final class a {
    private final class_9799 d = new class_9799(524288);
    
    final class_4597.class_4598 a = class_4597.method_22991(this.d);
    
    class_4587 b;
    
    boolean c;
    
    final void a(class_4587 param1class_4587) {
      this.b = param1class_4587;
      this.c = false;
    }
    
    final void a() {
      if (!this.c)
        return; 
      GL11.glDisable(2929);
      this.a.method_22993();
      GL11.glEnable(2929);
      this.c = false;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\ShaderUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */