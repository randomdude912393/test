package water.client.util;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3545;
import net.minecraft.class_4184;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public final class ProjectionUtil {
  public static final Matrix4f projectionMatrix = new Matrix4f();
  
  public static final Matrix4f modelViewMatrix = new Matrix4f();
  
  public static final Matrix4f positionMatrix = new Matrix4f();
  
  static class_310 a = class_310.method_1551();
  
  public static class_243 worldSpaceToScreenSpace(class_243 paramclass_243) {
    class_4184 class_4184 = (a.method_1561()).field_4686;
    int i = a.method_22683().method_4507();
    int[] arrayOfInt = new int[4];
    GL11.glGetIntegerv(2978, arrayOfInt);
    Vector3f vector3f = new Vector3f();
    double d1 = paramclass_243.field_1352 - (class_4184.method_71156()).field_1352;
    double d2 = paramclass_243.field_1351 - (class_4184.method_71156()).field_1351;
    double d3 = paramclass_243.field_1350 - (class_4184.method_71156()).field_1350;
    Vector4f vector4f = (new Vector4f((float)d1, (float)d2, (float)d3, 1.0F)).mul((Matrix4fc)positionMatrix);
    Matrix4f matrix4f1 = new Matrix4f((Matrix4fc)projectionMatrix);
    Matrix4f matrix4f2 = new Matrix4f((Matrix4fc)modelViewMatrix);
    matrix4f1.mul((Matrix4fc)matrix4f2).project(vector4f.x(), vector4f.y(), vector4f.z(), arrayOfInt, vector3f);
    return new class_243((vector3f.x / a.method_22683().method_4495()), ((i - vector3f.y) / a.method_22683().method_4495()), vector3f.z);
  }
  
  public static class_3545<class_243, Boolean> project(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2, class_243 paramclass_243) {
    if (a.field_1773 == null || a.method_1560() == null)
      return null; 
    a a = new a();
    return !projectToScreen(paramMatrix4f1, paramMatrix4f2, paramclass_243.field_1352, paramclass_243.field_1351, paramclass_243.field_1350, a) ? null : new class_3545(new class_243(a.x, a.y, a.z), Boolean.valueOf(a.visible));
  }
  
  public static boolean projectToScreen(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2, double paramDouble1, double paramDouble2, double paramDouble3, a parama) {
    if (a.field_1773 == null || a.method_1560() == null || parama == null)
      return false; 
    class_243 class_243 = a.field_1773.method_19418().method_71156();
    double d1 = paramDouble1 - class_243.field_1352;
    double d2 = paramDouble2 - class_243.field_1351;
    double d3 = paramDouble3 - class_243.field_1350;
    double d4 = paramMatrix4f1.m00() * d1 + paramMatrix4f1.m10() * d2 + paramMatrix4f1.m20() * d3 + paramMatrix4f1.m30();
    double d5 = paramMatrix4f1.m01() * d1 + paramMatrix4f1.m11() * d2 + paramMatrix4f1.m21() * d3 + paramMatrix4f1.m31();
    double d6 = paramMatrix4f1.m02() * d1 + paramMatrix4f1.m12() * d2 + paramMatrix4f1.m22() * d3 + paramMatrix4f1.m32();
    double d7 = paramMatrix4f1.m03() * d1 + paramMatrix4f1.m13() * d2 + paramMatrix4f1.m23() * d3 + paramMatrix4f1.m33();
    double d8 = paramMatrix4f2.m00() * d4 + paramMatrix4f2.m10() * d5 + paramMatrix4f2.m20() * d6 + paramMatrix4f2.m30() * d7;
    double d9 = paramMatrix4f2.m01() * d4 + paramMatrix4f2.m11() * d5 + paramMatrix4f2.m21() * d6 + paramMatrix4f2.m31() * d7;
    double d10 = paramMatrix4f2.m02() * d4 + paramMatrix4f2.m12() * d5 + paramMatrix4f2.m22() * d6 + paramMatrix4f2.m32() * d7;
    double d11;
    boolean bool = ((d11 = paramMatrix4f2.m03() * d4 + paramMatrix4f2.m13() * d5 + paramMatrix4f2.m23() * d6 + paramMatrix4f2.m33() * d7) > 0.0D) ? true : false;
    double d12 = (d11 != 0.0D) ? (1.0D / d11) : 0.0D;
    double d13 = d8 * d12;
    double d14 = d9 * d12;
    double d15 = d10 * d12;
    double d16 = (d13 * 0.5D + 0.5D) * a.method_22683().method_4486();
    double d17 = (0.5D - d14 * 0.5D) * a.method_22683().method_4502();
    parama.set(d16, d17, d15, d11, bool);
    return true;
  }
  
  public static Vector3f projectVector(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2, class_243 paramclass_243) {
    class_3545<class_243, Boolean> class_3545;
    if ((class_3545 = project(paramMatrix4f1, paramMatrix4f2, paramclass_243)) == null)
      return null; 
    class_243 class_2431 = (class_243)class_3545.method_15442();
    return new Vector3f((float)class_2431.field_1352, (float)class_2431.field_1351, (float)class_2431.field_1350);
  }
  
  public static Vector3f project(double paramDouble1, double paramDouble2, double paramDouble3) {
    return (a.field_1773 == null || a.method_1560() == null) ? null : project(new class_243(paramDouble1, paramDouble2, paramDouble3));
  }
  
  public static Vector3f project(class_243 paramclass_243) {
    return (a.field_1773 == null || a.method_1560() == null) ? null : (((paramclass_243 = worldSpaceToScreenSpace(paramclass_243)).field_1350 < 0.0D || paramclass_243.field_1350 > 1.0D) ? null : new Vector3f((float)paramclass_243.field_1352, (float)paramclass_243.field_1351, (float)paramclass_243.field_1350));
  }
  
  public static Vector3f projectWithClamp(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2, class_243 paramclass_243) {
    if (a.field_1773 == null || a.method_1560() == null)
      return null; 
    if ((paramclass_243 = paramclass_243.method_1020(a.field_1773.method_19418().method_71156())).method_1027() < 1.0E-4D)
      return new Vector3f(a.method_22683().method_4486() / 2.0F, a.method_22683().method_4502() / 2.0F, 0.0F); 
    Vector4f vector4f;
    (vector4f = new Vector4f((float)paramclass_243.field_1352, (float)paramclass_243.field_1351, (float)paramclass_243.field_1350, 1.0F)).mul((Matrix4fc)paramMatrix4f1);
    vector4f.mul((Matrix4fc)paramMatrix4f2);
    boolean bool = (vector4f.w() <= 0.0F) ? true : false;
    float f2;
    if ((f2 = Math.abs(vector4f.w())) < 0.001F)
      f2 = 0.001F; 
    float f4 = vector4f.x() / f2;
    f2 = vector4f.y() / f2;
    float f3 = a.method_22683().method_4486();
    float f5 = a.method_22683().method_4502();
    float f6 = f3 / 2.0F;
    float f7 = f5 / 2.0F;
    f4 = (f4 * 0.5F + 0.5F) * f3;
    f2 = (0.5F - f2 * 0.5F) * f5;
    if (!bool && f4 >= 0.0F && f4 <= f3 && f2 >= 0.0F && f2 <= f5)
      return new Vector3f(f4, f2, 0.0F); 
    float f1 = f4 - f6;
    f2 -= f7;
    if (f1 == 0.0F && f2 == 0.0F)
      f2 = 1.0F; 
    f3 = f3 / 2.0F - 10.0F;
    f4 = f5 / 2.0F - 10.0F;
    f5 = Float.MAX_VALUE;
    float f8 = Float.MAX_VALUE;
    if (f1 != 0.0F)
      f5 = Math.abs(f3 / f1); 
    if (f2 != 0.0F)
      f8 = Math.abs(f4 / f2); 
    f3 = Math.min(f5, f8);
    return new Vector3f(f6 + f1 * f3, f7 + f2 * f3, 0.0F);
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
  
  public static final class a {
    public double x;
    
    public double y;
    
    public double z;
    
    public double w;
    
    public boolean visible;
    
    public final void set(double param1Double1, double param1Double2, double param1Double3, double param1Double4, boolean param1Boolean) {
      this.x = param1Double1;
      this.y = param1Double2;
      this.z = param1Double3;
      this.w = param1Double4;
      this.visible = param1Boolean;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\ProjectionUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */