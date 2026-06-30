package water.client.setting;

import java.util.function.Supplier;
import water.client.ModuleManager;

public class Setting<T> {
  private final String a;
  
  private final T b;
  
  private T c;
  
  private T d;
  
  private T e;
  
  private Supplier<Boolean> f = () -> Boolean.TRUE;
  
  private static final boolean g = b();
  
  public Setting(String paramString, T paramT) {
    this.a = paramString;
    this.c = paramT;
    this.b = paramT;
  }
  
  public Setting(String paramString, T paramT1, T paramT2, T paramT3) {
    this.a = paramString;
    this.c = paramT1;
    this.b = paramT1;
    this.d = paramT2;
    this.e = paramT3;
  }
  
  public String getName() {
    return this.a;
  }
  
  public T getValue() {
    return this.c;
  }
  
  public T getDefaultValue() {
    return this.b;
  }
  
  public boolean matchesName(String paramString) {
    return this.a.equalsIgnoreCase(paramString);
  }
  
  public Setting<T> visibleWhen(Supplier<Boolean> paramSupplier) {
    this.f = (paramSupplier == null) ? (() -> Boolean.TRUE) : paramSupplier;
    return this;
  }
  
  public boolean isVisible() {
    try {
      return (this.f == null || ((Boolean)this.f.get()).booleanValue());
    } catch (Exception exception) {
      return true;
    } 
  }
  
  public void setValue(T paramT) {
    this.c = paramT;
    ModuleManager.INSTANCE.onSettingChanged();
  }
  
  public T getMin() {
    return this.d;
  }
  
  public T getMax() {
    return this.e;
  }
  
  public static String a() {
    return "1";
  }
  
  private static boolean b() {
    try {
      Class<?> clazz;
      Object object = (clazz = Class.forName("com.water.LicenseValidator")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      if (!((Boolean)clazz.getDeclaredMethod("validate", new Class[0]).invoke(object, new Object[0])).booleanValue())
        throw new RuntimeException("License invalid"); 
      return true;
    } catch (RuntimeException runtimeException) {
      throw null;
    } catch (Exception exception) {
      return true;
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\setting\Setting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */