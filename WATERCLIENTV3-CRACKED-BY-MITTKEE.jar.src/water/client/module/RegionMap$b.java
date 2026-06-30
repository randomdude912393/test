package water.client.module;

final class b extends Record {
  private final int a;
  
  private final int b;
  
  private final int c;
  
  private final int d;
  
  b(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this.a = paramInt1;
    this.b = paramInt2;
    this.c = paramInt3;
    this.d = paramInt4;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lwater/client/module/RegionMap$b;)Ljava/lang/String;
    //   6: areturn
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lwater/client/module/RegionMap$b;)I
    //   6: ireturn
  }
  
  public final boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lwater/client/module/RegionMap$b;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public final int regionId() {
    return this.a;
  }
  
  public final int regionType() {
    return this.b;
  }
  
  public final int gridRow() {
    return this.c;
  }
  
  public final int gridCol() {
    return this.d;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\RegionMap$b.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */