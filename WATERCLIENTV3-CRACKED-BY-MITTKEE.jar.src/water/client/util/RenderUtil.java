package water.client.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import water.client.module.NameProtect;

public final class RenderUtil {
  public static String replace(String paramString) {
    if (paramString == null || !a())
      return paramString; 
    String str1 = b();
    String str2 = c();
    return (str1 == null || str2 == null || str1.isBlank() || str1.equals(str2)) ? paramString : (paramString.contains(str1) ? paramString.replace(str1, str2) : paramString);
  }
  
  public static class_5348 replace(class_5348 paramclass_5348) {
    if (paramclass_5348 == null || !a())
      return paramclass_5348; 
    class_5348 class_53481 = paramclass_5348;
    ArrayList<a> arrayList1 = new ArrayList();
    class_53481.method_27658((paramclass_2583, paramString) -> {
          class_2583 class_25831 = paramclass_2583;
          String str = paramString;
          paramList = paramList;
          if (str != null && !str.isEmpty())
            for (int i = 0; i < str.length(); i += Character.charCount(j)) {
              int j = str.codePointAt(i);
              paramList.add(new a(new String(Character.toChars(j)), class_25831));
            }  
          return Optional.empty();
        }class_2583.field_24360);
    List<a> list;
    if ((list = a(arrayList1)) == null)
      return paramclass_5348; 
    if (list.isEmpty())
      return class_5348.field_25310; 
    ArrayList<class_5348> arrayList = new ArrayList(list.size());
    for (a a : list)
      arrayList.add(class_5348.method_29431(a.text(), a.style())); 
    return class_5348.method_29432(arrayList);
  }
  
  public static class_5481 replace(class_5481 paramclass_5481) {
    if (paramclass_5481 == null || !a())
      return paramclass_5481; 
    class_5481 class_54811 = paramclass_5481;
    ArrayList<a> arrayList1 = new ArrayList();
    class_54811.accept((paramInt1, paramclass_2583, paramInt2) -> {
          paramList.add(new a(new String(Character.toChars(paramInt2)), paramclass_2583));
          return true;
        });
    List<a> list;
    if ((list = a(arrayList1)) == null)
      return paramclass_5481; 
    if (list.isEmpty())
      return class_5481.method_34905(); 
    ArrayList<class_5481> arrayList = new ArrayList(list.size());
    for (a a : list)
      arrayList.add(class_5481.method_30747(a.text(), a.style())); 
    return class_5481.method_30749(arrayList);
  }
  
  private static boolean a() {
    return (NameProtect.instance != null && NameProtect.instance.isEnabled() && b() != null && !b().isBlank());
  }
  
  private static String b() {
    class_310 class_310;
    return ((class_310 = class_310.method_1551()) == null || class_310.method_1548() == null) ? null : class_310.method_1548().method_1676();
  }
  
  private static String c() {
    return (NameProtect.instance == null) ? null : NameProtect.instance.getFakeName();
  }
  
  private static List<a> a(List<a> paramList) {
    String str1 = b();
    String str2 = c();
    if (str1 == null || str2 == null || str1.isBlank() || str1.equals(str2))
      return null; 
    StringBuilder stringBuilder = new StringBuilder();
    ArrayList<Integer> arrayList = new ArrayList(paramList.size());
    for (a a : paramList) {
      arrayList.add(Integer.valueOf(stringBuilder.length()));
      stringBuilder.append(a.text());
    } 
    String str3;
    if (!(str3 = stringBuilder.toString()).contains(str1))
      return null; 
    ArrayList<a> arrayList1 = new ArrayList();
    byte b = 0;
    int i = 0;
    while ((i = str3.indexOf(str1, i)) >= 0) {
      while (b < paramList.size() && ((Integer)arrayList.get(b)).intValue() < i)
        arrayList1.add(paramList.get(b++)); 
      class_2583 class_2583 = (b < paramList.size()) ? ((a)paramList.get(b)).style() : class_2583.field_24360;
      arrayList1.add(new a(str2, class_2583));
      i += str1.length();
      while (b < paramList.size() && ((Integer)arrayList.get(b)).intValue() < i)
        b++; 
    } 
    while (b < paramList.size())
      arrayList1.add(paramList.get(b++)); 
    return b(arrayList1);
  }
  
  private static List<a> b(List<a> paramList) {
    if (paramList.isEmpty())
      return paramList; 
    ArrayList<a> arrayList = new ArrayList(paramList.size());
    a a = paramList.getFirst();
    for (byte b = 1; b < paramList.size(); b++) {
      a a1 = paramList.get(b);
      if (Objects.equals(a.style(), a1.style())) {
        a = new a(a.text() + a.text(), a.style());
      } else {
        arrayList.add(a);
        a = a1;
      } 
    } 
    arrayList.add(a);
    return arrayList;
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
  
  private static final class a extends Record {
    private final String a;
    
    private final class_2583 b;
    
    a(String param1String, class_2583 param1class_2583) {
      param1class_2583 = (param1class_2583 == null) ? class_2583.field_24360 : param1class_2583;
      this.a = param1String;
      this.b = param1class_2583;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/util/RenderUtil$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/util/RenderUtil$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/util/RenderUtil$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final String text() {
      return this.a;
    }
    
    public final class_2583 style() {
      return this.b;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\RenderUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */