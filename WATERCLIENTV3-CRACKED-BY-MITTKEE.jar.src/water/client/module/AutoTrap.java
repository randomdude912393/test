package water.client.module;

import com.water.module.Category;
import water.client.Module;
import water.client.setting.Setting;

public final class AutoTrap extends Module {
  public static AutoTrap INSTANCE;
  
  public final Setting<Float> amount = new Setting("Stretch", Float.valueOf(1.2F), Float.valueOf(1.0F), Float.valueOf(2.0F));
  
  public AutoTrap() {
    super("Stretch", Category.RENDER);
    addSetting(this.amount);
    INSTANCE = this;
  }
  
  public final float getFactor() {
    return ((Float)this.amount.getValue()).floatValue();
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\AutoTrap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */