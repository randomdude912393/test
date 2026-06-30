package water.client;

import com.water.module.Category;
import java.util.Random;
import org.lwjgl.glfw.GLFW;
import water.client.setting.Setting;

public final class TimerUtility extends ModuleActivationKey {
  private final Setting<Float> d = new Setting("Place Delay", Float.valueOf(2.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private final Setting<Float> e = new Setting("Break Delay", Float.valueOf(2.0F), Float.valueOf(0.0F), Float.valueOf(20.0F));
  
  private final Setting<Float> f = new Setting("Place Chance", Float.valueOf(100.0F), Float.valueOf(0.0F), Float.valueOf(100.0F));
  
  private final Setting<Float> g = new Setting("Break Chance", Float.valueOf(100.0F), Float.valueOf(0.0F), Float.valueOf(100.0F));
  
  private final Setting<Boolean> h = new Setting("Fake Punch", Boolean.FALSE);
  
  private final Setting<Boolean> i = new Setting("Anti-Weakness", Boolean.FALSE);
  
  private final Random j = new Random();
  
  public boolean crystalling = false;
  
  private int k = 0;
  
  private int l = 0;
  
  private int m = 0;
  
  private int n = 0;
  
  public TimerUtility() {
    super("Auto Crystal", Category.COMBAT);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
  }
  
  public final void onEnable() {
    this.k = 0;
    this.l = 0;
    this.m = 0;
    this.n = 0;
    this.crystalling = false;
    super.onEnable();
  }
  
  public final void onDisable() {
    this.k = 0;
    this.l = 0;
    this.m = 0;
    this.n = 0;
    this.crystalling = false;
  }
  
  public final void onActivationKeyPressed() {}
  
  private boolean d() {
    int i;
    if ((i = getActivationKey()) == 0)
      return true; 
    if (mc.method_22683() == null)
      return false; 
    try {
      return (GLFW.glfwGetKey(mc.method_22683().method_4490(), i) == 1);
    } catch (Exception exception) {
      return false;
    } 
  }
  
  public final void onTick() {
    // Byte code:
    //   0: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   3: getfield field_1724 : Lnet/minecraft/class_746;
    //   6: ifnull -> 27
    //   9: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   12: getfield field_1687 : Lnet/minecraft/class_638;
    //   15: ifnull -> 27
    //   18: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   21: getfield field_1755 : Lnet/minecraft/class_437;
    //   24: ifnull -> 28
    //   27: return
    //   28: aload_0
    //   29: getfield k : I
    //   32: ifle -> 45
    //   35: aload_0
    //   36: dup
    //   37: getfield k : I
    //   40: iconst_1
    //   41: isub
    //   42: putfield k : I
    //   45: aload_0
    //   46: getfield l : I
    //   49: ifle -> 62
    //   52: aload_0
    //   53: dup
    //   54: getfield l : I
    //   57: iconst_1
    //   58: isub
    //   59: putfield l : I
    //   62: aload_0
    //   63: getfield m : I
    //   66: ifle -> 80
    //   69: aload_0
    //   70: dup
    //   71: getfield m : I
    //   74: iconst_1
    //   75: isub
    //   76: putfield m : I
    //   79: return
    //   80: aload_0
    //   81: getfield n : I
    //   84: ifle -> 98
    //   87: aload_0
    //   88: dup
    //   89: getfield n : I
    //   92: iconst_1
    //   93: isub
    //   94: putfield n : I
    //   97: return
    //   98: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   101: getfield field_1724 : Lnet/minecraft/class_746;
    //   104: invokevirtual method_29504 : ()Z
    //   107: ifeq -> 111
    //   110: return
    //   111: aload_0
    //   112: invokevirtual d : ()Z
    //   115: ifne -> 144
    //   118: aload_0
    //   119: iconst_0
    //   120: putfield k : I
    //   123: aload_0
    //   124: iconst_0
    //   125: putfield l : I
    //   128: aload_0
    //   129: iconst_0
    //   130: putfield m : I
    //   133: aload_0
    //   134: iconst_0
    //   135: putfield n : I
    //   138: aload_0
    //   139: iconst_0
    //   140: putfield crystalling : Z
    //   143: return
    //   144: aload_0
    //   145: iconst_1
    //   146: putfield crystalling : Z
    //   149: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   152: getfield field_1724 : Lnet/minecraft/class_746;
    //   155: invokevirtual method_6047 : ()Lnet/minecraft/class_1799;
    //   158: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
    //   161: getstatic net/minecraft/class_1802.field_8301 : Lnet/minecraft/class_1792;
    //   164: if_acmpeq -> 168
    //   167: return
    //   168: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   171: getfield field_1765 : Lnet/minecraft/class_239;
    //   174: astore_1
    //   175: aload_0
    //   176: getfield j : Ljava/util/Random;
    //   179: bipush #100
    //   181: invokevirtual nextInt : (I)I
    //   184: iconst_1
    //   185: iadd
    //   186: istore_2
    //   187: aload_0
    //   188: getfield j : Ljava/util/Random;
    //   191: bipush #100
    //   193: invokevirtual nextInt : (I)I
    //   196: iconst_1
    //   197: iadd
    //   198: istore_3
    //   199: aload_1
    //   200: instanceof net/minecraft/class_3965
    //   203: ifeq -> 569
    //   206: aload_1
    //   207: checkcast net/minecraft/class_3965
    //   210: dup
    //   211: astore #4
    //   213: invokevirtual method_17783 : ()Lnet/minecraft/class_239$class_240;
    //   216: getstatic net/minecraft/class_239$class_240.field_1332 : Lnet/minecraft/class_239$class_240;
    //   219: if_acmpne -> 569
    //   222: aload #4
    //   224: invokevirtual method_17777 : ()Lnet/minecraft/class_2338;
    //   227: astore #5
    //   229: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   232: getfield field_1687 : Lnet/minecraft/class_638;
    //   235: aload #5
    //   237: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
    //   240: getstatic net/minecraft/class_2246.field_10540 : Lnet/minecraft/class_2248;
    //   243: invokevirtual method_27852 : (Lnet/minecraft/class_2248;)Z
    //   246: istore #6
    //   248: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   251: getfield field_1687 : Lnet/minecraft/class_638;
    //   254: aload #5
    //   256: invokevirtual method_8320 : (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
    //   259: getstatic net/minecraft/class_2246.field_9987 : Lnet/minecraft/class_2248;
    //   262: invokevirtual method_27852 : (Lnet/minecraft/class_2248;)Z
    //   265: istore #7
    //   267: iload #6
    //   269: ifne -> 277
    //   272: iload #7
    //   274: ifeq -> 569
    //   277: aload #5
    //   279: invokevirtual method_10084 : ()Lnet/minecraft/class_2338;
    //   282: astore #7
    //   284: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   287: getfield field_1687 : Lnet/minecraft/class_638;
    //   290: aload #7
    //   292: invokevirtual method_22347 : (Lnet/minecraft/class_2338;)Z
    //   295: ifne -> 302
    //   298: iconst_0
    //   299: goto -> 372
    //   302: new net/minecraft/class_238
    //   305: dup
    //   306: aload #7
    //   308: invokevirtual method_10263 : ()I
    //   311: i2d
    //   312: aload #7
    //   314: invokevirtual method_10264 : ()I
    //   317: i2d
    //   318: aload #7
    //   320: invokevirtual method_10260 : ()I
    //   323: i2d
    //   324: aload #7
    //   326: invokevirtual method_10263 : ()I
    //   329: i2d
    //   330: dconst_1
    //   331: dadd
    //   332: aload #7
    //   334: invokevirtual method_10264 : ()I
    //   337: i2d
    //   338: ldc2_w 2.0
    //   341: dadd
    //   342: aload #7
    //   344: invokevirtual method_10260 : ()I
    //   347: i2d
    //   348: dconst_1
    //   349: dadd
    //   350: invokespecial <init> : (DDDDDD)V
    //   353: astore #8
    //   355: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   358: getfield field_1687 : Lnet/minecraft/class_638;
    //   361: aconst_null
    //   362: aload #8
    //   364: invokevirtual method_8335 : (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Ljava/util/List;
    //   367: invokeinterface isEmpty : ()Z
    //   372: istore #8
    //   374: aload_0
    //   375: getfield k : I
    //   378: ifne -> 468
    //   381: iload_2
    //   382: i2f
    //   383: aload_0
    //   384: getfield f : Lwater/client/setting/Setting;
    //   387: invokevirtual getValue : ()Ljava/lang/Object;
    //   390: checkcast java/lang/Float
    //   393: invokevirtual floatValue : ()F
    //   396: fcmpg
    //   397: ifgt -> 468
    //   400: iload #8
    //   402: ifeq -> 468
    //   405: aload_0
    //   406: dup
    //   407: invokevirtual e : ()I
    //   410: putfield m : I
    //   413: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   416: getfield field_1761 : Lnet/minecraft/class_636;
    //   419: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   422: getfield field_1724 : Lnet/minecraft/class_746;
    //   425: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
    //   428: aload #4
    //   430: invokevirtual method_2896 : (Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;
    //   433: pop
    //   434: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   437: getfield field_1724 : Lnet/minecraft/class_746;
    //   440: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
    //   443: invokevirtual method_6104 : (Lnet/minecraft/class_1268;)V
    //   446: aload_0
    //   447: dup
    //   448: getfield d : Lwater/client/setting/Setting;
    //   451: invokevirtual getValue : ()Ljava/lang/Object;
    //   454: checkcast java/lang/Float
    //   457: invokevirtual intValue : ()I
    //   460: aload_0
    //   461: invokevirtual f : ()I
    //   464: iadd
    //   465: putfield k : I
    //   468: aload_0
    //   469: getfield h : Lwater/client/setting/Setting;
    //   472: invokevirtual getValue : ()Ljava/lang/Object;
    //   475: checkcast java/lang/Boolean
    //   478: invokevirtual booleanValue : ()Z
    //   481: ifeq -> 569
    //   484: aload_0
    //   485: getfield l : I
    //   488: ifne -> 569
    //   491: iload_3
    //   492: i2f
    //   493: aload_0
    //   494: getfield g : Lwater/client/setting/Setting;
    //   497: invokevirtual getValue : ()Ljava/lang/Object;
    //   500: checkcast java/lang/Float
    //   503: invokevirtual floatValue : ()F
    //   506: fcmpg
    //   507: ifgt -> 569
    //   510: aload_0
    //   511: dup
    //   512: invokevirtual e : ()I
    //   515: putfield n : I
    //   518: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   521: getfield field_1761 : Lnet/minecraft/class_636;
    //   524: aload #5
    //   526: aload #4
    //   528: invokevirtual method_17780 : ()Lnet/minecraft/class_2350;
    //   531: invokevirtual method_2910 : (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
    //   534: pop
    //   535: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   538: getfield field_1724 : Lnet/minecraft/class_746;
    //   541: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
    //   544: invokevirtual method_6104 : (Lnet/minecraft/class_1268;)V
    //   547: aload_0
    //   548: dup
    //   549: getfield e : Lwater/client/setting/Setting;
    //   552: invokevirtual getValue : ()Ljava/lang/Object;
    //   555: checkcast java/lang/Float
    //   558: invokevirtual intValue : ()I
    //   561: aload_0
    //   562: invokevirtual f : ()I
    //   565: iadd
    //   566: putfield l : I
    //   569: aload_1
    //   570: instanceof net/minecraft/class_3966
    //   573: ifeq -> 901
    //   576: aload_1
    //   577: checkcast net/minecraft/class_3966
    //   580: invokevirtual method_17782 : ()Lnet/minecraft/class_1297;
    //   583: dup
    //   584: astore #5
    //   586: instanceof net/minecraft/class_1511
    //   589: ifeq -> 901
    //   592: aload_0
    //   593: getfield l : I
    //   596: ifne -> 901
    //   599: iload_3
    //   600: i2f
    //   601: aload_0
    //   602: getfield g : Lwater/client/setting/Setting;
    //   605: invokevirtual getValue : ()Ljava/lang/Object;
    //   608: checkcast java/lang/Float
    //   611: invokevirtual floatValue : ()F
    //   614: fcmpg
    //   615: ifgt -> 901
    //   618: aload_0
    //   619: dup
    //   620: invokevirtual e : ()I
    //   623: putfield n : I
    //   626: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   629: getfield field_1724 : Lnet/minecraft/class_746;
    //   632: invokevirtual method_31548 : ()Lnet/minecraft/class_1661;
    //   635: invokevirtual method_67532 : ()I
    //   638: istore #6
    //   640: aload_0
    //   641: getfield i : Lwater/client/setting/Setting;
    //   644: invokevirtual getValue : ()Ljava/lang/Object;
    //   647: checkcast java/lang/Boolean
    //   650: invokevirtual booleanValue : ()Z
    //   653: ifeq -> 820
    //   656: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   659: getfield field_1724 : Lnet/minecraft/class_746;
    //   662: ifnull -> 742
    //   665: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   668: getfield field_1724 : Lnet/minecraft/class_746;
    //   671: getstatic net/minecraft/class_1294.field_5911 : Lnet/minecraft/class_6880;
    //   674: invokevirtual method_6059 : (Lnet/minecraft/class_6880;)Z
    //   677: ifeq -> 742
    //   680: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   683: getfield field_1724 : Lnet/minecraft/class_746;
    //   686: getstatic net/minecraft/class_1294.field_5910 : Lnet/minecraft/class_6880;
    //   689: invokevirtual method_6059 : (Lnet/minecraft/class_6880;)Z
    //   692: istore_1
    //   693: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   696: getfield field_1724 : Lnet/minecraft/class_746;
    //   699: getstatic net/minecraft/class_1294.field_5911 : Lnet/minecraft/class_6880;
    //   702: invokevirtual method_6112 : (Lnet/minecraft/class_6880;)Lnet/minecraft/class_1293;
    //   705: invokevirtual method_5578 : ()I
    //   708: istore #7
    //   710: iload_1
    //   711: ifeq -> 732
    //   714: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   717: getfield field_1724 : Lnet/minecraft/class_746;
    //   720: getstatic net/minecraft/class_1294.field_5910 : Lnet/minecraft/class_6880;
    //   723: invokevirtual method_6112 : (Lnet/minecraft/class_6880;)Lnet/minecraft/class_1293;
    //   726: invokevirtual method_5578 : ()I
    //   729: goto -> 733
    //   732: iconst_m1
    //   733: iload #7
    //   735: if_icmpgt -> 742
    //   738: iconst_1
    //   739: goto -> 743
    //   742: iconst_0
    //   743: ifeq -> 820
    //   746: iconst_0
    //   747: istore #7
    //   749: iload #7
    //   751: bipush #9
    //   753: if_icmpge -> 820
    //   756: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   759: getfield field_1724 : Lnet/minecraft/class_746;
    //   762: invokevirtual method_31548 : ()Lnet/minecraft/class_1661;
    //   765: iload #7
    //   767: invokevirtual method_5438 : (I)Lnet/minecraft/class_1799;
    //   770: astore #8
    //   772: getstatic net/minecraft/class_7923.field_41178 : Lnet/minecraft/class_7922;
    //   775: aload #8
    //   777: invokevirtual method_7909 : ()Lnet/minecraft/class_1792;
    //   780: invokeinterface method_10221 : (Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   785: invokevirtual method_12832 : ()Ljava/lang/String;
    //   788: ldc_w '_sword'
    //   791: invokevirtual endsWith : (Ljava/lang/String;)Z
    //   794: ifeq -> 814
    //   797: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   800: getfield field_1724 : Lnet/minecraft/class_746;
    //   803: invokevirtual method_31548 : ()Lnet/minecraft/class_1661;
    //   806: iload #7
    //   808: invokevirtual method_61496 : (I)V
    //   811: goto -> 820
    //   814: iinc #7, 1
    //   817: goto -> 749
    //   820: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   823: getfield field_1761 : Lnet/minecraft/class_636;
    //   826: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   829: getfield field_1724 : Lnet/minecraft/class_746;
    //   832: aload #5
    //   834: invokevirtual method_2918 : (Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V
    //   837: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   840: getfield field_1724 : Lnet/minecraft/class_746;
    //   843: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
    //   846: invokevirtual method_6104 : (Lnet/minecraft/class_1268;)V
    //   849: aload_0
    //   850: dup
    //   851: getfield e : Lwater/client/setting/Setting;
    //   854: invokevirtual getValue : ()Ljava/lang/Object;
    //   857: checkcast java/lang/Float
    //   860: invokevirtual intValue : ()I
    //   863: aload_0
    //   864: invokevirtual f : ()I
    //   867: iadd
    //   868: putfield l : I
    //   871: aload_0
    //   872: getfield i : Lwater/client/setting/Setting;
    //   875: invokevirtual getValue : ()Ljava/lang/Object;
    //   878: checkcast java/lang/Boolean
    //   881: invokevirtual booleanValue : ()Z
    //   884: ifeq -> 901
    //   887: getstatic water/client/TimerUtility.mc : Lnet/minecraft/class_310;
    //   890: getfield field_1724 : Lnet/minecraft/class_746;
    //   893: invokevirtual method_31548 : ()Lnet/minecraft/class_1661;
    //   896: iload #6
    //   898: invokevirtual method_61496 : (I)V
    //   901: return
  }
  
  private int e() {
    return 2 + this.j.nextInt(2);
  }
  
  private int f() {
    return this.j.nextInt(2);
  }
  
  public static String c() {
    return "_";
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
      if (!((Boolean)Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass().getDeclaredMethod("validate", new Class[0]).invoke(Class.forName("com.water.LicenseValidator").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0])).booleanValue())
        System.exit(1); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\TimerUtility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */