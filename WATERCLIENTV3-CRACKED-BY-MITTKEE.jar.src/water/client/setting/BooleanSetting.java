package water.client.setting;

import com.water.module.Category;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_8646;
import water.client.Module;

public final class BooleanSetting extends Module {
  private static BooleanSetting a;
  
  private final Setting<String> d = new Setting<>("Money", "0");
  
  private final Setting<String> e = new Setting<>("Shards", "0");
  
  private final Setting<String> f = new Setting<>("Kills", "0");
  
  private final Setting<String> g = new Setting<>("Deaths", "0");
  
  private final Setting<String> h = new Setting<>("Playtime", "0m");
  
  private final Random i = new Random();
  
  private class_266 j;
  
  private String k;
  
  private class_266 l;
  
  private a m;
  
  private Object n;
  
  private String o = "";
  
  private boolean p;
  
  private long q = 0L;
  
  public static BooleanSetting getInstance() {
    return a;
  }
  
  public BooleanSetting() {
    super("FakeStats", Category.DONUT);
    a = this;
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
  }
  
  public final void onEnable() {
    this.n = mc.field_1687;
    this.j = null;
    this.k = null;
    this.l = null;
    this.o = "";
    BooleanSetting booleanSetting;
    (booleanSetting = this).d.setValue(a(booleanSetting.a(10000L, 5000000000L)));
    booleanSetting.e.setValue(a(booleanSetting.a(0L, 2500000L)));
    booleanSetting.f.setValue(String.valueOf(booleanSetting.a(0L, 2000L)));
    booleanSetting.g.setValue(String.valueOf(booleanSetting.a(0L, 1000L)));
    long l1;
    long l2;
    long l3 = (l2 = (l1 = booleanSetting.a(0L, 15552000L)) / 3600L) / 24L;
    long l4 = l2 % 24L;
    long l5 = l1 % 3600L / 60L;
    booleanSetting.h.setValue((l3 > 0L) ? String.format(Locale.US, "%dd %dh", new Object[] { Long.valueOf(l3), Long.valueOf(l4) }) : ((l2 > 0L) ? String.format(Locale.US, "%dh %dm", new Object[] { Long.valueOf(l2), Long.valueOf(l5) }) : String.format(Locale.US, "%dm", new Object[] { Long.valueOf(l5) })));
    (booleanSetting = this).m = new a(a(booleanSetting.d.getValue(), "0"), a(booleanSetting.e.getValue(), "0"), a(booleanSetting.f.getValue(), "0"), a(booleanSetting.g.getValue(), "0"), a(booleanSetting.h.getValue(), "0m"));
    booleanSetting.p = true;
    this.p = true;
  }
  
  public final void onDisable() {
    this.n = null;
    this.o = "";
    this.p = false;
    class_266 class_2661 = this.j;
    class_266 class_2662 = this.l;
    this.j = null;
    this.k = null;
    this.l = null;
    if (mc.field_1687 != null) {
      class_269 class_269 = mc.field_1687.method_8428();
      try {
        if (class_2662 != null)
          class_269.method_1194(class_2662); 
        if (class_2661 != null && class_269.method_1151().contains(class_2661))
          class_269.method_1158(class_8646.field_45157, class_2661); 
        return;
      } catch (Exception exception) {}
    } 
  }
  
  public final void onTick() {
    // Byte code:
    //   0: getstatic water/client/setting/BooleanSetting.mc : Lnet/minecraft/class_310;
    //   3: getfield field_1687 : Lnet/minecraft/class_638;
    //   6: ifnonnull -> 36
    //   9: aload_0
    //   10: aconst_null
    //   11: putfield j : Lnet/minecraft/class_266;
    //   14: aload_0
    //   15: aconst_null
    //   16: putfield k : Ljava/lang/String;
    //   19: aload_0
    //   20: aconst_null
    //   21: putfield l : Lnet/minecraft/class_266;
    //   24: aload_0
    //   25: aconst_null
    //   26: putfield n : Ljava/lang/Object;
    //   29: aload_0
    //   30: ldc ''
    //   32: putfield o : Ljava/lang/String;
    //   35: return
    //   36: getstatic water/client/setting/BooleanSetting.mc : Lnet/minecraft/class_310;
    //   39: getfield field_1687 : Lnet/minecraft/class_638;
    //   42: aload_0
    //   43: getfield n : Ljava/lang/Object;
    //   46: if_acmpeq -> 85
    //   49: aload_0
    //   50: aconst_null
    //   51: putfield j : Lnet/minecraft/class_266;
    //   54: aload_0
    //   55: aconst_null
    //   56: putfield k : Ljava/lang/String;
    //   59: aload_0
    //   60: aconst_null
    //   61: putfield l : Lnet/minecraft/class_266;
    //   64: aload_0
    //   65: ldc ''
    //   67: putfield o : Ljava/lang/String;
    //   70: aload_0
    //   71: getstatic water/client/setting/BooleanSetting.mc : Lnet/minecraft/class_310;
    //   74: getfield field_1687 : Lnet/minecraft/class_638;
    //   77: putfield n : Ljava/lang/Object;
    //   80: aload_0
    //   81: iconst_1
    //   82: putfield p : Z
    //   85: aload_0
    //   86: invokevirtual a : ()V
    //   89: aload_0
    //   90: getfield j : Lnet/minecraft/class_266;
    //   93: ifnonnull -> 97
    //   96: return
    //   97: getstatic water/client/setting/BooleanSetting.mc : Lnet/minecraft/class_310;
    //   100: getfield field_1687 : Lnet/minecraft/class_638;
    //   103: invokevirtual method_8428 : ()Lnet/minecraft/class_269;
    //   106: dup
    //   107: astore_1
    //   108: invokevirtual method_1151 : ()Ljava/util/Collection;
    //   111: aload_0
    //   112: getfield j : Lnet/minecraft/class_266;
    //   115: invokeinterface contains : (Ljava/lang/Object;)Z
    //   120: ifne -> 140
    //   123: aload_0
    //   124: aconst_null
    //   125: putfield j : Lnet/minecraft/class_266;
    //   128: aload_0
    //   129: invokevirtual a : ()V
    //   132: aload_0
    //   133: getfield j : Lnet/minecraft/class_266;
    //   136: ifnonnull -> 140
    //   139: return
    //   140: aload_0
    //   141: aload_1
    //   142: aload_0
    //   143: getfield j : Lnet/minecraft/class_266;
    //   146: astore_2
    //   147: astore #4
    //   149: astore_3
    //   150: new java/util/ArrayList
    //   153: dup
    //   154: invokespecial <init> : ()V
    //   157: astore #6
    //   159: new java/util/ArrayList
    //   162: dup
    //   163: aload #4
    //   165: aload_2
    //   166: invokevirtual method_1184 : (Lnet/minecraft/class_266;)Ljava/util/Collection;
    //   169: invokespecial <init> : (Ljava/util/Collection;)V
    //   172: dup
    //   173: astore #7
    //   175: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   180: invokeinterface removeIf : (Ljava/util/function/Predicate;)Z
    //   185: pop
    //   186: aload #7
    //   188: <illegal opcode> applyAsInt : ()Ljava/util/function/ToIntFunction;
    //   193: invokestatic comparingInt : (Ljava/util/function/ToIntFunction;)Ljava/util/Comparator;
    //   196: invokeinterface reversed : ()Ljava/util/Comparator;
    //   201: invokeinterface sort : (Ljava/util/Comparator;)V
    //   206: aload #7
    //   208: invokeinterface size : ()I
    //   213: bipush #15
    //   215: if_icmple -> 237
    //   218: new java/util/ArrayList
    //   221: dup
    //   222: aload #7
    //   224: iconst_0
    //   225: bipush #15
    //   227: invokeinterface subList : (II)Ljava/util/List;
    //   232: invokespecial <init> : (Ljava/util/Collection;)V
    //   235: astore #7
    //   237: aload #7
    //   239: invokeinterface iterator : ()Ljava/util/Iterator;
    //   244: astore #5
    //   246: aload #5
    //   248: invokeinterface hasNext : ()Z
    //   253: ifeq -> 369
    //   256: aload #5
    //   258: invokeinterface next : ()Ljava/lang/Object;
    //   263: checkcast net/minecraft/class_9011
    //   266: astore #7
    //   268: aload #6
    //   270: new water/client/setting/BooleanSetting$c
    //   273: dup
    //   274: aload #7
    //   276: invokevirtual comp_2128 : ()I
    //   279: aload #4
    //   281: aload #7
    //   283: astore #11
    //   285: astore #10
    //   287: aload #11
    //   289: invokevirtual comp_2129 : ()Lnet/minecraft/class_2561;
    //   292: ifnull -> 308
    //   295: aload #11
    //   297: invokevirtual comp_2129 : ()Lnet/minecraft/class_2561;
    //   300: invokeinterface method_27661 : ()Lnet/minecraft/class_5250;
    //   305: goto -> 357
    //   308: aload #11
    //   310: invokevirtual method_55387 : ()Lnet/minecraft/class_2561;
    //   313: ifnull -> 329
    //   316: aload #11
    //   318: invokevirtual method_55387 : ()Lnet/minecraft/class_2561;
    //   321: invokeinterface method_27661 : ()Lnet/minecraft/class_5250;
    //   326: goto -> 337
    //   329: aload #11
    //   331: invokevirtual comp_2127 : ()Ljava/lang/String;
    //   334: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
    //   337: astore #12
    //   339: aload #10
    //   341: aload #11
    //   343: invokevirtual comp_2127 : ()Ljava/lang/String;
    //   346: invokevirtual method_1164 : (Ljava/lang/String;)Lnet/minecraft/class_268;
    //   349: aload #12
    //   351: invokestatic method_1142 : (Lnet/minecraft/class_270;Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
    //   354: invokevirtual method_27661 : ()Lnet/minecraft/class_5250;
    //   357: invokespecial <init> : (ILnet/minecraft/class_2561;)V
    //   360: invokeinterface add : (Ljava/lang/Object;)Z
    //   365: pop
    //   366: goto -> 246
    //   369: aload_2
    //   370: invokevirtual method_1114 : ()Lnet/minecraft/class_2561;
    //   373: ifnull -> 388
    //   376: aload_2
    //   377: invokevirtual method_1114 : ()Lnet/minecraft/class_2561;
    //   380: invokeinterface method_27661 : ()Lnet/minecraft/class_5250;
    //   385: goto -> 394
    //   388: ldc_w 'Donut SMP'
    //   391: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
    //   394: astore #5
    //   396: new java/lang/StringBuilder
    //   399: dup
    //   400: aload #5
    //   402: invokeinterface getString : ()Ljava/lang/String;
    //   407: invokespecial <init> : (Ljava/lang/String;)V
    //   410: astore #7
    //   412: aload #6
    //   414: invokeinterface iterator : ()Ljava/util/Iterator;
    //   419: astore #8
    //   421: aload #8
    //   423: invokeinterface hasNext : ()Z
    //   428: ifeq -> 480
    //   431: aload #8
    //   433: invokeinterface next : ()Ljava/lang/Object;
    //   438: checkcast water/client/setting/BooleanSetting$c
    //   441: astore #9
    //   443: aload #7
    //   445: bipush #10
    //   447: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   450: aload #9
    //   452: invokevirtual score : ()I
    //   455: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   458: bipush #58
    //   460: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   463: aload #9
    //   465: invokevirtual text : ()Lnet/minecraft/class_2561;
    //   468: invokeinterface getString : ()Ljava/lang/String;
    //   473: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   476: pop
    //   477: goto -> 421
    //   480: aload #7
    //   482: bipush #10
    //   484: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   487: aload_3
    //   488: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   491: ifnull -> 504
    //   494: aload_3
    //   495: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   498: invokevirtual a : ()Ljava/lang/String;
    //   501: goto -> 506
    //   504: ldc ''
    //   506: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   509: pop
    //   510: new water/client/setting/BooleanSetting$b
    //   513: dup
    //   514: aload #5
    //   516: aload #6
    //   518: aload #7
    //   520: invokevirtual toString : ()Ljava/lang/String;
    //   523: invokespecial <init> : (Lnet/minecraft/class_2561;Ljava/util/List;Ljava/lang/String;)V
    //   526: astore_2
    //   527: aload_0
    //   528: astore_3
    //   529: new water/client/setting/BooleanSetting$a
    //   532: dup
    //   533: aload_3
    //   534: getfield d : Lwater/client/setting/Setting;
    //   537: invokevirtual getValue : ()Ljava/lang/Object;
    //   540: checkcast java/lang/String
    //   543: ldc '0'
    //   545: invokestatic a : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   548: aload_3
    //   549: getfield e : Lwater/client/setting/Setting;
    //   552: invokevirtual getValue : ()Ljava/lang/Object;
    //   555: checkcast java/lang/String
    //   558: ldc '0'
    //   560: invokestatic a : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   563: aload_3
    //   564: getfield f : Lwater/client/setting/Setting;
    //   567: invokevirtual getValue : ()Ljava/lang/Object;
    //   570: checkcast java/lang/String
    //   573: ldc '0'
    //   575: invokestatic a : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   578: aload_3
    //   579: getfield g : Lwater/client/setting/Setting;
    //   582: invokevirtual getValue : ()Ljava/lang/Object;
    //   585: checkcast java/lang/String
    //   588: ldc '0'
    //   590: invokestatic a : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   593: aload_3
    //   594: getfield h : Lwater/client/setting/Setting;
    //   597: invokevirtual getValue : ()Ljava/lang/Object;
    //   600: checkcast java/lang/String
    //   603: ldc '0m'
    //   605: invokestatic a : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   608: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    //   611: astore #4
    //   613: aload_3
    //   614: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   617: ifnull -> 638
    //   620: aload_3
    //   621: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   624: invokevirtual a : ()Ljava/lang/String;
    //   627: aload #4
    //   629: invokevirtual a : ()Ljava/lang/String;
    //   632: invokevirtual equals : (Ljava/lang/Object;)Z
    //   635: ifne -> 649
    //   638: aload_3
    //   639: aload #4
    //   641: putfield m : Lwater/client/setting/BooleanSetting$a;
    //   644: aload_3
    //   645: iconst_1
    //   646: putfield p : Z
    //   649: aload_2
    //   650: invokevirtual signature : ()Ljava/lang/String;
    //   653: aload_0
    //   654: getfield o : Ljava/lang/String;
    //   657: invokevirtual equals : (Ljava/lang/Object;)Z
    //   660: ifeq -> 670
    //   663: aload_0
    //   664: getfield l : Lnet/minecraft/class_266;
    //   667: ifnonnull -> 675
    //   670: aload_0
    //   671: iconst_1
    //   672: putfield p : Z
    //   675: aload_0
    //   676: aload_1
    //   677: astore #4
    //   679: dup
    //   680: astore_3
    //   681: getfield p : Z
    //   684: ifeq -> 694
    //   687: aload_3
    //   688: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   691: ifnonnull -> 697
    //   694: goto -> 1448
    //   697: invokestatic currentTimeMillis : ()J
    //   700: dup2
    //   701: lstore #6
    //   703: aload_3
    //   704: getfield q : J
    //   707: lsub
    //   708: ldc2_w 500
    //   711: lcmp
    //   712: iflt -> 1448
    //   715: aload_3
    //   716: lload #6
    //   718: putfield q : J
    //   721: aload #4
    //   723: ldc_w 'water_fake_stats'
    //   726: invokevirtual method_1170 : (Ljava/lang/String;)Lnet/minecraft/class_266;
    //   729: dup
    //   730: astore #5
    //   732: ifnull -> 742
    //   735: aload #4
    //   737: aload #5
    //   739: invokevirtual method_1194 : (Lnet/minecraft/class_266;)V
    //   742: aload_3
    //   743: aload #4
    //   745: ldc_w 'water_fake_stats'
    //   748: getstatic net/minecraft/class_274.field_1468 : Lnet/minecraft/class_274;
    //   751: aload_2
    //   752: invokevirtual title : ()Lnet/minecraft/class_2561;
    //   755: invokeinterface method_27661 : ()Lnet/minecraft/class_5250;
    //   760: getstatic net/minecraft/class_274$class_275.field_1472 : Lnet/minecraft/class_274$class_275;
    //   763: iconst_1
    //   764: getstatic net/minecraft/class_9020.field_47557 : Lnet/minecraft/class_9020;
    //   767: invokevirtual method_1168 : (Ljava/lang/String;Lnet/minecraft/class_274;Lnet/minecraft/class_2561;Lnet/minecraft/class_274$class_275;ZLnet/minecraft/class_9022;)Lnet/minecraft/class_266;
    //   770: putfield l : Lnet/minecraft/class_266;
    //   773: aload #4
    //   775: getstatic net/minecraft/class_8646.field_45157 : Lnet/minecraft/class_8646;
    //   778: aload_3
    //   779: getfield l : Lnet/minecraft/class_266;
    //   782: invokevirtual method_1158 : (Lnet/minecraft/class_8646;Lnet/minecraft/class_266;)V
    //   785: aload_2
    //   786: invokevirtual lines : ()Ljava/util/List;
    //   789: astore #7
    //   791: iconst_0
    //   792: istore #8
    //   794: iconst_0
    //   795: istore #9
    //   797: iload #9
    //   799: aload #7
    //   801: invokeinterface size : ()I
    //   806: if_icmpge -> 1435
    //   809: aload #7
    //   811: iload #9
    //   813: invokeinterface get : (I)Ljava/lang/Object;
    //   818: checkcast water/client/setting/BooleanSetting$c
    //   821: astore #10
    //   823: iload #9
    //   825: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   830: invokestatic method_55422 : (Ljava/lang/String;)Lnet/minecraft/class_9015;
    //   833: astore #11
    //   835: aload #4
    //   837: aload #11
    //   839: aload_3
    //   840: getfield l : Lnet/minecraft/class_266;
    //   843: invokevirtual method_1180 : (Lnet/minecraft/class_9015;Lnet/minecraft/class_266;)Lnet/minecraft/class_9014;
    //   846: dup
    //   847: astore #5
    //   849: aload #7
    //   851: invokeinterface size : ()I
    //   856: iload #9
    //   858: isub
    //   859: invokeinterface method_55410 : (I)V
    //   864: aload #10
    //   866: invokevirtual text : ()Lnet/minecraft/class_2561;
    //   869: invokeinterface getString : ()Ljava/lang/String;
    //   874: invokevirtual trim : ()Ljava/lang/String;
    //   877: ldc_w '.*\d.*'
    //   880: invokevirtual matches : (Ljava/lang/String;)Z
    //   883: ifeq -> 1402
    //   886: aload #5
    //   888: aload_3
    //   889: aload #10
    //   891: invokevirtual text : ()Lnet/minecraft/class_2561;
    //   894: iload #8
    //   896: istore #11
    //   898: astore #10
    //   900: astore #6
    //   902: iconst_5
    //   903: anewarray java/lang/String
    //   906: dup
    //   907: iconst_0
    //   908: aload #6
    //   910: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   913: invokevirtual money : ()Ljava/lang/String;
    //   916: aastore
    //   917: dup
    //   918: iconst_1
    //   919: aload #6
    //   921: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   924: invokevirtual shards : ()Ljava/lang/String;
    //   927: aastore
    //   928: dup
    //   929: iconst_2
    //   930: aload #6
    //   932: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   935: invokevirtual kills : ()Ljava/lang/String;
    //   938: aastore
    //   939: dup
    //   940: iconst_3
    //   941: aload #6
    //   943: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   946: invokevirtual deaths : ()Ljava/lang/String;
    //   949: aastore
    //   950: dup
    //   951: iconst_4
    //   952: aload #6
    //   954: getfield m : Lwater/client/setting/BooleanSetting$a;
    //   957: invokevirtual playtime : ()Ljava/lang/String;
    //   960: aastore
    //   961: astore #6
    //   963: iload #11
    //   965: aload #6
    //   967: arraylength
    //   968: if_icmplt -> 981
    //   971: aload #10
    //   973: invokeinterface method_27661 : ()Lnet/minecraft/class_5250;
    //   978: goto -> 1391
    //   981: aload #6
    //   983: iload #11
    //   985: aaload
    //   986: astore #6
    //   988: aload #10
    //   990: invokestatic a : (Lnet/minecraft/class_2561;)Ljava/util/List;
    //   993: astore #11
    //   995: aload #10
    //   997: invokeinterface getString : ()Ljava/lang/String;
    //   1002: astore #10
    //   1004: iconst_m1
    //   1005: istore #12
    //   1007: iconst_0
    //   1008: istore #13
    //   1010: iload #13
    //   1012: aload #10
    //   1014: invokevirtual length : ()I
    //   1017: if_icmpge -> 1083
    //   1020: aload #10
    //   1022: iload #13
    //   1024: invokevirtual charAt : (I)C
    //   1027: dup
    //   1028: istore #14
    //   1030: invokestatic isDigit : (C)Z
    //   1033: ifne -> 1070
    //   1036: iload #14
    //   1038: bipush #45
    //   1040: if_icmpne -> 1077
    //   1043: iload #13
    //   1045: iconst_1
    //   1046: iadd
    //   1047: aload #10
    //   1049: invokevirtual length : ()I
    //   1052: if_icmpge -> 1077
    //   1055: aload #10
    //   1057: iload #13
    //   1059: iconst_1
    //   1060: iadd
    //   1061: invokevirtual charAt : (I)C
    //   1064: invokestatic isDigit : (C)Z
    //   1067: ifeq -> 1077
    //   1070: iload #13
    //   1072: istore #12
    //   1074: goto -> 1083
    //   1077: iinc #13, 1
    //   1080: goto -> 1010
    //   1083: iload #12
    //   1085: ifge -> 1154
    //   1088: invokestatic method_43473 : ()Lnet/minecraft/class_5250;
    //   1091: astore #13
    //   1093: aload #11
    //   1095: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1100: astore #14
    //   1102: aload #14
    //   1104: invokeinterface hasNext : ()Z
    //   1109: ifeq -> 1149
    //   1112: aload #14
    //   1114: invokeinterface next : ()Ljava/lang/Object;
    //   1119: checkcast water/client/setting/BooleanSetting$d
    //   1122: astore #6
    //   1124: aload #13
    //   1126: aload #6
    //   1128: invokevirtual value : ()Ljava/lang/String;
    //   1131: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
    //   1134: aload #6
    //   1136: invokevirtual style : ()Lnet/minecraft/class_2583;
    //   1139: invokevirtual method_10862 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
    //   1142: invokevirtual method_10852 : (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
    //   1145: pop
    //   1146: goto -> 1102
    //   1149: aload #13
    //   1151: goto -> 1391
    //   1154: invokestatic method_43473 : ()Lnet/minecraft/class_5250;
    //   1157: dup
    //   1158: astore #13
    //   1160: aload #11
    //   1162: iload #12
    //   1164: istore #15
    //   1166: astore #14
    //   1168: astore #10
    //   1170: iconst_0
    //   1171: iload #15
    //   1173: invokestatic max : (II)I
    //   1176: istore #15
    //   1178: aload #14
    //   1180: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1185: astore #14
    //   1187: aload #14
    //   1189: invokeinterface hasNext : ()Z
    //   1194: ifeq -> 1267
    //   1197: aload #14
    //   1199: invokeinterface next : ()Ljava/lang/Object;
    //   1204: checkcast water/client/setting/BooleanSetting$d
    //   1207: astore #16
    //   1209: iload #15
    //   1211: ifle -> 1267
    //   1214: aload #16
    //   1216: invokevirtual value : ()Ljava/lang/String;
    //   1219: dup
    //   1220: astore #17
    //   1222: invokevirtual length : ()I
    //   1225: iload #15
    //   1227: invokestatic min : (II)I
    //   1230: istore #18
    //   1232: aload #10
    //   1234: aload #17
    //   1236: iconst_0
    //   1237: iload #18
    //   1239: invokevirtual substring : (II)Ljava/lang/String;
    //   1242: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
    //   1245: aload #16
    //   1247: invokevirtual style : ()Lnet/minecraft/class_2583;
    //   1250: invokevirtual method_10862 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
    //   1253: invokevirtual method_10852 : (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
    //   1256: pop
    //   1257: iload #15
    //   1259: iload #18
    //   1261: isub
    //   1262: istore #15
    //   1264: goto -> 1187
    //   1267: aload #13
    //   1269: aload #6
    //   1271: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
    //   1274: aload #11
    //   1276: iload #12
    //   1278: istore #14
    //   1280: astore #10
    //   1282: iconst_0
    //   1283: iload #14
    //   1285: invokestatic max : (II)I
    //   1288: istore #6
    //   1290: getstatic net/minecraft/class_2583.field_24360 : Lnet/minecraft/class_2583;
    //   1293: astore #15
    //   1295: aload #10
    //   1297: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1302: astore #14
    //   1304: aload #14
    //   1306: invokeinterface hasNext : ()Z
    //   1311: ifeq -> 1380
    //   1314: aload #14
    //   1316: invokeinterface next : ()Ljava/lang/Object;
    //   1321: checkcast water/client/setting/BooleanSetting$d
    //   1324: dup
    //   1325: astore #16
    //   1327: invokevirtual value : ()Ljava/lang/String;
    //   1330: invokevirtual isEmpty : ()Z
    //   1333: ifne -> 1343
    //   1336: aload #16
    //   1338: invokevirtual style : ()Lnet/minecraft/class_2583;
    //   1341: astore #15
    //   1343: iload #6
    //   1345: aload #16
    //   1347: invokevirtual value : ()Ljava/lang/String;
    //   1350: invokevirtual length : ()I
    //   1353: if_icmpge -> 1364
    //   1356: aload #16
    //   1358: invokevirtual style : ()Lnet/minecraft/class_2583;
    //   1361: goto -> 1382
    //   1364: iload #6
    //   1366: aload #16
    //   1368: invokevirtual value : ()Ljava/lang/String;
    //   1371: invokevirtual length : ()I
    //   1374: isub
    //   1375: istore #6
    //   1377: goto -> 1304
    //   1380: aload #15
    //   1382: invokevirtual method_10862 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
    //   1385: invokevirtual method_10852 : (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
    //   1388: pop
    //   1389: aload #13
    //   1391: invokeinterface method_55411 : (Lnet/minecraft/class_2561;)V
    //   1396: iinc #8, 1
    //   1399: goto -> 1419
    //   1402: aload #5
    //   1404: aload #10
    //   1406: invokevirtual text : ()Lnet/minecraft/class_2561;
    //   1409: invokeinterface method_27661 : ()Lnet/minecraft/class_5250;
    //   1414: invokeinterface method_55411 : (Lnet/minecraft/class_2561;)V
    //   1419: aload #5
    //   1421: getstatic net/minecraft/class_9020.field_47557 : Lnet/minecraft/class_9020;
    //   1424: invokeinterface method_55412 : (Lnet/minecraft/class_9022;)V
    //   1429: iinc #9, 1
    //   1432: goto -> 797
    //   1435: aload_3
    //   1436: aload_2
    //   1437: invokevirtual signature : ()Ljava/lang/String;
    //   1440: putfield o : Ljava/lang/String;
    //   1443: aload_3
    //   1444: iconst_0
    //   1445: putfield p : Z
    //   1448: aload_0
    //   1449: getfield l : Lnet/minecraft/class_266;
    //   1452: ifnull -> 1480
    //   1455: aload_1
    //   1456: getstatic net/minecraft/class_8646.field_45157 : Lnet/minecraft/class_8646;
    //   1459: invokevirtual method_1189 : (Lnet/minecraft/class_8646;)Lnet/minecraft/class_266;
    //   1462: aload_0
    //   1463: getfield l : Lnet/minecraft/class_266;
    //   1466: if_acmpeq -> 1480
    //   1469: aload_1
    //   1470: getstatic net/minecraft/class_8646.field_45157 : Lnet/minecraft/class_8646;
    //   1473: aload_0
    //   1474: getfield l : Lnet/minecraft/class_266;
    //   1477: invokevirtual method_1158 : (Lnet/minecraft/class_8646;Lnet/minecraft/class_266;)V
    //   1480: return
  }
  
  private void a() {
    if (mc.field_1687 == null)
      return; 
    class_269 class_269;
    class_266 class_2661;
    if ((class_2661 = (class_269 = mc.field_1687.method_8428()).method_1189(class_8646.field_45157)) != null && !"water_fake_stats".equals(class_2661.method_1113())) {
      this.j = class_2661;
      this.k = class_2661.method_1113();
      return;
    } 
    if (this.j != null && class_269.method_1151().contains(this.j))
      return; 
    if (this.k != null && (class_2661 = class_269.method_1170(this.k)) != null && !"water_fake_stats".equals(class_2661.method_1113())) {
      this.j = class_2661;
      return;
    } 
    for (class_266 class_2662 : class_269.method_1151()) {
      if (!"water_fake_stats".equals(class_2662.method_1113())) {
        this.j = class_2662;
        this.k = class_2662.method_1113();
        return;
      } 
    } 
  }
  
  private static List<d> a(class_2561 paramclass_2561) {
    ArrayList<d> arrayList = new ArrayList();
    paramclass_2561.method_27658((paramclass_2583, paramString) -> {
          if (!paramString.isEmpty())
            paramList.add(new d(paramString, paramclass_2583)); 
          return Optional.empty();
        }class_2583.field_24360);
    return arrayList;
  }
  
  private long a(long paramLong1, long paramLong2) {
    return (paramLong1 >= paramLong2) ? paramLong1 : (paramLong1 + (long)Math.floor(this.i.nextDouble() * (paramLong2 - paramLong1 + 1L)));
  }
  
  private static String a(long paramLong) {
    long l;
    return ((l = Math.abs(paramLong)) < 1000L) ? Long.toString(paramLong) : ((l < 1000000L) ? a(paramLong / 1000.0D, "K") : ((l < 1000000000L) ? a(paramLong / 1000000.0D, "M") : a(paramLong / 1.0E9D, "B")));
  }
  
  private static String a(double paramDouble, String paramString) {
    String str = (paramDouble >= 100.0D) ? "%.0f%s" : ((paramDouble >= 10.0D) ? "%.1f%s" : "%.2f%s");
    return String.format(Locale.US, str, new Object[] { Double.valueOf(paramDouble), paramString });
  }
  
  private static String a(String paramString1, String paramString2) {
    return (paramString1 == null) ? paramString2 : ((paramString1 = paramString1.trim()).isEmpty() ? paramString2 : paramString1);
  }
  
  public final class_2561 fakeFooterText(class_2561 paramclass_2561) {
    if (this.m == null)
      return paramclass_2561; 
    String str = paramclass_2561.getString();
    Matcher matcher;
    if (!(matcher = Pattern.compile("(\\$\\s*)([0-9][0-9.,]*[KkMmBbTt]?)").matcher(str)).find())
      return paramclass_2561; 
    str = str.substring(0, matcher.start(2)) + str.substring(0, matcher.start(2)) + this.m.money();
    List<d> list;
    class_2583 class_2583 = (list = a(paramclass_2561)).isEmpty() ? class_2583.field_24360 : ((d)list.get(0)).style();
    return (class_2561)class_2561.method_43470(str).method_10862(class_2583);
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
  
  private static final class b extends Record {
    private final class_2561 a;
    
    private final List<BooleanSetting.c> b;
    
    private final String c;
    
    b(class_2561 param1class_2561, List<BooleanSetting.c> param1List, String param1String) {
      this.a = param1class_2561;
      this.b = param1List;
      this.c = param1String;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/setting/BooleanSetting$b;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/setting/BooleanSetting$b;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/setting/BooleanSetting$b;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final class_2561 title() {
      return this.a;
    }
    
    public final List<BooleanSetting.c> lines() {
      return this.b;
    }
    
    public final String signature() {
      return this.c;
    }
  }
  
  private static final class a extends Record {
    private final String a;
    
    private final String b;
    
    private final String c;
    
    private final String d;
    
    private final String e;
    
    a(String param1String1, String param1String2, String param1String3, String param1String4, String param1String5) {
      this.a = param1String1;
      this.b = param1String2;
      this.c = param1String3;
      this.d = param1String4;
      this.e = param1String5;
    }
    
    final String a() {
      return this.a + "|" + this.a + "|" + this.b + "|" + this.c + "|" + this.d;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/setting/BooleanSetting$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/setting/BooleanSetting$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/setting/BooleanSetting$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final String money() {
      return this.a;
    }
    
    public final String shards() {
      return this.b;
    }
    
    public final String kills() {
      return this.c;
    }
    
    public final String deaths() {
      return this.d;
    }
    
    public final String playtime() {
      return this.e;
    }
  }
  
  private static final class c extends Record {
    private final int a;
    
    private final class_2561 b;
    
    c(int param1Int, class_2561 param1class_2561) {
      this.a = param1Int;
      this.b = param1class_2561;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/setting/BooleanSetting$c;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/setting/BooleanSetting$c;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/setting/BooleanSetting$c;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final int score() {
      return this.a;
    }
    
    public final class_2561 text() {
      return this.b;
    }
  }
  
  private static final class d extends Record {
    private final String a;
    
    private final class_2583 b;
    
    d(String param1String, class_2583 param1class_2583) {
      this.a = param1String;
      this.b = param1class_2583;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/setting/BooleanSetting$d;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/setting/BooleanSetting$d;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/setting/BooleanSetting$d;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final String value() {
      return this.a;
    }
    
    public final class_2583 style() {
      return this.b;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\setting\BooleanSetting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */