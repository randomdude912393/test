package water.client;

public final class IntegrityCheck {
  private static final int[] a = new int[] { 
      104, 126, 107, 122, 109, 96, 124, 115, 118, 122, 
      113, 107, 96, 13, 15, 13, 10, 96, 105, 14, 
      123 };
  
  public static boolean a() {
    return true;
  }
  
  private static String b() {
    try {
      StringBuilder stringBuilder;
      (stringBuilder = new StringBuilder()).append((String)Class.forName("com.water.gui.ClickGUI").getDeclaredMethod("_c35bbdbeb99", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.f").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.g").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.h").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.i").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.k").getDeclaredMethod("b", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.j").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.l").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.r").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.p").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.o").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.q").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.t").getDeclaredMethod("c", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.w").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.v").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.S").getDeclaredMethod("c", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.V").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.an").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.ac").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.as").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      stringBuilder.append((String)Class.forName("w.aw").getDeclaredMethod("a", new Class[0]).invoke(null, new Object[0]));
      return stringBuilder.toString();
    } catch (Throwable throwable) {
      return null;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\IntegrityCheck.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */