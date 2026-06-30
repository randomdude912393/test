package water.client.util;

import java.awt.Color;
import net.minecraft.class_12249;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_9799;
import net.minecraft.class_9974;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public final class b {
  private final class_4587 a;
  
  private final class_9799 b;
  
  private final class_4597.class_4598 c;
  
  private boolean d;
  
  private boolean e;
  
  b(class_4587 paramclass_4587) {
    this.a = paramclass_4587;
    this.b = new class_9799(2097152);
    this.c = class_4597.method_22991(this.b);
  }
  
  public final void renderFilledBox(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, Color paramColor) {
    class_4588 class_4588 = this.c.method_73477(class_12249.method_76019());
    int i = paramColor.getAlpha() << 24 | paramColor.getRed() << 16 | paramColor.getGreen() << 8 | paramColor.getBlue();
    class_4587.class_4665 class_4665 = this.a.method_23760();
    float f1 = (float)paramDouble1;
    float f2 = (float)paramDouble2;
    float f3 = (float)paramDouble3;
    float f4 = (float)paramDouble4;
    float f5 = (float)paramDouble5;
    float f6 = (float)paramDouble6;
    class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f1, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f1, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f3).method_39415(i);
    class_4588.method_56824(class_4665, f4, f5, f6).method_39415(i);
    class_4588.method_56824(class_4665, f4, f2, f6).method_39415(i);
    this.d = true;
  }
  
  public final void renderOutlineBox(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, Color paramColor) {
    class_4588 class_4588 = this.c.method_73477(class_12249.method_76015());
    int i = paramColor.getAlpha() << 24 | paramColor.getRed() << 16 | paramColor.getGreen() << 8 | paramColor.getBlue();
    class_9974.method_62296(this.a, class_4588, class_259.method_1081(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6), 0.0D, 0.0D, 0.0D, i, 2.0F);
    this.d = true;
  }
  
  public final void renderLine(Color paramColor, class_243 paramclass_2431, class_243 paramclass_2432, float paramFloat) {
    class_4588 class_4588 = this.c.method_73477(class_12249.method_76015());
    int i = paramColor.getAlpha() << 24 | paramColor.getRed() << 16 | paramColor.getGreen() << 8 | paramColor.getBlue();
    class_4587.class_4665 class_4665 = this.a.method_23760();
    Vector3f vector3f = (new Vector3f((float)(paramclass_2432.field_1352 - paramclass_2431.field_1352), (float)(paramclass_2432.field_1351 - paramclass_2431.field_1351), (float)(paramclass_2432.field_1350 - paramclass_2431.field_1350))).normalize();
    paramFloat = Math.max(1.0F, paramFloat);
    class_4588.method_56824(class_4665, (float)paramclass_2431.field_1352, (float)paramclass_2431.field_1351, (float)paramclass_2431.field_1350).method_39415(i).method_61959(class_4665, vector3f).method_75298(paramFloat);
    class_4588.method_56824(class_4665, (float)paramclass_2432.field_1352, (float)paramclass_2432.field_1351, (float)paramclass_2432.field_1350).method_39415(i).method_61959(class_4665, vector3f).method_75298(paramFloat);
    this.d = true;
  }
  
  public final void flush() {
    if (this.e)
      return; 
    try {
      if (this.d) {
        GL11.glDisable(2929);
        this.c.method_22993();
        GL11.glEnable(2929);
        this.d = false;
      } 
      return;
    } finally {
      this.b.close();
      this.e = true;
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\ShaderUtil$b.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */