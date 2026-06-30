package water.client.module;

import com.water.module.Category;
import java.awt.Color;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_4587;
import water.client.Module;
import water.client.setting.Setting;

public final class ChunkFinder extends Module {
  private static final Color a = new Color(0, 255, 0, 80);
  
  private static final Color d = new Color(0, 255, 0, 0);
  
  private final Setting<Boolean> e = new Setting("Radius Debug", Boolean.FALSE);
  
  private final Set<class_1923> f = ConcurrentHashMap.newKeySet();
  
  private final Map<class_1923, Integer> g = new ConcurrentHashMap<>();
  
  private int h;
  
  private int i;
  
  private class_1923 j = null;
  
  public ChunkFinder() {
    super("ChunkFinder", Category.DONUT);
    addSetting(this.e);
  }
  
  public final void onEnable() {
    a();
  }
  
  public final void onDisable() {
    a();
  }
  
  public final void onTick() {
    if (mc.field_1687 == null || mc.field_1724 == null)
      return; 
    this.i++;
    class_1923 class_19231 = mc.field_1724.method_31476();
    if (this.j != null) {
      int i = Math.abs(class_19231.field_9181 - this.j.field_9181);
      int j = Math.abs(class_19231.field_9180 - this.j.field_9180);
      if (i >= 39 || j >= 39) {
        this.j = null;
        this.f.clear();
        this.g.clear();
        this.h = 0;
      } else {
        return;
      } 
    } 
    for (byte b = 0; b < 8; b++) {
      int i = this.h % 25;
      this.h = (this.h + 1) % 25;
      int j = i % 5 - 2;
      i = i / 5 - 2;
      j = class_19231.field_9181 + j;
      i = class_19231.field_9180 + i;
      class_2818 class_2818;
      if ((class_2818 = mc.field_1687.method_2935().method_12126(j, i, false)) != null && !class_2818.method_12223()) {
        class_1923 class_19232 = new class_1923(j, i);
        j = a(class_2818);
        this.g.put(class_19232, Integer.valueOf(j));
        if (j >= 10) {
          this.f.add(class_19232);
          this.j = class_19232;
          return;
        } 
        this.f.remove(class_19232);
      } 
    } 
    this.f.removeIf(paramclass_19232 -> a(paramclass_19232, paramclass_19231, paramInt));
    this.g.keySet().removeIf(paramclass_19232 -> a(paramclass_19232, paramclass_19231, paramInt));
  }
  
  private boolean a(class_2680 paramclass_2680) {
    return (paramclass_2680.method_27852(class_2246.field_27161) || paramclass_2680.method_27852(class_2246.field_27162) || paramclass_2680.method_27852(class_2246.field_27163) || paramclass_2680.method_27852(class_2246.field_27164) || paramclass_2680.method_27852(class_2246.field_27160) || paramclass_2680.method_27852(class_2246.field_27159));
  }
  
  private int a(class_2818 paramclass_2818) {
    byte b1 = 0;
    class_2826[] arrayOfClass_2826;
    int i = (arrayOfClass_2826 = paramclass_2818.method_12006()).length;
    for (byte b2 = 0; b2 < i; b2++) {
      class_2826 class_2826;
      if ((class_2826 = arrayOfClass_2826[b2]) != null && !class_2826.method_38292() && class_2826.method_19523(this::a))
        for (byte b = 0; b < 16; b++) {
          for (byte b3 = 0; b3 < 16; b3++) {
            for (byte b4 = 0; b4 < 16; b4++) {
              if (a(class_2826.method_12254(b, b4, b3)))
                b1++; 
            } 
          } 
        }  
    } 
    return b1;
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    // Byte code:
    //   0: getstatic water/client/module/ChunkFinder.mc : Lnet/minecraft/class_310;
    //   3: getfield field_1687 : Lnet/minecraft/class_638;
    //   6: ifnull -> 30
    //   9: getstatic water/client/module/ChunkFinder.mc : Lnet/minecraft/class_310;
    //   12: getfield field_1724 : Lnet/minecraft/class_746;
    //   15: ifnull -> 30
    //   18: aload_0
    //   19: getfield f : Ljava/util/Set;
    //   22: invokeinterface isEmpty : ()Z
    //   27: ifeq -> 31
    //   30: return
    //   31: invokestatic getCamera : ()Lnet/minecraft/class_4184;
    //   34: dup
    //   35: astore_2
    //   36: ifnonnull -> 40
    //   39: return
    //   40: aload_2
    //   41: invokestatic getCameraPos : (Lnet/minecraft/class_4184;)Lnet/minecraft/class_243;
    //   44: astore_2
    //   45: aload_1
    //   46: invokevirtual method_22903 : ()V
    //   49: aload_1
    //   50: invokestatic beginWorldBatch : (Lnet/minecraft/class_4587;)Lwater/client/util/ShaderUtil$b;
    //   53: astore_3
    //   54: aload_0
    //   55: getfield f : Ljava/util/Set;
    //   58: invokeinterface iterator : ()Ljava/util/Iterator;
    //   63: astore #4
    //   65: aload #4
    //   67: invokeinterface hasNext : ()Z
    //   72: ifeq -> 181
    //   75: aload #4
    //   77: invokeinterface next : ()Ljava/lang/Object;
    //   82: checkcast net/minecraft/class_1923
    //   85: dup
    //   86: astore #5
    //   88: invokevirtual method_8326 : ()I
    //   91: i2d
    //   92: aload_2
    //   93: getfield field_1352 : D
    //   96: dsub
    //   97: dstore #6
    //   99: aload #5
    //   101: invokevirtual method_8328 : ()I
    //   104: i2d
    //   105: aload_2
    //   106: getfield field_1350 : D
    //   109: dsub
    //   110: dstore #8
    //   112: dload #6
    //   114: ldc2_w 16.0
    //   117: dadd
    //   118: dstore #10
    //   120: dload #8
    //   122: ldc2_w 16.0
    //   125: dadd
    //   126: dstore #12
    //   128: ldc2_w 47.0
    //   131: aload_2
    //   132: getfield field_1351 : D
    //   135: dsub
    //   136: dup2
    //   137: dstore #14
    //   139: ldc2_w 0.001
    //   142: dadd
    //   143: dstore #16
    //   145: aload_3
    //   146: dload #6
    //   148: dload #14
    //   150: dload #8
    //   152: dload #10
    //   154: dload #16
    //   156: dload #12
    //   158: getstatic water/client/module/ChunkFinder.a : Ljava/awt/Color;
    //   161: invokevirtual renderFilledBox : (DDDDDDLjava/awt/Color;)V
    //   164: aload_0
    //   165: getfield e : Lwater/client/setting/Setting;
    //   168: invokevirtual getValue : ()Ljava/lang/Object;
    //   171: checkcast java/lang/Boolean
    //   174: invokevirtual booleanValue : ()Z
    //   177: pop
    //   178: goto -> 65
    //   181: aload_3
    //   182: invokevirtual flush : ()V
    //   185: aload_1
    //   186: invokevirtual method_22909 : ()V
    //   189: return
  }
  
  private static boolean a(class_1923 paramclass_19231, class_1923 paramclass_19232, int paramInt) {
    return (Math.abs(paramclass_19231.field_9181 - paramclass_19232.field_9181) > paramInt || Math.abs(paramclass_19231.field_9180 - paramclass_19232.field_9180) > paramInt);
  }
  
  private void a() {
    this.f.clear();
    this.g.clear();
    this.h = 0;
    this.i = 0;
    this.j = null;
  }
  
  private static void c() {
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
      c();
      return;
    } catch (RuntimeException runtimeException) {
      throw new ExceptionInInitializerError(runtimeException);
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\ChunkFinder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */