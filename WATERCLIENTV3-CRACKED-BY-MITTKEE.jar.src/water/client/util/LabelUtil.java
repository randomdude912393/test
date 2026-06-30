package water.client.util;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.class_10017;
import net.minecraft.class_1799;
import net.minecraft.class_2561;

public final class LabelUtil {
  private static final Set<class_10017> a = Collections.newSetFromMap(new WeakHashMap<>());
  
  public static void clear(class_10017 paramclass_10017) {
    a.remove(paramclass_10017);
  }
  
  public static void mark(class_10017 paramclass_10017) {
    a.add(paramclass_10017);
  }
  
  public static boolean hasEntry(class_10017 paramclass_10017) {
    return a.contains(paramclass_10017);
  }
  
  public static boolean isOutlinedLabel(class_2561 paramclass_2561) {
    return false;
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
  
  public static final class a extends Record {
    private final class_1799 a;
    
    public a(class_1799 param1class_1799) {
      this.a = param1class_1799;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/util/LabelUtil$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/util/LabelUtil$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/util/LabelUtil$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final class_1799 stack() {
      return this.a;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\LabelUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */