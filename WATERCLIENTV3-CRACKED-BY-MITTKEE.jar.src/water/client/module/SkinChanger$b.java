package water.client.module;

import java.util.UUID;
import net.minecraft.class_7920;

final class b extends Record {
  private final String a;
  
  private final UUID b;
  
  private final String c;
  
  private final class_7920 d;
  
  b(String paramString1, UUID paramUUID, String paramString2, class_7920 paramclass_7920) {
    this.a = paramString1;
    this.b = paramUUID;
    this.c = paramString2;
    this.d = paramclass_7920;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lwater/client/module/SkinChanger$b;)Ljava/lang/String;
    //   6: areturn
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lwater/client/module/SkinChanger$b;)I
    //   6: ireturn
  }
  
  public final boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lwater/client/module/SkinChanger$b;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public final String playerName() {
    return this.a;
  }
  
  public final UUID uuid() {
    return this.b;
  }
  
  public final String textureUrl() {
    return this.c;
  }
  
  public final class_7920 skinType() {
    return this.d;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SkinChanger$b.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */