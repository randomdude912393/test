package water.client.setting;

final class a extends Record {
  private final String a;
  
  private final String b;
  
  private final String c;
  
  private final String d;
  
  private final String e;
  
  a(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5) {
    this.a = paramString1;
    this.b = paramString2;
    this.c = paramString3;
    this.d = paramString4;
    this.e = paramString5;
  }
  
  final String a() {
    return this.a + "|" + this.a + "|" + this.b + "|" + this.c + "|" + this.d;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lwater/client/setting/BooleanSetting$a;)Ljava/lang/String;
    //   6: areturn
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lwater/client/setting/BooleanSetting$a;)I
    //   6: ireturn
  }
  
  public final boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lwater/client/setting/BooleanSetting$a;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public final String money() {
    return this.a;
  }
  
  public final String shards() {
    return this.b;
  }
  
  public final String kills() {
    return this.c;
  }
  
  public final String deaths() {
    return this.d;
  }
  
  public final String playtime() {
    return this.e;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\setting\BooleanSetting$a.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */