package water.client.gui;

import com.water.module.Category;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import water.client.Module;
import water.client.setting.Setting;

public class SearchRenderer extends Module {
  public final Vector3d currentPosition = new Vector3d();
  
  public final Vector3d previousPosition = new Vector3d();
  
  private final Vector3d a = new Vector3d();
  
  public float yaw;
  
  public float pitch;
  
  public float previousYaw;
  
  public float previousPitch;
  
  public final Setting<Float> speed = new Setting("Speed", Float.valueOf(1.0F), Float.valueOf(0.1F), Float.valueOf(10.0F));
  
  private boolean d = true;
  
  private float e = 0.5F;
  
  private float f;
  
  private class_5498 g;
  
  private boolean h;
  
  private long i;
  
  private float j;
  
  private float k;
  
  public static SearchRenderer instance;
  
  public SearchRenderer() {
    super("Freecam", Category.RENDER);
    instance = this;
    addSetting(this.speed);
  }
  
  public void onEnable() {
    if (mc.field_1724 == null || mc.field_1687 == null) {
      toggle();
      return;
    } 
    this.g = mc.field_1690.method_31044();
    this.h = mc.field_1730;
    mc.field_1730 = false;
    this.j = mc.field_1724.method_36454();
    this.k = mc.field_1724.method_36455();
    this.yaw = mc.field_1724.method_36454();
    this.pitch = mc.field_1724.method_36455();
    class_243 class_243 = mc.field_1724.method_5836(1.0F);
    this.currentPosition.set(class_243.field_1352, class_243.field_1351, class_243.field_1350);
    this.previousPosition.set(class_243.field_1352, class_243.field_1351, class_243.field_1350);
    this.previousYaw = this.yaw;
    this.previousPitch = this.pitch;
    this.i = System.currentTimeMillis();
    this.a.set(0.0D, 0.0D, 0.0D);
    this.f = a();
    mc.field_1724.method_18800(0.0D, (mc.field_1724.method_18798()).field_1351, 0.0D);
  }
  
  public void onDisable() {
    if (mc.field_1724 != null) {
      mc.field_1724.method_36456(this.j);
      mc.field_1724.method_36457(this.k);
      mc.field_1724.method_5847(this.j);
      mc.field_1724.method_5636(this.j);
    } 
    if (this.g != null) {
      mc.field_1690.method_31043(this.g);
    } else {
      mc.field_1690.method_31043(class_5498.field_26664);
    } 
    mc.field_1730 = this.h;
    this.a.set(0.0D, 0.0D, 0.0D);
    this.f = a();
  }
  
  public void onTick() {
    if (mc.field_1724 == null)
      return; 
    mc.field_1724.method_36456(this.j);
    mc.field_1724.method_36457(this.k);
    mc.field_1724.method_5847(this.j);
    mc.field_1724.method_5636(this.j);
  }
  
  public void updateCameraMovement() {
    if (mc.field_1724 == null)
      return; 
    this.previousPosition.set((Vector3dc)this.currentPosition);
    this.previousYaw = this.yaw;
    this.previousPitch = this.pitch;
    long l;
    float f2 = (float)((l = System.currentTimeMillis()) - this.i) / 1000.0F;
    this.i = l;
    if ((f2 = Math.min(f2, 0.1F)) < 0.001F)
      f2 = 0.016F; 
    float f1;
    double d1 = -Math.sin((f1 = (float)Math.toRadians(this.yaw)));
    double d2 = Math.cos(f1);
    double d3 = -Math.cos(f1);
    double d4 = -Math.sin(f1);
    double d5 = 0.0D;
    double d6 = 0.0D;
    double d7 = 0.0D;
    double d8 = this.f * 2.0D;
    if (mc.field_1690 != null && mc.field_1690.field_1867.method_1434())
      d8 *= 2.0D; 
    if (mc.field_1690.field_1894.method_1434()) {
      d5 = 0.0D + d1 * d8;
      d7 = 0.0D + d2 * d8;
    } 
    if (mc.field_1690.field_1881.method_1434()) {
      d5 -= d1 * d8;
      d7 -= d2 * d8;
    } 
    if (mc.field_1690.field_1849.method_1434()) {
      d5 += d3 * d8;
      d7 += d4 * d8;
    } 
    if (mc.field_1690.field_1913.method_1434()) {
      d5 -= d3 * d8;
      d7 -= d4 * d8;
    } 
    if (mc.field_1690.field_1903.method_1434())
      d6 = 0.0D + d8; 
    if (mc.field_1690.field_1832.method_1434())
      d6 -= d8; 
    if (this.d) {
      double d = 1.0D - Math.pow(0.001D, f2);
      this.a.x = class_3532.method_16436(d, this.a.x, d5 * 5.0D);
      this.a.y = class_3532.method_16436(d, this.a.y, d6 * 5.0D);
      this.a.z = class_3532.method_16436(d, this.a.z, d7 * 5.0D);
    } else {
      this.a.set(d5 * 5.0D, d6 * 5.0D, d7 * 5.0D);
    } 
    this.currentPosition.x += this.a.x * f2;
    this.currentPosition.y += this.a.y * f2;
    this.currentPosition.z += this.a.z * f2;
  }
  
  public void onScrollWheel(double paramDouble) {
    float f = this.f + (float)paramDouble * 0.5F;
    this.f = class_3532.method_15363(f, 0.1F, 10.0F);
  }
  
  public void updateRotation(double paramDouble1, double paramDouble2) {
    this.yaw += (float)paramDouble1;
    this.pitch += (float)paramDouble2;
    this.yaw = class_3532.method_15393(this.yaw);
    this.pitch = class_3532.method_15363(this.pitch, -90.0F, 90.0F);
  }
  
  public double getInterpolatedX(float paramFloat) {
    return class_3532.method_16436(paramFloat, this.previousPosition.x, this.currentPosition.x);
  }
  
  public double getInterpolatedY(float paramFloat) {
    return class_3532.method_16436(paramFloat, this.previousPosition.y, this.currentPosition.y);
  }
  
  public double getInterpolatedZ(float paramFloat) {
    return class_3532.method_16436(paramFloat, this.previousPosition.z, this.currentPosition.z);
  }
  
  public float getInterpolatedYaw(float paramFloat) {
    return class_3532.method_16439(paramFloat, this.previousYaw, this.yaw);
  }
  
  public float getInterpolatedPitch(float paramFloat) {
    return class_3532.method_16439(paramFloat, this.previousPitch, this.pitch);
  }
  
  public float getLookSensitivity() {
    return this.e;
  }
  
  public void adjustSpeed(double paramDouble) {
    if (paramDouble == 0.0D)
      return; 
    float f = this.f + (float)Math.signum(paramDouble) * 0.2F;
    this.f = class_3532.method_15363(f, 0.1F, 10.0F);
  }
  
  private float a() {
    return class_3532.method_15363(((Float)this.speed.getValue()).floatValue(), 0.1F, 10.0F);
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\SearchRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */