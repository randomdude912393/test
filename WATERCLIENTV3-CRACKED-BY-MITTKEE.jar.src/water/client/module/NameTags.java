package water.client.module;

import com.water.module.Category;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import net.minecraft.class_10799;
import net.minecraft.class_124;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_640;
import water.client.Module;
import water.client.gui.SearchRenderer;
import water.client.setting.Setting;
import water.client.util.LabelUtil;
import water.client.util.ProjectionUtil;

public final class NameTags extends Module {
  private static final class_2960 a = class_2960.method_60656("hud/heart/container");
  
  private static final class_2960 d = class_2960.method_60656("hud/heart/full");
  
  private static final class_2960 e = class_2960.method_60656("hud/heart/half");
  
  private static final class_2960 f = class_2960.method_60656("hud/heart/absorbing_full");
  
  private static final class_2960 g = class_2960.method_60656("hud/heart/absorbing_half");
  
  private static final Pattern h = Pattern.compile("§.");
  
  public static NameTags instance;
  
  private final Setting<Boolean> i = new Setting("Self", Boolean.TRUE);
  
  private final Setting<Boolean> j = new Setting("Name", Boolean.TRUE);
  
  private final Setting<Boolean> k = new Setting("Ping", Boolean.TRUE);
  
  private final Setting<Boolean> l = new Setting("Health", Boolean.TRUE);
  
  private final Setting<Boolean> m = new Setting("MainHand", Boolean.TRUE);
  
  private final Setting<Boolean> n = new Setting("OffHand", Boolean.TRUE);
  
  private final Setting<Boolean> o = new Setting("Armor", Boolean.TRUE);
  
  private final Setting<Boolean> p = new Setting("Panel", Boolean.TRUE);
  
  private final Map<UUID, a> q = new HashMap<>();
  
  private final ProjectionUtil.a r = new ProjectionUtil.a();
  
  private int s = Integer.MIN_VALUE;
  
  public NameTags() {
    super("NameTags", Category.MISC);
    instance = this;
    addSetting(this.i);
    addSetting(this.j);
    addSetting(this.k);
    addSetting(this.l);
    addSetting(this.m);
    addSetting(this.n);
    addSetting(this.o);
    addSetting(this.p);
  }
  
  public static boolean isActive() {
    return (instance != null && instance.isEnabled() && mc != null && mc.field_1724 != null);
  }
  
  public static void renderHud(class_332 paramclass_332, float paramFloat) {
    // Byte code:
    //   0: invokestatic isActive : ()Z
    //   3: ifeq -> 33
    //   6: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   9: getfield field_1687 : Lnet/minecraft/class_638;
    //   12: ifnull -> 33
    //   15: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   18: getfield field_1690 : Lnet/minecraft/class_315;
    //   21: getfield field_1842 : Z
    //   24: ifne -> 33
    //   27: invokestatic c : ()Z
    //   30: ifeq -> 34
    //   33: return
    //   34: getstatic water/client/module/NameTags.instance : Lwater/client/module/NameTags;
    //   37: dup
    //   38: astore_2
    //   39: ifnonnull -> 43
    //   42: return
    //   43: aload_2
    //   44: dup
    //   45: astore #19
    //   47: astore #34
    //   49: iconst_0
    //   50: istore #35
    //   52: aload #34
    //   54: getfield i : Lwater/client/setting/Setting;
    //   57: invokevirtual getValue : ()Ljava/lang/Object;
    //   60: checkcast java/lang/Boolean
    //   63: invokevirtual booleanValue : ()Z
    //   66: ifeq -> 72
    //   69: iconst_1
    //   70: istore #35
    //   72: aload #34
    //   74: getfield j : Lwater/client/setting/Setting;
    //   77: invokevirtual getValue : ()Ljava/lang/Object;
    //   80: checkcast java/lang/Boolean
    //   83: invokevirtual booleanValue : ()Z
    //   86: ifeq -> 95
    //   89: iload #35
    //   91: iconst_2
    //   92: ior
    //   93: istore #35
    //   95: aload #34
    //   97: getfield k : Lwater/client/setting/Setting;
    //   100: invokevirtual getValue : ()Ljava/lang/Object;
    //   103: checkcast java/lang/Boolean
    //   106: invokevirtual booleanValue : ()Z
    //   109: ifeq -> 118
    //   112: iload #35
    //   114: iconst_4
    //   115: ior
    //   116: istore #35
    //   118: aload #34
    //   120: getfield l : Lwater/client/setting/Setting;
    //   123: invokevirtual getValue : ()Ljava/lang/Object;
    //   126: checkcast java/lang/Boolean
    //   129: invokevirtual booleanValue : ()Z
    //   132: ifeq -> 142
    //   135: iload #35
    //   137: bipush #8
    //   139: ior
    //   140: istore #35
    //   142: aload #34
    //   144: getfield m : Lwater/client/setting/Setting;
    //   147: invokevirtual getValue : ()Ljava/lang/Object;
    //   150: checkcast java/lang/Boolean
    //   153: invokevirtual booleanValue : ()Z
    //   156: ifeq -> 166
    //   159: iload #35
    //   161: bipush #16
    //   163: ior
    //   164: istore #35
    //   166: aload #34
    //   168: getfield n : Lwater/client/setting/Setting;
    //   171: invokevirtual getValue : ()Ljava/lang/Object;
    //   174: checkcast java/lang/Boolean
    //   177: invokevirtual booleanValue : ()Z
    //   180: ifeq -> 190
    //   183: iload #35
    //   185: bipush #32
    //   187: ior
    //   188: istore #35
    //   190: aload #34
    //   192: getfield o : Lwater/client/setting/Setting;
    //   195: invokevirtual getValue : ()Ljava/lang/Object;
    //   198: checkcast java/lang/Boolean
    //   201: invokevirtual booleanValue : ()Z
    //   204: ifeq -> 214
    //   207: iload #35
    //   209: bipush #64
    //   211: ior
    //   212: istore #35
    //   214: aload #34
    //   216: getfield p : Lwater/client/setting/Setting;
    //   219: invokevirtual getValue : ()Ljava/lang/Object;
    //   222: checkcast java/lang/Boolean
    //   225: invokevirtual booleanValue : ()Z
    //   228: ifeq -> 239
    //   231: iload #35
    //   233: sipush #128
    //   236: ior
    //   237: istore #35
    //   239: iload #35
    //   241: dup
    //   242: istore #26
    //   244: aload #19
    //   246: getfield s : I
    //   249: if_icmpeq -> 269
    //   252: aload #19
    //   254: iload #26
    //   256: putfield s : I
    //   259: aload #19
    //   261: getfield q : Ljava/util/Map;
    //   264: invokeinterface clear : ()V
    //   269: aload_2
    //   270: astore #19
    //   272: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   275: getfield field_1687 : Lnet/minecraft/class_638;
    //   278: ifnull -> 311
    //   281: aload #19
    //   283: getfield q : Ljava/util/Map;
    //   286: invokeinterface size : ()I
    //   291: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   294: getfield field_1687 : Lnet/minecraft/class_638;
    //   297: invokevirtual method_18456 : ()Ljava/util/List;
    //   300: invokeinterface size : ()I
    //   305: bipush #8
    //   307: iadd
    //   308: if_icmpgt -> 314
    //   311: goto -> 335
    //   314: aload #19
    //   316: getfield q : Ljava/util/Map;
    //   319: invokeinterface keySet : ()Ljava/util/Set;
    //   324: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   329: invokeinterface removeIf : (Ljava/util/function/Predicate;)Z
    //   334: pop
    //   335: invokestatic currentTimeMillis : ()J
    //   338: lstore_3
    //   339: invokestatic getCamera : ()Lnet/minecraft/class_4184;
    //   342: dup
    //   343: astore #5
    //   345: ifnonnull -> 349
    //   348: return
    //   349: aload #5
    //   351: invokestatic getCameraPos : (Lnet/minecraft/class_4184;)Lnet/minecraft/class_243;
    //   354: dup
    //   355: astore #5
    //   357: getfield field_1352 : D
    //   360: dstore #7
    //   362: aload #5
    //   364: getfield field_1351 : D
    //   367: dstore #9
    //   369: aload #5
    //   371: getfield field_1350 : D
    //   374: dstore #11
    //   376: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   379: invokevirtual method_22683 : ()Lnet/minecraft/class_1041;
    //   382: invokevirtual method_4486 : ()I
    //   385: i2d
    //   386: ldc2_w 0.5
    //   389: dmul
    //   390: getstatic water/client/util/ProjectionUtil.projectionMatrix : Lorg/joml/Matrix4f;
    //   393: invokevirtual m00 : ()F
    //   396: invokestatic abs : (F)F
    //   399: f2d
    //   400: dmul
    //   401: ldc2_w 0.02500000037252903
    //   404: dmul
    //   405: dstore #13
    //   407: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   410: invokevirtual method_22683 : ()Lnet/minecraft/class_1041;
    //   413: invokevirtual method_4502 : ()I
    //   416: i2d
    //   417: ldc2_w 0.5
    //   420: dmul
    //   421: getstatic water/client/util/ProjectionUtil.projectionMatrix : Lorg/joml/Matrix4f;
    //   424: invokevirtual m11 : ()F
    //   427: invokestatic abs : (F)F
    //   430: f2d
    //   431: dmul
    //   432: ldc2_w 0.02500000037252903
    //   435: dmul
    //   436: dstore #15
    //   438: aload_0
    //   439: invokevirtual method_51448 : ()Lorg/joml/Matrix3x2fStack;
    //   442: astore #5
    //   444: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   447: getfield field_1687 : Lnet/minecraft/class_638;
    //   450: invokevirtual method_18456 : ()Ljava/util/List;
    //   453: invokeinterface iterator : ()Ljava/util/Iterator;
    //   458: astore #6
    //   460: aload #6
    //   462: invokeinterface hasNext : ()Z
    //   467: ifeq -> 2319
    //   470: aload #6
    //   472: invokeinterface next : ()Ljava/lang/Object;
    //   477: checkcast net/minecraft/class_1657
    //   480: astore #17
    //   482: aload_2
    //   483: aload #17
    //   485: invokevirtual shouldRenderFor : (Lnet/minecraft/class_1309;)Z
    //   488: ifeq -> 460
    //   491: fload_1
    //   492: f2d
    //   493: aload #17
    //   495: getfield field_6038 : D
    //   498: aload #17
    //   500: invokevirtual method_23317 : ()D
    //   503: invokestatic method_16436 : (DDD)D
    //   506: dstore #20
    //   508: fload_1
    //   509: f2d
    //   510: aload #17
    //   512: getfield field_5971 : D
    //   515: aload #17
    //   517: invokevirtual method_23318 : ()D
    //   520: invokestatic method_16436 : (DDD)D
    //   523: dstore #22
    //   525: fload_1
    //   526: f2d
    //   527: aload #17
    //   529: getfield field_5989 : D
    //   532: aload #17
    //   534: invokevirtual method_23321 : ()D
    //   537: invokestatic method_16436 : (DDD)D
    //   540: dstore #24
    //   542: dload #20
    //   544: dload #7
    //   546: dsub
    //   547: dstore #26
    //   549: dload #22
    //   551: dload #9
    //   553: dsub
    //   554: dstore #28
    //   556: dload #24
    //   558: dload #11
    //   560: dsub
    //   561: dstore #30
    //   563: dload #26
    //   565: dup2
    //   566: dmul
    //   567: dload #28
    //   569: dup2
    //   570: dmul
    //   571: dadd
    //   572: dload #30
    //   574: dup2
    //   575: dmul
    //   576: dadd
    //   577: ldc2_w 4096.0
    //   580: dcmpl
    //   581: ifgt -> 460
    //   584: aload_2
    //   585: aload #17
    //   587: lload_3
    //   588: lstore #34
    //   590: astore #26
    //   592: dup
    //   593: astore #19
    //   595: getfield q : Ljava/util/Map;
    //   598: aload #26
    //   600: invokevirtual method_5667 : ()Ljava/util/UUID;
    //   603: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   608: checkcast water/client/module/NameTags$a
    //   611: dup
    //   612: astore #36
    //   614: ifnull -> 633
    //   617: aload #36
    //   619: invokevirtual expiresAtMs : ()J
    //   622: lload #34
    //   624: lcmp
    //   625: ifle -> 633
    //   628: aload #36
    //   630: goto -> 1016
    //   633: aload #19
    //   635: aload #26
    //   637: invokevirtual buildNameLabel : (Lnet/minecraft/class_1309;)Lnet/minecraft/class_2561;
    //   640: astore #37
    //   642: aload #19
    //   644: aload #26
    //   646: invokevirtual buildItemEntries : (Lnet/minecraft/class_1309;)Ljava/util/List;
    //   649: astore #38
    //   651: new water/client/module/NameTags$a
    //   654: dup
    //   655: lload #34
    //   657: ldc2_w 125
    //   660: ladd
    //   661: aload #37
    //   663: dup
    //   664: ifnull -> 681
    //   667: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   670: getfield field_1772 : Lnet/minecraft/class_327;
    //   673: aload #37
    //   675: invokevirtual method_27525 : (Lnet/minecraft/class_5348;)I
    //   678: goto -> 682
    //   681: iconst_0
    //   682: aload #19
    //   684: aload #26
    //   686: astore #41
    //   688: getfield l : Lwater/client/setting/Setting;
    //   691: invokevirtual getValue : ()Ljava/lang/Object;
    //   694: checkcast java/lang/Boolean
    //   697: invokevirtual booleanValue : ()Z
    //   700: ifne -> 707
    //   703: aconst_null
    //   704: goto -> 954
    //   707: fconst_1
    //   708: aload #41
    //   710: invokevirtual method_6063 : ()F
    //   713: invokestatic max : (FF)F
    //   716: fstore #42
    //   718: aload #41
    //   720: invokevirtual method_6032 : ()F
    //   723: fconst_0
    //   724: fload #42
    //   726: invokestatic method_15363 : (FFF)F
    //   729: fstore #43
    //   731: fconst_0
    //   732: aload #41
    //   734: invokevirtual method_6067 : ()F
    //   737: invokestatic max : (FF)F
    //   740: fstore #44
    //   742: iconst_1
    //   743: fload #42
    //   745: fconst_2
    //   746: fdiv
    //   747: invokestatic method_15386 : (F)I
    //   750: invokestatic max : (II)I
    //   753: dup
    //   754: istore #27
    //   756: bipush #10
    //   758: if_icmple -> 788
    //   761: ldc_w 10.0
    //   764: iload #27
    //   766: i2f
    //   767: fdiv
    //   768: fstore #45
    //   770: fload #43
    //   772: fload #45
    //   774: fmul
    //   775: fstore #43
    //   777: fload #44
    //   779: fload #45
    //   781: fmul
    //   782: fstore #44
    //   784: bipush #10
    //   786: istore #27
    //   788: fload #43
    //   790: invokestatic round : (F)I
    //   793: iconst_0
    //   794: iload #27
    //   796: iconst_2
    //   797: imul
    //   798: invokestatic method_15340 : (III)I
    //   801: dup
    //   802: istore #45
    //   804: iconst_2
    //   805: idiv
    //   806: istore #46
    //   808: iload #45
    //   810: iconst_1
    //   811: iand
    //   812: ifeq -> 819
    //   815: iconst_1
    //   816: goto -> 820
    //   819: iconst_0
    //   820: istore #47
    //   822: iconst_0
    //   823: iload #27
    //   825: iload #46
    //   827: isub
    //   828: iload #47
    //   830: ifeq -> 837
    //   833: iconst_1
    //   834: goto -> 838
    //   837: iconst_0
    //   838: isub
    //   839: invokestatic max : (II)I
    //   842: istore #48
    //   844: iconst_0
    //   845: fload #44
    //   847: invokestatic round : (F)I
    //   850: invokestatic max : (II)I
    //   853: dup
    //   854: istore #49
    //   856: iconst_2
    //   857: idiv
    //   858: istore #50
    //   860: iload #49
    //   862: iconst_1
    //   863: iand
    //   864: ifeq -> 871
    //   867: iconst_1
    //   868: goto -> 872
    //   871: iconst_0
    //   872: istore #51
    //   874: iload #27
    //   876: iload #50
    //   878: iadd
    //   879: iload #51
    //   881: ifeq -> 888
    //   884: iconst_1
    //   885: goto -> 889
    //   888: iconst_0
    //   889: iadd
    //   890: istore #52
    //   892: iload #46
    //   894: ifgt -> 921
    //   897: iload #47
    //   899: ifne -> 921
    //   902: iload #50
    //   904: ifgt -> 921
    //   907: iload #51
    //   909: ifne -> 921
    //   912: iload #48
    //   914: ifgt -> 921
    //   917: aconst_null
    //   918: goto -> 954
    //   921: iload #52
    //   923: iconst_1
    //   924: isub
    //   925: bipush #8
    //   927: imul
    //   928: bipush #9
    //   930: iadd
    //   931: istore #53
    //   933: new water/client/module/NameTags$b
    //   936: dup
    //   937: iload #27
    //   939: iload #46
    //   941: iload #47
    //   943: iload #48
    //   945: iload #50
    //   947: iload #51
    //   949: iload #53
    //   951: invokespecial <init> : (IIZIIZI)V
    //   954: aload #38
    //   956: dup
    //   957: invokeinterface isEmpty : ()Z
    //   962: ifeq -> 969
    //   965: iconst_0
    //   966: goto -> 991
    //   969: aload #38
    //   971: invokeinterface size : ()I
    //   976: bipush #16
    //   978: imul
    //   979: aload #38
    //   981: invokeinterface size : ()I
    //   986: iconst_1
    //   987: isub
    //   988: iconst_2
    //   989: imul
    //   990: iadd
    //   991: invokespecial <init> : (JLnet/minecraft/class_2561;ILwater/client/module/NameTags$b;Ljava/util/List;I)V
    //   994: astore #39
    //   996: aload #19
    //   998: getfield q : Ljava/util/Map;
    //   1001: aload #26
    //   1003: invokevirtual method_5667 : ()Ljava/util/UUID;
    //   1006: aload #39
    //   1008: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1013: pop
    //   1014: aload #39
    //   1016: dup
    //   1017: astore #18
    //   1019: dup
    //   1020: astore #19
    //   1022: getfield a : Lnet/minecraft/class_2561;
    //   1025: ifnonnull -> 1053
    //   1028: aload #19
    //   1030: getfield b : Lwater/client/module/NameTags$b;
    //   1033: ifnonnull -> 1053
    //   1036: aload #19
    //   1038: getfield c : Ljava/util/List;
    //   1041: invokeinterface isEmpty : ()Z
    //   1046: ifeq -> 1053
    //   1049: iconst_1
    //   1050: goto -> 1054
    //   1053: iconst_0
    //   1054: ifne -> 460
    //   1057: ldc2_w 0.35
    //   1060: aload #17
    //   1062: invokevirtual method_17681 : ()F
    //   1065: f2d
    //   1066: ldc2_w 0.5
    //   1069: dmul
    //   1070: invokestatic max : (DD)D
    //   1073: dstore #32
    //   1075: dload #20
    //   1077: dload #32
    //   1079: dsub
    //   1080: dload #22
    //   1082: dload #24
    //   1084: dload #32
    //   1086: dsub
    //   1087: dload #20
    //   1089: dload #32
    //   1091: dadd
    //   1092: dload #22
    //   1094: aload #17
    //   1096: invokevirtual method_17682 : ()F
    //   1099: f2d
    //   1100: dadd
    //   1101: ldc2_w 1.25
    //   1104: dadd
    //   1105: dload #24
    //   1107: dload #32
    //   1109: dadd
    //   1110: invokestatic isWorldBoxVisible : (DDDDDD)Z
    //   1113: ifeq -> 460
    //   1116: aload_2
    //   1117: aload #17
    //   1119: dload #20
    //   1121: dload #22
    //   1123: dload #24
    //   1125: dload #13
    //   1127: dload #15
    //   1129: dstore #43
    //   1131: dstore #41
    //   1133: dstore #39
    //   1135: dstore #37
    //   1137: dstore #35
    //   1139: astore #26
    //   1141: astore #19
    //   1143: aload #26
    //   1145: invokevirtual method_56072 : ()Lnet/minecraft/class_9066;
    //   1148: getstatic net/minecraft/class_9064.field_47745 : Lnet/minecraft/class_9064;
    //   1151: iconst_0
    //   1152: aload #26
    //   1154: fload_1
    //   1155: invokevirtual method_61415 : (F)F
    //   1158: invokevirtual method_55675 : (Lnet/minecraft/class_9064;IF)Lnet/minecraft/class_243;
    //   1161: dup
    //   1162: astore #27
    //   1164: ifnonnull -> 1197
    //   1167: dload #35
    //   1169: dstore #45
    //   1171: dload #37
    //   1173: aload #26
    //   1175: invokevirtual method_17682 : ()F
    //   1178: f2d
    //   1179: dadd
    //   1180: ldc2_w 0.5
    //   1183: dadd
    //   1184: ldc2_w 0.62
    //   1187: dadd
    //   1188: dstore #47
    //   1190: dload #39
    //   1192: dstore #49
    //   1194: goto -> 1231
    //   1197: dload #35
    //   1199: aload #27
    //   1201: getfield field_1352 : D
    //   1204: dadd
    //   1205: dstore #45
    //   1207: dload #37
    //   1209: aload #27
    //   1211: getfield field_1351 : D
    //   1214: dadd
    //   1215: ldc2_w 0.62
    //   1218: dadd
    //   1219: dstore #47
    //   1221: dload #39
    //   1223: aload #27
    //   1225: getfield field_1350 : D
    //   1228: dadd
    //   1229: dstore #49
    //   1231: getstatic water/client/util/ProjectionUtil.modelViewMatrix : Lorg/joml/Matrix4f;
    //   1234: getstatic water/client/util/ProjectionUtil.projectionMatrix : Lorg/joml/Matrix4f;
    //   1237: dload #45
    //   1239: dload #47
    //   1241: dload #49
    //   1243: aload #19
    //   1245: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1248: invokestatic projectToScreen : (Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;DDDLwater/client/util/ProjectionUtil$a;)Z
    //   1251: ifeq -> 1365
    //   1254: aload #19
    //   1256: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1259: getfield visible : Z
    //   1262: ifeq -> 1304
    //   1265: aload #19
    //   1267: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1270: getfield z : D
    //   1273: dconst_0
    //   1274: dcmpg
    //   1275: iflt -> 1304
    //   1278: aload #19
    //   1280: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1283: getfield z : D
    //   1286: dconst_1
    //   1287: dcmpl
    //   1288: ifgt -> 1304
    //   1291: aload #19
    //   1293: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1296: getfield w : D
    //   1299: dconst_0
    //   1300: dcmpg
    //   1301: ifgt -> 1308
    //   1304: fconst_0
    //   1305: goto -> 1366
    //   1308: dload #41
    //   1310: aload #19
    //   1312: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1315: getfield w : D
    //   1318: ddiv
    //   1319: dstore #51
    //   1321: dload #43
    //   1323: aload #19
    //   1325: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1328: getfield w : D
    //   1331: ddiv
    //   1332: dstore #53
    //   1334: dload #51
    //   1336: dload #53
    //   1338: dadd
    //   1339: ldc2_w 0.5
    //   1342: dmul
    //   1343: d2f
    //   1344: dup
    //   1345: fstore #17
    //   1347: invokestatic isFinite : (F)Z
    //   1350: ifeq -> 1365
    //   1353: fload #17
    //   1355: fconst_0
    //   1356: fcmpl
    //   1357: ifle -> 1365
    //   1360: fload #17
    //   1362: goto -> 1366
    //   1365: fconst_0
    //   1366: dup
    //   1367: fstore #17
    //   1369: fconst_0
    //   1370: fcmpg
    //   1371: ifle -> 460
    //   1374: aload #5
    //   1376: invokevirtual pushMatrix : ()Lorg/joml/Matrix3x2fStack;
    //   1379: pop
    //   1380: aload #5
    //   1382: aload_2
    //   1383: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1386: getfield x : D
    //   1389: d2f
    //   1390: aload_2
    //   1391: getfield r : Lwater/client/util/ProjectionUtil$a;
    //   1394: getfield y : D
    //   1397: d2f
    //   1398: fload #17
    //   1400: fstore #35
    //   1402: fstore #34
    //   1404: fstore #26
    //   1406: dup
    //   1407: astore #19
    //   1409: fload #26
    //   1411: fload #34
    //   1413: invokevirtual translate : (FF)Lorg/joml/Matrix3x2f;
    //   1416: pop
    //   1417: aload #19
    //   1419: fload #35
    //   1421: dup
    //   1422: invokevirtual scale : (FF)Lorg/joml/Matrix3x2f;
    //   1425: pop
    //   1426: aload_2
    //   1427: getfield p : Lwater/client/setting/Setting;
    //   1430: invokevirtual getValue : ()Ljava/lang/Object;
    //   1433: checkcast java/lang/Boolean
    //   1436: invokevirtual booleanValue : ()Z
    //   1439: ifeq -> 1791
    //   1442: aload_0
    //   1443: aload #18
    //   1445: astore #26
    //   1447: astore #19
    //   1449: aload #26
    //   1451: invokevirtual nameLabel : ()Lnet/minecraft/class_2561;
    //   1454: ifnull -> 1461
    //   1457: iconst_1
    //   1458: goto -> 1462
    //   1461: iconst_0
    //   1462: istore #34
    //   1464: aload #26
    //   1466: invokevirtual healthData : ()Lwater/client/module/NameTags$b;
    //   1469: ifnull -> 1476
    //   1472: iconst_1
    //   1473: goto -> 1477
    //   1476: iconst_0
    //   1477: istore #35
    //   1479: aload #26
    //   1481: invokevirtual items : ()Ljava/util/List;
    //   1484: invokeinterface isEmpty : ()Z
    //   1489: ifne -> 1496
    //   1492: iconst_1
    //   1493: goto -> 1497
    //   1496: iconst_0
    //   1497: istore #36
    //   1499: iload #34
    //   1501: ifne -> 1514
    //   1504: iload #35
    //   1506: ifne -> 1514
    //   1509: iload #36
    //   1511: ifeq -> 1791
    //   1514: iload #34
    //   1516: ifeq -> 1524
    //   1519: bipush #10
    //   1521: goto -> 1525
    //   1524: iconst_0
    //   1525: istore #37
    //   1527: iload #35
    //   1529: ifeq -> 1537
    //   1532: bipush #34
    //   1534: goto -> 1548
    //   1537: iload #34
    //   1539: ifeq -> 1547
    //   1542: bipush #16
    //   1544: goto -> 1548
    //   1547: iconst_0
    //   1548: istore #38
    //   1550: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   1553: getfield field_1772 : Lnet/minecraft/class_327;
    //   1556: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1559: pop
    //   1560: ldc_w 3.4028235E38
    //   1563: fstore #40
    //   1565: ldc_w -3.4028235E38
    //   1568: fstore #41
    //   1570: fconst_0
    //   1571: fstore #42
    //   1573: iload #34
    //   1575: ifeq -> 1610
    //   1578: ldc_w 3.4028235E38
    //   1581: fconst_0
    //   1582: invokestatic min : (FF)F
    //   1585: fstore #40
    //   1587: ldc_w -3.4028235E38
    //   1590: ldc_w 9.0
    //   1593: invokestatic max : (FF)F
    //   1596: fstore #41
    //   1598: fconst_0
    //   1599: aload #26
    //   1601: invokevirtual nameWidth : ()I
    //   1604: i2f
    //   1605: invokestatic max : (FF)F
    //   1608: fstore #42
    //   1610: iload #35
    //   1612: ifeq -> 1656
    //   1615: fload #40
    //   1617: iload #37
    //   1619: ineg
    //   1620: i2f
    //   1621: invokestatic min : (FF)F
    //   1624: fstore #40
    //   1626: fload #41
    //   1628: iload #37
    //   1630: ineg
    //   1631: bipush #9
    //   1633: iadd
    //   1634: i2f
    //   1635: invokestatic max : (FF)F
    //   1638: fstore #41
    //   1640: fload #42
    //   1642: aload #26
    //   1644: invokevirtual healthData : ()Lwater/client/module/NameTags$b;
    //   1647: invokevirtual totalWidth : ()I
    //   1650: i2f
    //   1651: invokestatic max : (FF)F
    //   1654: fstore #42
    //   1656: iload #36
    //   1658: ifeq -> 1699
    //   1661: fload #40
    //   1663: iload #38
    //   1665: ineg
    //   1666: i2f
    //   1667: invokestatic min : (FF)F
    //   1670: fstore #40
    //   1672: fload #41
    //   1674: iload #38
    //   1676: ineg
    //   1677: bipush #16
    //   1679: iadd
    //   1680: i2f
    //   1681: invokestatic max : (FF)F
    //   1684: fstore #41
    //   1686: fload #42
    //   1688: aload #26
    //   1690: invokevirtual itemRowWidth : ()I
    //   1693: i2f
    //   1694: invokestatic max : (FF)F
    //   1697: fstore #42
    //   1699: fload #42
    //   1701: ldc_w 6.0
    //   1704: fadd
    //   1705: fstore #43
    //   1707: fload #41
    //   1709: fload #40
    //   1711: fsub
    //   1712: ldc_w 4.0
    //   1715: fadd
    //   1716: fstore #44
    //   1718: fload #43
    //   1720: fconst_2
    //   1721: fdiv
    //   1722: fneg
    //   1723: fstore #27
    //   1725: fload #40
    //   1727: fconst_2
    //   1728: fsub
    //   1729: fstore #45
    //   1731: invokestatic getBackgroundARGB : ()I
    //   1734: sipush #150
    //   1737: invokestatic a : (II)I
    //   1740: istore #46
    //   1742: invokestatic getAccentARGB : ()I
    //   1745: bipush #90
    //   1747: invokestatic a : (II)I
    //   1750: istore #47
    //   1752: aload #19
    //   1754: fload #27
    //   1756: fload #45
    //   1758: fload #43
    //   1760: fload #44
    //   1762: ldc_w 3.0
    //   1765: iload #46
    //   1767: iconst_0
    //   1768: invokestatic drawRoundedRect : (Lnet/minecraft/class_332;FFFFFIZ)V
    //   1771: aload #19
    //   1773: fload #27
    //   1775: fload #45
    //   1777: fload #43
    //   1779: fload #44
    //   1781: ldc_w 3.0
    //   1784: fconst_1
    //   1785: iload #47
    //   1787: iconst_0
    //   1788: invokestatic drawOutline : (Lnet/minecraft/class_332;FFFFFFIZ)V
    //   1791: aload_0
    //   1792: aload #18
    //   1794: invokevirtual nameLabel : ()Lnet/minecraft/class_2561;
    //   1797: aload #18
    //   1799: invokevirtual nameWidth : ()I
    //   1802: istore #34
    //   1804: astore #26
    //   1806: astore #19
    //   1808: aload #26
    //   1810: ifnull -> 1838
    //   1813: iload #34
    //   1815: iconst_2
    //   1816: idiv
    //   1817: ineg
    //   1818: istore #37
    //   1820: aload #19
    //   1822: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   1825: getfield field_1772 : Lnet/minecraft/class_327;
    //   1828: aload #26
    //   1830: iload #37
    //   1832: iconst_0
    //   1833: iconst_m1
    //   1834: iconst_0
    //   1835: invokevirtual method_51439 : (Lnet/minecraft/class_327;Lnet/minecraft/class_2561;IIIZ)V
    //   1838: aload_0
    //   1839: aload #18
    //   1841: invokevirtual healthData : ()Lwater/client/module/NameTags$b;
    //   1844: aload #18
    //   1846: invokevirtual nameLabel : ()Lnet/minecraft/class_2561;
    //   1849: ifnull -> 1857
    //   1852: bipush #10
    //   1854: goto -> 1858
    //   1857: iconst_0
    //   1858: istore #34
    //   1860: astore #26
    //   1862: astore #19
    //   1864: aload #26
    //   1866: ifnull -> 2145
    //   1869: aload #26
    //   1871: invokevirtual totalWidth : ()I
    //   1874: iconst_2
    //   1875: idiv
    //   1876: ineg
    //   1877: istore #35
    //   1879: iload #34
    //   1881: ineg
    //   1882: istore #36
    //   1884: iconst_0
    //   1885: istore #37
    //   1887: iload #37
    //   1889: aload #26
    //   1891: invokevirtual baseHeartCount : ()I
    //   1894: if_icmpge -> 1925
    //   1897: iload #35
    //   1899: iload #37
    //   1901: bipush #8
    //   1903: imul
    //   1904: iadd
    //   1905: istore #38
    //   1907: aload #19
    //   1909: getstatic water/client/module/NameTags.a : Lnet/minecraft/class_2960;
    //   1912: iload #38
    //   1914: iload #36
    //   1916: invokestatic a : (Lnet/minecraft/class_332;Lnet/minecraft/class_2960;II)V
    //   1919: iinc #37, 1
    //   1922: goto -> 1887
    //   1925: iconst_0
    //   1926: istore #37
    //   1928: iload #37
    //   1930: aload #26
    //   1932: invokevirtual fullHearts : ()I
    //   1935: if_icmpge -> 1966
    //   1938: iload #35
    //   1940: iload #37
    //   1942: bipush #8
    //   1944: imul
    //   1945: iadd
    //   1946: istore #38
    //   1948: aload #19
    //   1950: getstatic water/client/module/NameTags.d : Lnet/minecraft/class_2960;
    //   1953: iload #38
    //   1955: iload #36
    //   1957: invokestatic a : (Lnet/minecraft/class_332;Lnet/minecraft/class_2960;II)V
    //   1960: iinc #37, 1
    //   1963: goto -> 1928
    //   1966: aload #26
    //   1968: invokevirtual halfHeart : ()Z
    //   1971: ifeq -> 1999
    //   1974: iload #35
    //   1976: aload #26
    //   1978: invokevirtual fullHearts : ()I
    //   1981: bipush #8
    //   1983: imul
    //   1984: iadd
    //   1985: istore #37
    //   1987: aload #19
    //   1989: getstatic water/client/module/NameTags.e : Lnet/minecraft/class_2960;
    //   1992: iload #37
    //   1994: iload #36
    //   1996: invokestatic a : (Lnet/minecraft/class_332;Lnet/minecraft/class_2960;II)V
    //   1999: iload #35
    //   2001: aload #26
    //   2003: invokevirtual baseHeartCount : ()I
    //   2006: bipush #8
    //   2008: imul
    //   2009: iadd
    //   2010: istore #37
    //   2012: aload #26
    //   2014: invokevirtual absorptionFullHearts : ()I
    //   2017: aload #26
    //   2019: invokevirtual absorptionHalfHeart : ()Z
    //   2022: ifeq -> 2029
    //   2025: iconst_1
    //   2026: goto -> 2030
    //   2029: iconst_0
    //   2030: iadd
    //   2031: istore #38
    //   2033: iconst_0
    //   2034: istore #39
    //   2036: iload #39
    //   2038: iload #38
    //   2040: if_icmpge -> 2071
    //   2043: iload #37
    //   2045: iload #39
    //   2047: bipush #8
    //   2049: imul
    //   2050: iadd
    //   2051: istore #40
    //   2053: aload #19
    //   2055: getstatic water/client/module/NameTags.a : Lnet/minecraft/class_2960;
    //   2058: iload #40
    //   2060: iload #36
    //   2062: invokestatic a : (Lnet/minecraft/class_332;Lnet/minecraft/class_2960;II)V
    //   2065: iinc #39, 1
    //   2068: goto -> 2036
    //   2071: iconst_0
    //   2072: istore #39
    //   2074: iload #39
    //   2076: aload #26
    //   2078: invokevirtual absorptionFullHearts : ()I
    //   2081: if_icmpge -> 2112
    //   2084: iload #37
    //   2086: iload #39
    //   2088: bipush #8
    //   2090: imul
    //   2091: iadd
    //   2092: istore #40
    //   2094: aload #19
    //   2096: getstatic water/client/module/NameTags.f : Lnet/minecraft/class_2960;
    //   2099: iload #40
    //   2101: iload #36
    //   2103: invokestatic a : (Lnet/minecraft/class_332;Lnet/minecraft/class_2960;II)V
    //   2106: iinc #39, 1
    //   2109: goto -> 2074
    //   2112: aload #26
    //   2114: invokevirtual absorptionHalfHeart : ()Z
    //   2117: ifeq -> 2145
    //   2120: iload #37
    //   2122: aload #26
    //   2124: invokevirtual absorptionFullHearts : ()I
    //   2127: bipush #8
    //   2129: imul
    //   2130: iadd
    //   2131: istore #39
    //   2133: aload #19
    //   2135: getstatic water/client/module/NameTags.g : Lnet/minecraft/class_2960;
    //   2138: iload #39
    //   2140: iload #36
    //   2142: invokestatic a : (Lnet/minecraft/class_332;Lnet/minecraft/class_2960;II)V
    //   2145: aload_0
    //   2146: aload #18
    //   2148: invokevirtual items : ()Ljava/util/List;
    //   2151: aload #18
    //   2153: invokevirtual itemRowWidth : ()I
    //   2156: aload #18
    //   2158: invokevirtual nameLabel : ()Lnet/minecraft/class_2561;
    //   2161: ifnull -> 2168
    //   2164: iconst_1
    //   2165: goto -> 2169
    //   2168: iconst_0
    //   2169: aload #18
    //   2171: invokevirtual healthData : ()Lwater/client/module/NameTags$b;
    //   2174: ifnull -> 2181
    //   2177: iconst_1
    //   2178: goto -> 2182
    //   2181: iconst_0
    //   2182: istore #36
    //   2184: istore #35
    //   2186: istore #34
    //   2188: astore #26
    //   2190: astore #19
    //   2192: aload #26
    //   2194: invokeinterface isEmpty : ()Z
    //   2199: ifne -> 2310
    //   2202: iload #34
    //   2204: iconst_2
    //   2205: idiv
    //   2206: ineg
    //   2207: istore #37
    //   2209: iload #36
    //   2211: ifeq -> 2219
    //   2214: bipush #34
    //   2216: goto -> 2230
    //   2219: iload #35
    //   2221: ifeq -> 2229
    //   2224: bipush #16
    //   2226: goto -> 2230
    //   2229: iconst_0
    //   2230: ineg
    //   2231: istore #39
    //   2233: iconst_0
    //   2234: istore #40
    //   2236: iload #40
    //   2238: aload #26
    //   2240: invokeinterface size : ()I
    //   2245: if_icmpge -> 2310
    //   2248: aload #26
    //   2250: iload #40
    //   2252: invokeinterface get : (I)Ljava/lang/Object;
    //   2257: checkcast water/client/util/LabelUtil$a
    //   2260: invokevirtual stack : ()Lnet/minecraft/class_1799;
    //   2263: astore #41
    //   2265: iload #37
    //   2267: iload #40
    //   2269: bipush #18
    //   2271: imul
    //   2272: iadd
    //   2273: istore #42
    //   2275: aload #19
    //   2277: aload #41
    //   2279: iload #42
    //   2281: iload #39
    //   2283: invokevirtual method_51427 : (Lnet/minecraft/class_1799;II)V
    //   2286: aload #19
    //   2288: getstatic water/client/module/NameTags.mc : Lnet/minecraft/class_310;
    //   2291: getfield field_1772 : Lnet/minecraft/class_327;
    //   2294: aload #41
    //   2296: iload #42
    //   2298: iload #39
    //   2300: aconst_null
    //   2301: invokevirtual method_51432 : (Lnet/minecraft/class_327;Lnet/minecraft/class_1799;IILjava/lang/String;)V
    //   2304: iinc #40, 1
    //   2307: goto -> 2236
    //   2310: aload #5
    //   2312: invokevirtual popMatrix : ()Lorg/joml/Matrix3x2fStack;
    //   2315: pop
    //   2316: goto -> 460
    //   2319: return
  }
  
  private static int a(int paramInt1, int paramInt2) {
    return (paramInt2 & 0xFF) << 24 | paramInt1 & 0xFFFFFF;
  }
  
  public final boolean shouldRenderFor(class_1309 paramclass_1309) {
    return (!paramclass_1309.method_5805() || paramclass_1309 instanceof net.minecraft.class_1531 || !(paramclass_1309 instanceof class_1657)) ? false : ((paramclass_1309 != mc.field_1724 && paramclass_1309.method_5756((class_1657)mc.field_1724)) ? false : ((paramclass_1309 == mc.field_1724) ? ((((Boolean)this.i.getValue()).booleanValue() && (!mc.field_1690.method_31044().method_31034() || (SearchRenderer.instance != null && SearchRenderer.instance.isEnabled())))) : true));
  }
  
  public final boolean shouldRenderForState(class_1309 paramclass_1309, double paramDouble) {
    return (!shouldRenderFor(paramclass_1309) || c()) ? false : ((paramDouble <= 4096.0D));
  }
  
  public final void onEnable() {
    this.q.clear();
    this.s = Integer.MIN_VALUE;
  }
  
  public final void onDisable() {
    this.q.clear();
  }
  
  public final void onTick() {}
  
  public final class_2561 buildNameLabel(class_1309 paramclass_1309) {
    class_5250 class_5250 = class_2561.method_43473();
    boolean bool = false;
    if (((Boolean)this.j.getValue()).booleanValue()) {
      class_5250.method_10852((class_2561)class_2561.method_43470("| ").method_27692(class_124.field_1062));
      class_5250.method_10852((class_2561)paramclass_1309.method_5476().method_27661().method_27692(class_124.field_1068));
      bool = true;
    } 
    if (((Boolean)this.k.getValue()).booleanValue() && paramclass_1309 instanceof class_1657) {
      class_1657 class_1657 = (class_1657)paramclass_1309;
      class_640 class_640;
      byte b;
      if (b = (mc.method_1562() != null && (class_640 = mc.method_1562().method_2871(class_1657.method_5667())) != null) ? class_640.method_2959() : -1) {
        if (bool)
          class_5250.method_10852((class_2561)class_2561.method_43470(" ").method_27692(class_124.field_1080)); 
        class_5250.method_10852((class_2561)class_2561.method_43470("[").method_27692(class_124.field_1063));
        class_5250.method_10852((class_2561)class_2561.method_43470("" + b + " ms").method_27692((b < 75) ? class_124.field_1060 : ((b < '') ? class_124.field_1054 : class_124.field_1061)));
        class_5250.method_10852((class_2561)class_2561.method_43470("]").method_27692(class_124.field_1063));
        bool = true;
      } 
    } 
    float f;
    if (((Boolean)this.l.getValue()).booleanValue() && (f = Math.max(0.0F, paramclass_1309.method_6067())) > 0.0F) {
      int i = Math.max(1, class_3532.method_15386(f));
      if (bool)
        class_5250.method_10852((class_2561)class_2561.method_43470(" ").method_27692(class_124.field_1080)); 
      class_5250.method_10852((class_2561)class_2561.method_43470("+" + i).method_27692(class_124.field_1065));
      bool = true;
    } 
    return (class_2561)(bool ? class_5250 : null);
  }
  
  public final List<LabelUtil.a> buildItemEntries(class_1309 paramclass_1309) {
    ArrayList<LabelUtil.a> arrayList = new ArrayList(6);
    if (((Boolean)this.n.getValue()).booleanValue())
      a(arrayList, paramclass_1309.method_6079()); 
    if (((Boolean)this.o.getValue()).booleanValue()) {
      a(arrayList, paramclass_1309.method_6118(class_1304.field_6166));
      a(arrayList, paramclass_1309.method_6118(class_1304.field_6172));
      a(arrayList, paramclass_1309.method_6118(class_1304.field_6174));
      a(arrayList, paramclass_1309.method_6118(class_1304.field_6169));
    } 
    if (((Boolean)this.m.getValue()).booleanValue())
      a(arrayList, paramclass_1309.method_6047()); 
    return arrayList;
  }
  
  private static void a(List<LabelUtil.a> paramList, class_1799 paramclass_1799) {
    if (paramclass_1799 == null || paramclass_1799.method_7960())
      return; 
    paramList.add(new LabelUtil.a(paramclass_1799.method_7972()));
  }
  
  private static void a(class_332 paramclass_332, class_2960 paramclass_2960, int paramInt1, int paramInt2) {
    paramclass_332.method_52706(class_10799.field_56883, paramclass_2960, paramInt1, paramInt2, 9, 9);
  }
  
  private static boolean c() {
    return mc.field_1755 instanceof com.water.gui.ClickGUI;
  }
  
  public static String a() {
    return "5";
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
  
  private static final class a extends Record {
    private final long d;
    
    final class_2561 a;
    
    private final int e;
    
    final NameTags.b b;
    
    final List<LabelUtil.a> c;
    
    private final int f;
    
    a(long param1Long, class_2561 param1class_2561, int param1Int1, NameTags.b param1b, List<LabelUtil.a> param1List, int param1Int2) {
      this.d = param1Long;
      this.a = param1class_2561;
      this.e = param1Int1;
      this.b = param1b;
      this.c = param1List;
      this.f = param1Int2;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/NameTags$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/NameTags$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/NameTags$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final long expiresAtMs() {
      return this.d;
    }
    
    public final class_2561 nameLabel() {
      return this.a;
    }
    
    public final int nameWidth() {
      return this.e;
    }
    
    public final NameTags.b healthData() {
      return this.b;
    }
    
    public final List<LabelUtil.a> items() {
      return this.c;
    }
    
    public final int itemRowWidth() {
      return this.f;
    }
  }
  
  private static final class b extends Record {
    private final int a;
    
    private final int b;
    
    private final boolean c;
    
    private final int d;
    
    private final int e;
    
    private final boolean f;
    
    private final int g;
    
    b(int param1Int1, int param1Int2, boolean param1Boolean1, int param1Int3, int param1Int4, boolean param1Boolean2, int param1Int5) {
      this.a = param1Int1;
      this.b = param1Int2;
      this.c = param1Boolean1;
      this.d = param1Int3;
      this.e = param1Int4;
      this.f = param1Boolean2;
      this.g = param1Int5;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/NameTags$b;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/NameTags$b;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/NameTags$b;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final int baseHeartCount() {
      return this.a;
    }
    
    public final int fullHearts() {
      return this.b;
    }
    
    public final boolean halfHeart() {
      return this.c;
    }
    
    public final int emptyHearts() {
      return this.d;
    }
    
    public final int absorptionFullHearts() {
      return this.e;
    }
    
    public final boolean absorptionHalfHeart() {
      return this.f;
    }
    
    public final int totalWidth() {
      return this.g;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\NameTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */