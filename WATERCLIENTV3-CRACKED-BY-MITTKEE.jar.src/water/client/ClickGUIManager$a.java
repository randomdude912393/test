package water.client;

import net.minecraft.class_1799;

final class a {
  final String a;
  
  final String b;
  
  final class_1799 c;
  
  private final int e;
  
  final long d;
  
  a(String paramString1, String paramString2, class_1799 paramclass_1799, int paramInt, long paramLong) {
    this.a = paramString1;
    this.b = paramString2;
    this.c = paramclass_1799;
    this.e = paramInt | 0xFF000000;
    this.d = paramLong;
  }
  
  static float a(float paramFloat) {
    paramFloat = 1.0F - Math.max(0.0F, Math.min(1.0F, paramFloat));
    return 1.0F - paramFloat * paramFloat * paramFloat;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ClickGUIManager$a.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */