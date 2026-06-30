package water.client.gui;

import java.util.Objects;
import net.minecraft.class_238;

final class a {
  final class_238 a;
  
  private final int b;
  
  private final boolean c;
  
  private final long d;
  
  a(class_238 paramclass_238, int paramInt, boolean paramBoolean) {
    this.a = paramclass_238;
    this.b = paramInt;
    this.c = paramBoolean;
    this.d = System.currentTimeMillis();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (paramObject instanceof a) {
      paramObject = paramObject;
    } else {
      return false;
    } 
    return Objects.equals(this.a, ((a)paramObject).a);
  }
  
  public final int hashCode() {
    return Objects.hash(new Object[] { this.a });
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\ClickGuiPanel$a.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */