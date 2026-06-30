package water.client.module;

import net.minecraft.class_1657;

final class a extends Record {
  private final boolean a;
  
  private final boolean b;
  
  private final class_1657 c;
  
  private final double d;
  
  a(boolean paramBoolean1, boolean paramBoolean2, class_1657 paramclass_1657, double paramDouble) {
    this.a = paramBoolean1;
    this.b = paramBoolean2;
    this.c = paramclass_1657;
    this.d = paramDouble;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lwater/client/module/SpawnerProtect$a;)Ljava/lang/String;
    //   6: areturn
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lwater/client/module/SpawnerProtect$a;)I
    //   6: ireturn
  }
  
  public final boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lwater/client/module/SpawnerProtect$a;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public final boolean hasAnyEnemy() {
    return this.a;
  }
  
  public final boolean hasCriticalThreat() {
    return this.b;
  }
  
  public final class_1657 threat() {
    return this.c;
  }
  
  public final double distance() {
    return this.d;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SpawnerProtect$a.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */