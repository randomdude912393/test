package water.client.util;

import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_9799;
import org.lwjgl.opengl.GL11;

final class a {
  private final class_9799 d = new class_9799(524288);
  
  final class_4597.class_4598 a = class_4597.method_22991(this.d);
  
  class_4587 b;
  
  boolean c;
  
  final void a(class_4587 paramclass_4587) {
    this.b = paramclass_4587;
    this.c = false;
  }
  
  final void a() {
    if (!this.c)
      return; 
    GL11.glDisable(2929);
    this.a.method_22993();
    GL11.glEnable(2929);
    this.c = false;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\ShaderUtil$a.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */