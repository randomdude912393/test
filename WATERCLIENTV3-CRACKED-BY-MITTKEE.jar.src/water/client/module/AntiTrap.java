package water.client.module;

import com.water.module.Category;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import water.client.Module;
import water.client.setting.Setting;

public final class AntiTrap extends Module {
  private final Setting<Boolean> a = new Setting("Armor Stands", Boolean.TRUE);
  
  private final Setting<Boolean> d = new Setting("Minecarts", Boolean.TRUE);
  
  private final Setting<Boolean> e = new Setting("Chest Minecarts", Boolean.TRUE);
  
  private final Setting<Boolean> f = new Setting("Hopper Minecarts", Boolean.TRUE);
  
  public AntiTrap() {
    super("AntiTrap", Category.DONUT);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public final void onEnable() {
    a();
  }
  
  public final void onTick() {
    a();
  }
  
  private void a() {
    if (mc.field_1687 == null)
      return; 
    ArrayList arrayList = new ArrayList();
    mc.field_1687.method_18112().forEach(paramclass_1297 -> {
          // Byte code:
          //   0: aload_2
          //   1: ifnull -> 153
          //   4: aload_0
          //   5: aload_2
          //   6: invokevirtual method_5864 : ()Lnet/minecraft/class_1299;
          //   9: astore #4
          //   11: astore_3
          //   12: aload #4
          //   14: ifnull -> 141
          //   17: aload_3
          //   18: getfield a : Lwater/client/setting/Setting;
          //   21: invokevirtual getValue : ()Ljava/lang/Object;
          //   24: checkcast java/lang/Boolean
          //   27: invokevirtual booleanValue : ()Z
          //   30: ifeq -> 48
          //   33: aload #4
          //   35: getstatic net/minecraft/class_1299.field_6131 : Lnet/minecraft/class_1299;
          //   38: invokevirtual equals : (Ljava/lang/Object;)Z
          //   41: ifeq -> 48
          //   44: iconst_1
          //   45: goto -> 142
          //   48: aload_3
          //   49: getfield d : Lwater/client/setting/Setting;
          //   52: invokevirtual getValue : ()Ljava/lang/Object;
          //   55: checkcast java/lang/Boolean
          //   58: invokevirtual booleanValue : ()Z
          //   61: ifeq -> 79
          //   64: aload #4
          //   66: getstatic net/minecraft/class_1299.field_6096 : Lnet/minecraft/class_1299;
          //   69: invokevirtual equals : (Ljava/lang/Object;)Z
          //   72: ifeq -> 79
          //   75: iconst_1
          //   76: goto -> 142
          //   79: aload_3
          //   80: getfield e : Lwater/client/setting/Setting;
          //   83: invokevirtual getValue : ()Ljava/lang/Object;
          //   86: checkcast java/lang/Boolean
          //   89: invokevirtual booleanValue : ()Z
          //   92: ifeq -> 110
          //   95: aload #4
          //   97: getstatic net/minecraft/class_1299.field_6126 : Lnet/minecraft/class_1299;
          //   100: invokevirtual equals : (Ljava/lang/Object;)Z
          //   103: ifeq -> 110
          //   106: iconst_1
          //   107: goto -> 142
          //   110: aload_3
          //   111: getfield f : Lwater/client/setting/Setting;
          //   114: invokevirtual getValue : ()Ljava/lang/Object;
          //   117: checkcast java/lang/Boolean
          //   120: invokevirtual booleanValue : ()Z
          //   123: ifeq -> 141
          //   126: aload #4
          //   128: getstatic net/minecraft/class_1299.field_6058 : Lnet/minecraft/class_1299;
          //   131: invokevirtual equals : (Ljava/lang/Object;)Z
          //   134: ifeq -> 141
          //   137: iconst_1
          //   138: goto -> 142
          //   141: iconst_0
          //   142: ifeq -> 153
          //   145: aload_1
          //   146: aload_2
          //   147: invokeinterface add : (Ljava/lang/Object;)Z
          //   152: pop
          //   153: return
        });
    arrayList.forEach(paramclass_1297 -> {
          if (!paramclass_1297.method_31481())
            paramclass_1297.method_5650(class_1297.class_5529.field_26999); 
        });
  }
  
  private static String a(int[] paramArrayOfint) {
    StringBuilder stringBuilder = new StringBuilder();
    int i = paramArrayOfint.length;
    for (byte b = 0; b < i; b++) {
      int j = paramArrayOfint[b];
      stringBuilder.append((char)(j ^ 0x6E));
    } 
    return stringBuilder.toString();
  }
  
  static {
    try {
      try {
        Class<?> clazz;
        Object object = (clazz = Class.forName("com.water.LicenseValidator")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        if (!((Boolean)clazz.getDeclaredMethod("validate", new Class[0]).invoke(object, new Object[0])).booleanValue())
          throw new RuntimeException(); 
        return;
      } catch (RuntimeException runtimeException) {
        throw null;
      } catch (Exception exception) {
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw new ExceptionInInitializerError(runtimeException);
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\AntiTrap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */