package water.client;

import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_408;

public class ShaderManager extends class_408 {
  public ShaderManager(String paramString) {
    super(paramString, false);
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    double d1 = paramclass_11909.comp_4798();
    double d2 = paramclass_11909.comp_4799();
    int i;
    if ((i = paramclass_11909.method_74245()) == 0) {
      if (InfoRenderer.handleClick(d1, d2))
        return true; 
      if (FontRenderer.INSTANCE.onMouseClick(d1, d2, i))
        return true; 
    } 
    return super.method_25402(paramclass_11909, paramBoolean);
  }
  
  public boolean method_25403(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    if (FontRenderer.INSTANCE.isDragging()) {
      FontRenderer.INSTANCE.onMouseDrag(paramclass_11909.comp_4798(), paramclass_11909.comp_4799());
      return true;
    } 
    return super.method_25403(paramclass_11909, paramDouble1, paramDouble2);
  }
  
  public boolean method_25406(class_11909 paramclass_11909) {
    FontRenderer.INSTANCE.onMouseRelease();
    return super.method_25406(paramclass_11909);
  }
  
  public void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    super.method_25394(paramclass_332, paramInt1, paramInt2, paramFloat);
    FontRenderer.INSTANCE.render(paramclass_332, paramInt1, paramInt2);
  }
  
  public static String a() {
    return "T";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ShaderManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */