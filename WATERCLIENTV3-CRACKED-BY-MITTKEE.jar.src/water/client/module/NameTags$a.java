package water.client.module;

import java.util.List;
import net.minecraft.class_2561;
import water.client.util.LabelUtil;

final class a extends Record {
  private final long d;
  
  final class_2561 a;
  
  private final int e;
  
  final NameTags.b b;
  
  final List<LabelUtil.a> c;
  
  private final int f;
  
  a(long paramLong, class_2561 paramclass_2561, int paramInt1, NameTags.b paramb, List<LabelUtil.a> paramList, int paramInt2) {
    this.d = paramLong;
    this.a = paramclass_2561;
    this.e = paramInt1;
    this.b = paramb;
    this.c = paramList;
    this.f = paramInt2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lwater/client/module/NameTags$a;)Ljava/lang/String;
    //   6: areturn
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lwater/client/module/NameTags$a;)I
    //   6: ireturn
  }
  
  public final boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lwater/client/module/NameTags$a;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public final long expiresAtMs() {
    return this.d;
  }
  
  public final class_2561 nameLabel() {
    return this.a;
  }
  
  public final int nameWidth() {
    return this.e;
  }
  
  public final NameTags.b healthData() {
    return this.b;
  }
  
  public final List<LabelUtil.a> items() {
    return this.c;
  }
  
  public final int itemRowWidth() {
    return this.f;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\NameTags$a.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */