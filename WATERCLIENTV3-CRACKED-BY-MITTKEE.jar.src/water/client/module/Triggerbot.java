package water.client.module;

import com.water.module.Category;
import water.client.Module;
import water.client.setting.Setting;

public final class Triggerbot extends Module {
  private final Setting<Boolean> a = new Setting("Only Crit", Boolean.FALSE);
  
  private final Setting<Boolean> d = new Setting("Check Shield", Boolean.FALSE);
  
  private int e = 0;
  
  public Triggerbot() {
    super("Triggerbot", Category.COMBAT);
    addSetting(this.a);
    addSetting(this.d);
  }
  
  public final void onEnable() {
    this.e = 0;
  }
  
  public final void onDisable() {
    this.e = 0;
  }
  
  public final void onTick() {
    // Byte code:
    //   0: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   3: getfield field_1724 : Lnet/minecraft/class_746;
    //   6: ifnull -> 18
    //   9: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   12: getfield field_1687 : Lnet/minecraft/class_638;
    //   15: ifnonnull -> 19
    //   18: return
    //   19: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   22: getfield field_1755 : Lnet/minecraft/class_437;
    //   25: ifnull -> 29
    //   28: return
    //   29: aload_0
    //   30: getfield e : I
    //   33: ifle -> 47
    //   36: aload_0
    //   37: dup
    //   38: getfield e : I
    //   41: iconst_1
    //   42: isub
    //   43: putfield e : I
    //   46: return
    //   47: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   50: getfield field_1765 : Lnet/minecraft/class_239;
    //   53: ifnull -> 71
    //   56: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   59: getfield field_1765 : Lnet/minecraft/class_239;
    //   62: invokevirtual method_17783 : ()Lnet/minecraft/class_239$class_240;
    //   65: getstatic net/minecraft/class_239$class_240.field_1331 : Lnet/minecraft/class_239$class_240;
    //   68: if_acmpeq -> 72
    //   71: return
    //   72: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   75: getfield field_1765 : Lnet/minecraft/class_239;
    //   78: dup
    //   79: astore_1
    //   80: instanceof net/minecraft/class_3966
    //   83: ifeq -> 94
    //   86: aload_1
    //   87: checkcast net/minecraft/class_3966
    //   90: astore_1
    //   91: goto -> 95
    //   94: return
    //   95: aload_1
    //   96: invokevirtual method_17782 : ()Lnet/minecraft/class_1297;
    //   99: dup
    //   100: astore_1
    //   101: instanceof net/minecraft/class_1309
    //   104: ifne -> 108
    //   107: return
    //   108: aload_1
    //   109: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   112: getfield field_1724 : Lnet/minecraft/class_746;
    //   115: if_acmpne -> 119
    //   118: return
    //   119: aload_1
    //   120: instanceof net/minecraft/class_1657
    //   123: ifeq -> 153
    //   126: aload_1
    //   127: checkcast net/minecraft/class_1657
    //   130: astore_2
    //   131: invokestatic isAntiTriggerbot : ()Z
    //   134: ifeq -> 153
    //   137: aload_2
    //   138: invokevirtual method_5477 : ()Lnet/minecraft/class_2561;
    //   141: invokeinterface getString : ()Ljava/lang/String;
    //   146: invokestatic isFriend : (Ljava/lang/String;)Z
    //   149: ifeq -> 153
    //   152: return
    //   153: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   156: getfield field_1690 : Lnet/minecraft/class_315;
    //   159: getfield field_1886 : Lnet/minecraft/class_304;
    //   162: invokevirtual method_1434 : ()Z
    //   165: ifeq -> 169
    //   168: return
    //   169: aload_0
    //   170: aload_1
    //   171: checkcast net/minecraft/class_1309
    //   174: astore_3
    //   175: dup
    //   176: astore_2
    //   177: getfield a : Lwater/client/setting/Setting;
    //   180: invokevirtual getValue : ()Ljava/lang/Object;
    //   183: checkcast java/lang/Boolean
    //   186: invokevirtual booleanValue : ()Z
    //   189: ifeq -> 275
    //   192: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   195: getfield field_1724 : Lnet/minecraft/class_746;
    //   198: dup
    //   199: astore #4
    //   201: getfield field_6017 : D
    //   204: ldc2_w 0.05000000074505806
    //   207: dcmpg
    //   208: ifle -> 267
    //   211: aload #4
    //   213: invokevirtual method_24828 : ()Z
    //   216: ifne -> 267
    //   219: aload #4
    //   221: invokevirtual method_5799 : ()Z
    //   224: ifne -> 251
    //   227: aload #4
    //   229: invokevirtual method_5771 : ()Z
    //   232: ifne -> 251
    //   235: aload #4
    //   237: invokevirtual method_6101 : ()Z
    //   240: ifne -> 251
    //   243: aload #4
    //   245: invokevirtual method_5765 : ()Z
    //   248: ifeq -> 255
    //   251: iconst_0
    //   252: goto -> 268
    //   255: aload #4
    //   257: invokevirtual method_5624 : ()Z
    //   260: ifne -> 267
    //   263: iconst_1
    //   264: goto -> 268
    //   267: iconst_0
    //   268: ifne -> 275
    //   271: iconst_0
    //   272: goto -> 338
    //   275: aload_2
    //   276: getfield d : Lwater/client/setting/Setting;
    //   279: invokevirtual getValue : ()Ljava/lang/Object;
    //   282: checkcast java/lang/Boolean
    //   285: invokevirtual booleanValue : ()Z
    //   288: ifeq -> 337
    //   291: aload_3
    //   292: dup
    //   293: astore #4
    //   295: invokevirtual method_6047 : ()Lnet/minecraft/class_1799;
    //   298: astore_2
    //   299: aload #4
    //   301: invokevirtual method_6079 : ()Lnet/minecraft/class_1799;
    //   304: astore_3
    //   305: aload_2
    //   306: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
    //   309: getstatic net/minecraft/class_1802.field_8255 : Lnet/minecraft/class_1792;
    //   312: if_acmpeq -> 325
    //   315: aload_3
    //   316: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
    //   319: getstatic net/minecraft/class_1802.field_8255 : Lnet/minecraft/class_1792;
    //   322: if_acmpne -> 329
    //   325: iconst_1
    //   326: goto -> 330
    //   329: iconst_0
    //   330: ifeq -> 337
    //   333: iconst_0
    //   334: goto -> 338
    //   337: iconst_1
    //   338: ifne -> 342
    //   341: return
    //   342: aload_1
    //   343: astore_2
    //   344: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   347: getfield field_1761 : Lnet/minecraft/class_636;
    //   350: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   353: getfield field_1724 : Lnet/minecraft/class_746;
    //   356: aload_2
    //   357: invokevirtual method_2918 : (Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V
    //   360: getstatic water/client/module/Triggerbot.mc : Lnet/minecraft/class_310;
    //   363: getfield field_1724 : Lnet/minecraft/class_746;
    //   366: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
    //   369: invokevirtual method_6104 : (Lnet/minecraft/class_1268;)V
    //   372: aload_0
    //   373: bipush #9
    //   375: putfield e : I
    //   378: return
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
      Class<?> clazz;
      Object object = (clazz = Class.forName("com.water.LicenseValidator")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      if (!((Boolean)clazz.getDeclaredMethod("validate", new Class[0]).invoke(object, new Object[0])).booleanValue())
        throw new ExceptionInInitializerError(a(new int[] { 15, 27, 26, 6 })); 
      return;
    } catch (ExceptionInInitializerError exceptionInInitializerError) {
      throw null;
    } catch (Exception exception) {
      return;
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\Triggerbot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */