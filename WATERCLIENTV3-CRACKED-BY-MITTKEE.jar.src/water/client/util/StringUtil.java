package water.client.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import water.client.module.FakeRoles;

public final class StringUtil {
  public static String replace(String paramString) {
    return (paramString != null && FakeRoles.isActive()) ? (((str1 = a()) == null || str1.isBlank()) ? paramString : (!paramString.contains(str1) ? paramString : (((str2 = FakeRoles.getPrefixedNameString()) != null && !str2.equals(str1)) ? paramString.replace(str1, str2) : paramString))) : paramString;
  }
  
  public static class_5481 replace(class_5481 paramclass_5481) {
    ArrayList<class_5481> arrayList;
    if (paramclass_5481 != null && FakeRoles.isActive()) {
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
      arrayList = new ArrayList(list.size());
      for (a a : list)
        arrayList.add(class_5481.method_30747(a.text(), a.style())); 
      return class_5481.method_30749(arrayList);
    } 
    return (class_5481)arrayList;
  }
  
  public static class_5348 replace(class_5348 paramclass_5348) {
    ArrayList<class_5348> arrayList;
    if (paramclass_5348 != null && FakeRoles.isActive()) {
      class_5348 class_53481 = paramclass_5348;
      ArrayList<a> arrayList1 = new ArrayList();
      class_53481.method_27658((paramclass_2583, paramString) -> {
            for (int i = 0; i < paramString.length(); i += Character.charCount(j)) {
              int j = paramString.codePointAt(i);
              paramList.add(new a(new String(Character.toChars(j)), paramclass_2583));
            } 
            return Optional.empty();
          }class_2583.field_24360);
      List<a> list;
      if ((list = a(arrayList1)) == null)
        return paramclass_5348; 
      if (list.isEmpty())
        return class_5348.field_25310; 
      arrayList = new ArrayList(list.size());
      for (a a : list)
        arrayList.add(class_5348.method_29431(a.text(), a.style())); 
      return class_5348.method_29432(arrayList);
    } 
    return (class_5348)arrayList;
  }
  
  private static String a() {
    class_310 class_310;
    return ((class_310 = class_310.method_1551()) != null && class_310.method_1548() != null) ? class_310.method_1548().method_1676() : null;
  }
  
  private static List<a> a(List<a> paramList) {
    String str;
    if ((str = a()) != null && !str.isBlank()) {
      String str1;
      if ((str1 = FakeRoles.getRolePrefixString()) == null)
        return null; 
      StringBuilder stringBuilder = new StringBuilder();
      ArrayList<Integer> arrayList1 = new ArrayList(paramList.size());
      for (a a : paramList) {
        arrayList1.add(Integer.valueOf(stringBuilder.length()));
        stringBuilder.append(a.text());
      } 
      String str2;
      if (!(str2 = stringBuilder.toString()).contains(str))
        return null; 
      class_2583 class_2583 = FakeRoles.getRoleNameStyle();
      ArrayList<a> arrayList = new ArrayList();
      byte b = 0;
      int i;
      for (i = 0; (i = str2.indexOf(str, i)) >= 0; i = j) {
        while (b < paramList.size() && ((Integer)arrayList1.get(b)).intValue() < i)
          arrayList.add(paramList.get(b++)); 
        int j;
        for (j = 0; j < str1.length(); j += Character.charCount(k)) {
          int k = str1.codePointAt(j);
          arrayList.add(new a(new String(Character.toChars(k)), FakeRoles.getRolePrefixStyleForChar(k)));
        } 
        for (j = 0; j < str.length(); j += Character.charCount(k)) {
          int k = str.codePointAt(j);
          arrayList.add(new a(new String(Character.toChars(k)), class_2583));
        } 
        j = i + str.length();
        while (b < paramList.size() && ((Integer)arrayList1.get(b)).intValue() < j)
          b++; 
      } 
      while (b < paramList.size())
        arrayList.add(paramList.get(b++)); 
      return b(arrayList);
    } 
    return null;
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
      //   1: <illegal opcode> toString : (Lwater/client/util/StringUtil$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/util/StringUtil$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/util/StringUtil$a;Ljava/lang/Object;)Z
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\StringUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */