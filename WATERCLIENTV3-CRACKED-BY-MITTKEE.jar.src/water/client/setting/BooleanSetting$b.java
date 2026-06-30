package water.client.setting;

import java.util.List;
import net.minecraft.class_2561;

final class b extends Record {
  private final class_2561 a;
  
  private final List<BooleanSetting.c> b;
  
  private final String c;
  
  b(class_2561 paramclass_2561, List<BooleanSetting.c> paramList, String paramString) {
    this.a = paramclass_2561;
    this.b = paramList;
    this.c = paramString;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lwater/client/setting/BooleanSetting$b;)Ljava/lang/String;
    //   6: areturn
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lwater/client/setting/BooleanSetting$b;)I
    //   6: ireturn
  }
  
  public final boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lwater/client/setting/BooleanSetting$b;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public final class_2561 title() {
    return this.a;
  }
  
  public final List<BooleanSetting.c> lines() {
    return this.b;
  }
  
  public final String signature() {
    return this.c;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\setting\BooleanSetting$b.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */