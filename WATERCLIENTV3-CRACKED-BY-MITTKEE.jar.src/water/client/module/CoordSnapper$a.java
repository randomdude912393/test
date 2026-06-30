package water.client.module;

final class a extends Record {
  private final String a;
  
  private final String b;
  
  private final int c;
  
  private final int d;
  
  private final int e;
  
  private final String f;
  
  private final String g;
  
  private final String h;
  
  a(String paramString1, String paramString2, int paramInt1, int paramInt2, int paramInt3, String paramString3, String paramString4, String paramString5) {
    this.a = paramString1;
    this.b = paramString2;
    this.c = paramInt1;
    this.d = paramInt2;
    this.e = paramInt3;
    this.f = paramString3;
    this.g = paramString4;
    this.h = paramString5;
  }
  
  final String a() {
    return "X: " + this.c + " Y: " + this.d + " Z: " + this.e;
  }
  
  final String b() {
    return "" + this.c + ", " + this.c + ", " + this.d;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lwater/client/module/CoordSnapper$a;)Ljava/lang/String;
    //   6: areturn
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lwater/client/module/CoordSnapper$a;)I
    //   6: ireturn
  }
  
  public final boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lwater/client/module/CoordSnapper$a;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public final String webhook() {
    return this.a;
  }
  
  public final String playerName() {
    return this.b;
  }
  
  public final int x() {
    return this.c;
  }
  
  public final int y() {
    return this.d;
  }
  
  public final int z() {
    return this.e;
  }
  
  public final String serverIp() {
    return this.f;
  }
  
  public final String time() {
    return this.g;
  }
  
  public final String skinRenderUrl() {
    return this.h;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\CoordSnapper$a.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */