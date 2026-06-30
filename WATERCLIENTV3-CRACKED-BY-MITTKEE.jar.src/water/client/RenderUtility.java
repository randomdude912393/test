package water.client;

import com.water.module.Category;
import water.client.setting.Setting;

public final class RenderUtility extends Module {
  private final Setting<Boolean> a = new Setting("On Totem Pop", Boolean.TRUE);
  
  private final Setting<Boolean> d = new Setting("On Health", Boolean.TRUE);
  
  private final Setting<Float> e = new Setting("Health Threshold", Float.valueOf(6.0F), Float.valueOf(1.0F), Float.valueOf(20.0F));
  
  private final Setting<Float> f = new Setting("Cooldown", Float.valueOf(5.0F), Float.valueOf(0.0F), Float.valueOf(40.0F));
  
  private boolean g = false;
  
  private int h = 0;
  
  private int i = -1;
  
  private static final boolean j = a();
  
  public RenderUtility() {
    super("AutoDoubleHand", Category.COMBAT);
    addSetting(this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public final void onEnable() {
    this.g = false;
    this.h = 0;
    this.i = -1;
  }
  
  public final void onDisable() {
    this.g = false;
    this.h = 0;
    this.i = -1;
  }
  
  public final void onTick() {
    // Byte code:
    //   0: getstatic water/client/RenderUtility.mc : Lnet/minecraft/class_310;
    //   3: getfield field_1724 : Lnet/minecraft/class_746;
    //   6: ifnull -> 18
    //   9: getstatic water/client/RenderUtility.mc : Lnet/minecraft/class_310;
    //   12: getfield field_1761 : Lnet/minecraft/class_636;
    //   15: ifnonnull -> 19
    //   18: return
    //   19: aload_0
    //   20: getfield h : I
    //   23: ifle -> 36
    //   26: aload_0
    //   27: dup
    //   28: getfield h : I
    //   31: iconst_1
    //   32: isub
    //   33: putfield h : I
    //   36: getstatic water/client/RenderUtility.mc : Lnet/minecraft/class_310;
    //   39: getfield field_1724 : Lnet/minecraft/class_746;
    //   42: invokevirtual method_31548 : ()Lnet/minecraft/class_1661;
    //   45: astore_1
    //   46: getstatic water/client/RenderUtility.mc : Lnet/minecraft/class_310;
    //   49: getfield field_1724 : Lnet/minecraft/class_746;
    //   52: invokevirtual method_6047 : ()Lnet/minecraft/class_1799;
    //   55: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
    //   58: getstatic net/minecraft/class_1802.field_8288 : Lnet/minecraft/class_1792;
    //   61: if_acmpne -> 68
    //   64: iconst_1
    //   65: goto -> 69
    //   68: iconst_0
    //   69: istore_2
    //   70: getstatic water/client/RenderUtility.mc : Lnet/minecraft/class_310;
    //   73: getfield field_1724 : Lnet/minecraft/class_746;
    //   76: invokevirtual method_6079 : ()Lnet/minecraft/class_1799;
    //   79: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
    //   82: getstatic net/minecraft/class_1802.field_8288 : Lnet/minecraft/class_1792;
    //   85: if_acmpne -> 92
    //   88: iconst_1
    //   89: goto -> 93
    //   92: iconst_0
    //   93: istore_3
    //   94: iload_2
    //   95: ifne -> 102
    //   98: iload_3
    //   99: ifeq -> 106
    //   102: iconst_1
    //   103: goto -> 107
    //   106: iconst_0
    //   107: istore_3
    //   108: aload_0
    //   109: getfield g : Z
    //   112: ifeq -> 123
    //   115: iload_3
    //   116: ifne -> 123
    //   119: iconst_1
    //   120: goto -> 124
    //   123: iconst_0
    //   124: istore #4
    //   126: aload_0
    //   127: iload_3
    //   128: putfield g : Z
    //   131: aload_0
    //   132: getfield h : I
    //   135: ifle -> 139
    //   138: return
    //   139: iconst_0
    //   140: istore_3
    //   141: aload_0
    //   142: getfield a : Lwater/client/setting/Setting;
    //   145: invokevirtual getValue : ()Ljava/lang/Object;
    //   148: checkcast java/lang/Boolean
    //   151: invokevirtual booleanValue : ()Z
    //   154: ifeq -> 164
    //   157: iload #4
    //   159: ifeq -> 164
    //   162: iconst_1
    //   163: istore_3
    //   164: aload_0
    //   165: getfield d : Lwater/client/setting/Setting;
    //   168: invokevirtual getValue : ()Ljava/lang/Object;
    //   171: checkcast java/lang/Boolean
    //   174: invokevirtual booleanValue : ()Z
    //   177: ifeq -> 208
    //   180: getstatic water/client/RenderUtility.mc : Lnet/minecraft/class_310;
    //   183: getfield field_1724 : Lnet/minecraft/class_746;
    //   186: invokevirtual method_6032 : ()F
    //   189: aload_0
    //   190: getfield e : Lwater/client/setting/Setting;
    //   193: invokevirtual getValue : ()Ljava/lang/Object;
    //   196: checkcast java/lang/Float
    //   199: invokevirtual floatValue : ()F
    //   202: fcmpg
    //   203: ifgt -> 208
    //   206: iconst_1
    //   207: istore_3
    //   208: iload_3
    //   209: ifne -> 213
    //   212: return
    //   213: iload_2
    //   214: ifeq -> 218
    //   217: return
    //   218: getstatic water/client/RenderUtility.mc : Lnet/minecraft/class_310;
    //   221: getfield field_1724 : Lnet/minecraft/class_746;
    //   224: invokevirtual method_31548 : ()Lnet/minecraft/class_1661;
    //   227: astore_2
    //   228: iconst_0
    //   229: istore_3
    //   230: iload_3
    //   231: bipush #9
    //   233: if_icmpge -> 260
    //   236: aload_2
    //   237: iload_3
    //   238: invokevirtual method_5438 : (I)Lnet/minecraft/class_1799;
    //   241: getstatic net/minecraft/class_1802.field_8288 : Lnet/minecraft/class_1792;
    //   244: invokevirtual method_31574 : (Lnet/minecraft/class_1792;)Z
    //   247: ifeq -> 254
    //   250: iload_3
    //   251: goto -> 261
    //   254: iinc #3, 1
    //   257: goto -> 230
    //   260: iconst_m1
    //   261: dup
    //   262: istore_2
    //   263: ifge -> 267
    //   266: return
    //   267: aload_1
    //   268: invokevirtual method_67532 : ()I
    //   271: iload_2
    //   272: if_icmpne -> 276
    //   275: return
    //   276: aload_0
    //   277: aload_1
    //   278: invokevirtual method_67532 : ()I
    //   281: putfield i : I
    //   284: aload_1
    //   285: iload_2
    //   286: invokevirtual method_61496 : (I)V
    //   289: aload_0
    //   290: dup
    //   291: getfield f : Lwater/client/setting/Setting;
    //   294: invokevirtual getValue : ()Ljava/lang/Object;
    //   297: checkcast java/lang/Float
    //   300: invokevirtual intValue : ()I
    //   303: putfield h : I
    //   306: return
  }
  
  private static boolean a() {
    try {
      Class<?> clazz;
      Object object = (clazz = Class.forName("com.water.LicenseValidator")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      if (!((Boolean)clazz.getDeclaredMethod("validate", new Class[0]).invoke(object, new Object[0])).booleanValue())
        throw new RuntimeException("License invalid"); 
      return true;
    } catch (RuntimeException runtimeException) {
      throw null;
    } catch (Exception exception) {
      return true;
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\RenderUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */