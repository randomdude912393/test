package water.client.setting;

import java.util.Iterator;
import java.util.List;

public final class ModeSetting extends Setting<String> {
  private final List<String> a;
  
  private final List<String> b;
  
  public ModeSetting(String paramString1, String paramString2, String... paramVarArgs) {
    this(paramString1, paramString2, new String[0], paramVarArgs);
  }
  
  public ModeSetting(String paramString1, String paramString2, String[] paramArrayOfString1, String... paramVarArgs1) {
    super(paramString1, paramString2);
    if (paramVarArgs1 == null || paramVarArgs1.length == 0)
      throw new IllegalArgumentException("ModeSetting requires at least one mode"); 
    this.a = List.of(paramVarArgs1);
    this.b = (paramArrayOfString1 == null) ? List.<String>of() : List.<String>of(paramArrayOfString1);
    setValue(paramString2);
  }
  
  public final List<String> getModes() {
    return this.a;
  }
  
  public final void cycleNext() {
    setValue(a(1));
  }
  
  public final void cyclePrevious() {
    setValue(a(-1));
  }
  
  public final boolean is(String paramString) {
    return a(paramString).equalsIgnoreCase((String)getValue());
  }
  
  public final void setValue(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: dup
    //   2: aload_1
    //   3: astore_2
    //   4: astore_1
    //   5: aload_2
    //   6: invokestatic a : (Ljava/lang/String;)Ljava/lang/String;
    //   9: astore_2
    //   10: aload_1
    //   11: getfield a : Ljava/util/List;
    //   14: invokeinterface iterator : ()Ljava/util/Iterator;
    //   19: astore_3
    //   20: aload_3
    //   21: invokeinterface hasNext : ()Z
    //   26: ifeq -> 56
    //   29: aload_3
    //   30: invokeinterface next : ()Ljava/lang/Object;
    //   35: checkcast java/lang/String
    //   38: dup
    //   39: astore #4
    //   41: aload_2
    //   42: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   45: ifeq -> 53
    //   48: aload #4
    //   50: goto -> 68
    //   53: goto -> 20
    //   56: aload_1
    //   57: getfield a : Ljava/util/List;
    //   60: invokeinterface getFirst : ()Ljava/lang/Object;
    //   65: checkcast java/lang/String
    //   68: invokespecial setValue : (Ljava/lang/Object;)V
    //   71: return
  }
  
  public final boolean matchesName(String paramString) {
    if (super.matchesName(paramString))
      return true; 
    paramString = a(paramString);
    Iterator<String> iterator = this.b.iterator();
    while (iterator.hasNext()) {
      if (((String)iterator.next()).equalsIgnoreCase(paramString))
        return true; 
    } 
    return false;
  }
  
  private String a(int paramInt) {
    int i;
    if ((i = this.a.size()) == 0)
      return ""; 
    String str = (String)getValue();
    for (byte b = 0; b < i; b++) {
      if (((String)this.a.get(b)).equalsIgnoreCase(str)) {
        paramInt = Math.floorMod(b + paramInt, i);
        return this.a.get(paramInt);
      } 
    } 
    return this.a.getFirst();
  }
  
  private static String a(String paramString) {
    return (paramString == null) ? "" : paramString.trim();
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\setting\ModeSetting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */