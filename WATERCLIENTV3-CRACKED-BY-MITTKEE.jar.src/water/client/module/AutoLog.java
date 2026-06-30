package water.client.module;

import com.water.module.Category;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_266;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_8646;
import net.minecraft.class_9011;
import water.client.ModuleActivationKey;

public final class AutoLog extends ModuleActivationKey {
  private long d;
  
  private long e;
  
  private long f;
  
  private float g = -1.0F;
  
  private int h = -1;
  
  private int i = -1;
  
  private String j;
  
  private int k;
  
  private String l;
  
  private boolean m = false;
  
  private long n = 0L;
  
  public AutoLog() {
    super("AutoLog", Category.MISC);
  }
  
  public final void onActivationKeyPressed() {
    if (mc.field_1724 == null || mc.field_1687 == null)
      return; 
    c();
    if (mc.method_1562() != null && mc.method_1562().method_48296() != null)
      mc.method_1562().method_48296().method_10747((class_2561)class_2561.method_43470("[AutoLog] Manual leave")); 
    this.m = true;
    this.n = System.currentTimeMillis() + 3000L;
  }
  
  public final void onEnable() {
    // Byte code:
    //   0: aload_0
    //   1: lconst_0
    //   2: putfield d : J
    //   5: aload_0
    //   6: lconst_0
    //   7: putfield e : J
    //   10: aload_0
    //   11: lconst_0
    //   12: putfield f : J
    //   15: aload_0
    //   16: invokestatic j : ()F
    //   19: putfield g : F
    //   22: aload_0
    //   23: invokestatic g : ()I
    //   26: putfield h : I
    //   29: aload_0
    //   30: invokestatic h : ()I
    //   33: putfield i : I
    //   36: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   39: getfield field_1724 : Lnet/minecraft/class_746;
    //   42: ifnull -> 290
    //   45: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   48: getfield field_1687 : Lnet/minecraft/class_638;
    //   51: ifnull -> 290
    //   54: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   57: getfield field_1724 : Lnet/minecraft/class_746;
    //   60: ifnull -> 72
    //   63: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   66: getfield field_1687 : Lnet/minecraft/class_638;
    //   69: ifnonnull -> 76
    //   72: iconst_0
    //   73: goto -> 253
    //   76: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   79: getfield field_1724 : Lnet/minecraft/class_746;
    //   82: getfield field_6235 : I
    //   85: ifgt -> 94
    //   88: invokestatic d : ()Z
    //   91: ifeq -> 98
    //   94: iconst_1
    //   95: goto -> 253
    //   98: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   101: getfield field_1765 : Lnet/minecraft/class_239;
    //   104: ifnull -> 177
    //   107: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   110: getfield field_1765 : Lnet/minecraft/class_239;
    //   113: invokevirtual method_17783 : ()Lnet/minecraft/class_239$class_240;
    //   116: getstatic net/minecraft/class_239$class_240.field_1331 : Lnet/minecraft/class_239$class_240;
    //   119: if_acmpne -> 177
    //   122: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   125: getfield field_1765 : Lnet/minecraft/class_239;
    //   128: dup
    //   129: astore_1
    //   130: instanceof net/minecraft/class_3966
    //   133: ifeq -> 177
    //   136: aload_1
    //   137: checkcast net/minecraft/class_3966
    //   140: invokevirtual method_17782 : ()Lnet/minecraft/class_1297;
    //   143: dup
    //   144: astore_1
    //   145: instanceof net/minecraft/class_1657
    //   148: ifeq -> 177
    //   151: aload_1
    //   152: checkcast net/minecraft/class_1657
    //   155: dup
    //   156: astore_3
    //   157: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   160: getfield field_1724 : Lnet/minecraft/class_746;
    //   163: if_acmpeq -> 177
    //   166: aload_3
    //   167: invokevirtual method_7325 : ()Z
    //   170: ifne -> 177
    //   173: iconst_1
    //   174: goto -> 253
    //   177: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   180: getfield field_1687 : Lnet/minecraft/class_638;
    //   183: invokevirtual method_18456 : ()Ljava/util/List;
    //   186: invokeinterface iterator : ()Ljava/util/Iterator;
    //   191: astore_1
    //   192: aload_1
    //   193: invokeinterface hasNext : ()Z
    //   198: ifeq -> 252
    //   201: aload_1
    //   202: invokeinterface next : ()Ljava/lang/Object;
    //   207: checkcast net/minecraft/class_1657
    //   210: dup
    //   211: astore_2
    //   212: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   215: getfield field_1724 : Lnet/minecraft/class_746;
    //   218: if_acmpeq -> 192
    //   221: aload_2
    //   222: invokevirtual method_7325 : ()Z
    //   225: ifne -> 192
    //   228: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   231: getfield field_1724 : Lnet/minecraft/class_746;
    //   234: aload_2
    //   235: invokevirtual method_5858 : (Lnet/minecraft/class_1297;)D
    //   238: ldc2_w 64.0
    //   241: dcmpg
    //   242: ifgt -> 249
    //   245: iconst_1
    //   246: goto -> 253
    //   249: goto -> 192
    //   252: iconst_0
    //   253: ifne -> 269
    //   256: invokestatic d : ()Z
    //   259: ifne -> 269
    //   262: aload_0
    //   263: invokevirtual i : ()Z
    //   266: ifeq -> 290
    //   269: aload_0
    //   270: invokestatic currentTimeMillis : ()J
    //   273: lstore_2
    //   274: dup
    //   275: astore_1
    //   276: lload_2
    //   277: putfield d : J
    //   280: aload_1
    //   281: lload_2
    //   282: putfield e : J
    //   285: aload_1
    //   286: lload_2
    //   287: putfield f : J
    //   290: return
  }
  
  public final void onTick() {
    // Byte code:
    //   0: aload_0
    //   1: getfield m : Z
    //   4: ifeq -> 139
    //   7: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   10: getfield field_1724 : Lnet/minecraft/class_746;
    //   13: ifnonnull -> 139
    //   16: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   19: getfield field_1687 : Lnet/minecraft/class_638;
    //   22: ifnonnull -> 139
    //   25: invokestatic currentTimeMillis : ()J
    //   28: aload_0
    //   29: getfield n : J
    //   32: lcmp
    //   33: iflt -> 138
    //   36: aload_0
    //   37: getfield j : Ljava/lang/String;
    //   40: ifnull -> 138
    //   43: aload_0
    //   44: iconst_0
    //   45: putfield m : Z
    //   48: aload_0
    //   49: dup
    //   50: astore #4
    //   52: getfield j : Ljava/lang/String;
    //   55: ifnull -> 138
    //   58: new net/minecraft/class_642
    //   61: dup
    //   62: aload #4
    //   64: getfield l : Ljava/lang/String;
    //   67: ifnull -> 78
    //   70: aload #4
    //   72: getfield l : Ljava/lang/String;
    //   75: goto -> 83
    //   78: aload #4
    //   80: getfield j : Ljava/lang/String;
    //   83: aload #4
    //   85: getfield j : Ljava/lang/String;
    //   88: aload #4
    //   90: getfield k : I
    //   93: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;I)Ljava/lang/String;
    //   98: getstatic net/minecraft/class_642$class_8678.field_45611 : Lnet/minecraft/class_642$class_8678;
    //   101: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/class_642$class_8678;)V
    //   104: astore #5
    //   106: new net/minecraft/class_500
    //   109: dup
    //   110: new net/minecraft/class_442
    //   113: dup
    //   114: invokespecial <init> : ()V
    //   117: invokespecial <init> : (Lnet/minecraft/class_437;)V
    //   120: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   123: aload #5
    //   125: getfield field_3761 : Ljava/lang/String;
    //   128: invokestatic method_2950 : (Ljava/lang/String;)Lnet/minecraft/class_639;
    //   131: aload #5
    //   133: iconst_0
    //   134: aconst_null
    //   135: invokestatic method_36877 : (Lnet/minecraft/class_437;Lnet/minecraft/class_310;Lnet/minecraft/class_639;Lnet/minecraft/class_642;ZLnet/minecraft/class_9112;)V
    //   138: return
    //   139: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   142: getfield field_1724 : Lnet/minecraft/class_746;
    //   145: ifnull -> 157
    //   148: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   151: getfield field_1687 : Lnet/minecraft/class_638;
    //   154: ifnonnull -> 158
    //   157: return
    //   158: invokestatic currentTimeMillis : ()J
    //   161: lstore_1
    //   162: invokestatic j : ()F
    //   165: fstore_3
    //   166: aload_0
    //   167: getfield g : F
    //   170: fconst_0
    //   171: fcmpl
    //   172: iflt -> 191
    //   175: fload_3
    //   176: ldc 0.001
    //   178: fadd
    //   179: aload_0
    //   180: getfield g : F
    //   183: fcmpg
    //   184: ifge -> 191
    //   187: iconst_1
    //   188: goto -> 192
    //   191: iconst_0
    //   192: istore #4
    //   194: aload_0
    //   195: fload_3
    //   196: putfield g : F
    //   199: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   202: getfield field_1724 : Lnet/minecraft/class_746;
    //   205: getfield field_6235 : I
    //   208: ifgt -> 255
    //   211: iload #4
    //   213: ifne -> 255
    //   216: aload_0
    //   217: astore #4
    //   219: invokestatic g : ()I
    //   222: dup
    //   223: istore #5
    //   225: ifle -> 238
    //   228: iload #5
    //   230: aload #4
    //   232: getfield h : I
    //   235: if_icmpne -> 242
    //   238: iconst_0
    //   239: goto -> 252
    //   242: aload #4
    //   244: iload #5
    //   246: putfield h : I
    //   249: invokestatic e : ()Z
    //   252: ifeq -> 260
    //   255: aload_0
    //   256: lload_1
    //   257: putfield d : J
    //   260: aload_0
    //   261: invokevirtual i : ()Z
    //   264: dup
    //   265: istore_3
    //   266: ifeq -> 274
    //   269: aload_0
    //   270: lload_1
    //   271: putfield f : J
    //   274: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   277: getfield field_1690 : Lnet/minecraft/class_315;
    //   280: getfield field_1886 : Lnet/minecraft/class_304;
    //   283: invokevirtual method_1434 : ()Z
    //   286: ifeq -> 364
    //   289: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   292: getfield field_1765 : Lnet/minecraft/class_239;
    //   295: ifnull -> 364
    //   298: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   301: getfield field_1765 : Lnet/minecraft/class_239;
    //   304: invokevirtual method_17783 : ()Lnet/minecraft/class_239$class_240;
    //   307: getstatic net/minecraft/class_239$class_240.field_1331 : Lnet/minecraft/class_239$class_240;
    //   310: if_acmpne -> 364
    //   313: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   316: getfield field_1765 : Lnet/minecraft/class_239;
    //   319: dup
    //   320: astore #4
    //   322: instanceof net/minecraft/class_3966
    //   325: ifeq -> 364
    //   328: aload #4
    //   330: checkcast net/minecraft/class_3966
    //   333: invokevirtual method_17782 : ()Lnet/minecraft/class_1297;
    //   336: dup
    //   337: astore #4
    //   339: instanceof net/minecraft/class_1657
    //   342: ifeq -> 364
    //   345: aload #4
    //   347: checkcast net/minecraft/class_1657
    //   350: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   353: getfield field_1724 : Lnet/minecraft/class_746;
    //   356: if_acmpeq -> 364
    //   359: aload_0
    //   360: lload_1
    //   361: putfield e : J
    //   364: aload_0
    //   365: astore #4
    //   367: invokestatic h : ()I
    //   370: dup
    //   371: istore #5
    //   373: ifle -> 386
    //   376: iload #5
    //   378: aload #4
    //   380: getfield i : I
    //   383: if_icmpne -> 390
    //   386: iconst_0
    //   387: goto -> 400
    //   390: aload #4
    //   392: iload #5
    //   394: putfield i : I
    //   397: invokestatic f : ()Z
    //   400: ifeq -> 408
    //   403: aload_0
    //   404: lload_1
    //   405: putfield e : J
    //   408: aload_0
    //   409: lload_1
    //   410: iload_3
    //   411: istore_1
    //   412: lstore #5
    //   414: astore #4
    //   416: iload_1
    //   417: ifne -> 441
    //   420: invokestatic d : ()Z
    //   423: ifne -> 441
    //   426: lload #5
    //   428: aload #4
    //   430: getfield f : J
    //   433: lsub
    //   434: ldc2_w 1500
    //   437: lcmp
    //   438: ifge -> 445
    //   441: iconst_1
    //   442: goto -> 497
    //   445: aload #4
    //   447: getfield d : J
    //   450: lconst_0
    //   451: lcmp
    //   452: ifgt -> 465
    //   455: aload #4
    //   457: getfield e : J
    //   460: lconst_0
    //   461: lcmp
    //   462: ifle -> 496
    //   465: aload #4
    //   467: getfield d : J
    //   470: aload #4
    //   472: getfield e : J
    //   475: invokestatic max : (JJ)J
    //   478: lstore #7
    //   480: lload #5
    //   482: lload #7
    //   484: lsub
    //   485: ldc2_w 20000
    //   488: lcmp
    //   489: ifge -> 496
    //   492: iconst_1
    //   493: goto -> 497
    //   496: iconst_0
    //   497: ifeq -> 501
    //   500: return
    //   501: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   504: getfield field_1687 : Lnet/minecraft/class_638;
    //   507: invokevirtual method_18456 : ()Ljava/util/List;
    //   510: invokeinterface iterator : ()Ljava/util/Iterator;
    //   515: astore #4
    //   517: aload #4
    //   519: invokeinterface hasNext : ()Z
    //   524: ifeq -> 635
    //   527: aload #4
    //   529: invokeinterface next : ()Ljava/lang/Object;
    //   534: checkcast net/minecraft/class_1657
    //   537: dup
    //   538: astore_1
    //   539: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   542: getfield field_1724 : Lnet/minecraft/class_746;
    //   545: if_acmpeq -> 517
    //   548: aload_1
    //   549: invokevirtual method_7325 : ()Z
    //   552: ifne -> 517
    //   555: invokestatic isAutoLog : ()Z
    //   558: ifeq -> 576
    //   561: aload_1
    //   562: invokevirtual method_5477 : ()Lnet/minecraft/class_2561;
    //   565: invokeinterface getString : ()Ljava/lang/String;
    //   570: invokestatic isFriend : (Ljava/lang/String;)Z
    //   573: ifne -> 517
    //   576: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   579: invokevirtual method_1562 : ()Lnet/minecraft/class_634;
    //   582: ifnull -> 634
    //   585: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   588: invokevirtual method_1562 : ()Lnet/minecraft/class_634;
    //   591: invokevirtual method_48296 : ()Lnet/minecraft/class_2535;
    //   594: ifnull -> 634
    //   597: aload_0
    //   598: invokevirtual c : ()V
    //   601: getstatic water/client/module/AutoLog.mc : Lnet/minecraft/class_310;
    //   604: invokevirtual method_1562 : ()Lnet/minecraft/class_634;
    //   607: invokevirtual method_48296 : ()Lnet/minecraft/class_2535;
    //   610: aload_1
    //   611: invokevirtual method_5477 : ()Lnet/minecraft/class_2561;
    //   614: invokeinterface getString : ()Ljava/lang/String;
    //   619: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   624: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
    //   627: invokevirtual method_10747 : (Lnet/minecraft/class_2561;)V
    //   630: aload_0
    //   631: invokevirtual toggle : ()V
    //   634: return
    //   635: return
  }
  
  private void c() {
    if (mc.method_1558() != null) {
      class_642 class_642;
      class_639 class_639 = class_639.method_2950((class_642 = mc.method_1558()).field_3761);
      this.j = class_639.method_2952();
      this.k = class_639.method_2954();
      this.l = class_642.field_3752;
    } 
  }
  
  private static boolean d() {
    return (e() || f());
  }
  
  private static boolean e() {
    class_1657 class_1657;
    class_1309 class_1309;
    return (mc.field_1724 == null) ? false : ((!(class_1309 = mc.field_1724.method_49107() instanceof class_1657) || (class_1657 = (class_1657)class_1309) == mc.field_1724 || class_1657.method_7325()) ? false : a(mc.field_1724.method_6117()));
  }
  
  private static boolean f() {
    class_1309 class_1309;
    class_1657 class_1657;
    return (mc.field_1724 == null) ? false : ((!(class_1309 = mc.field_1724.method_6052() instanceof class_1657) || (class_1657 = (class_1657)class_1309) == mc.field_1724 || class_1657.method_7325()) ? false : a(mc.field_1724.method_6083()));
  }
  
  private static boolean a(int paramInt) {
    return (mc.field_1724 == null || paramInt <= 0) ? false : (((paramInt = mc.field_1724.field_6012 - paramInt) >= 0 && paramInt < 400));
  }
  
  private static int g() {
    return (mc.field_1724 != null) ? mc.field_1724.method_6117() : -1;
  }
  
  private static int h() {
    return (mc.field_1724 != null) ? mc.field_1724.method_6083() : -1;
  }
  
  private boolean i() {
    if (mc.field_1687 != null && a(mc.field_1687.method_8428()))
      return true; 
    Set<?> set = Collections.newSetFromMap(new IdentityHashMap<>());
    return (mc.field_1705 != null && a(mc.field_1705, 0, (Set)set));
  }
  
  private static boolean a(class_269 paramclass_269) {
    if (paramclass_269 == null)
      return false; 
    Iterator<class_266> iterator1 = paramclass_269.method_1151().iterator();
    while (iterator1.hasNext()) {
      class_266 class_266;
      if (a((class_266 = iterator1.next()).method_1113()) || a(class_266.method_1114()))
        return true; 
    } 
    class_8646[] arrayOfClass_8646;
    int i = (arrayOfClass_8646 = class_8646.values()).length;
    for (byte b = 0; b < i; b++) {
      class_8646 class_8646 = arrayOfClass_8646[b];
      class_266 class_266;
      if ((class_266 = paramclass_269.method_1189(class_8646)) != null) {
        if (a(class_266.method_1113()) || a(class_266.method_1114()))
          return true; 
        Iterator<class_9011> iterator2 = paramclass_269.method_1184(class_266).iterator();
        while (iterator2.hasNext()) {
          class_9011 class_9011;
          if (a((class_9011 = iterator2.next()).comp_2127()) || a(class_9011.method_55387()) || a(class_9011.comp_2129()))
            return true; 
          if (a(paramclass_269.method_1164(class_9011.comp_2127())))
            return true; 
        } 
      } 
    } 
    Iterator<class_268> iterator = paramclass_269.method_1159().iterator();
    while (iterator.hasNext()) {
      if (a(iterator.next()))
        return true; 
    } 
    return false;
  }
  
  private static boolean a(class_268 paramclass_268) {
    return (paramclass_268 != null && (a(paramclass_268.method_1197()) || a(paramclass_268.method_1140()) || a(paramclass_268.method_1144()) || a(paramclass_268.method_1136())));
  }
  
  private boolean a(Object paramObject, int paramInt, Set<Object> paramSet) {
    if (paramObject == null || paramInt > 4)
      return false; 
    if (paramObject instanceof class_2561)
      return a(((class_2561)paramObject).getString()); 
    if (paramObject instanceof String)
      return a((String)paramObject); 
    if (!paramSet.add(paramObject))
      return false; 
    if (paramObject instanceof Map) {
      for (Map.Entry entry : ((Map)paramObject).entrySet()) {
        if (a(entry.getKey(), paramInt + 1, paramSet) || a(entry.getValue(), paramInt + 1, paramSet))
          return true; 
      } 
      return false;
    } 
    if (paramObject instanceof java.util.Collection) {
      for (Object object : paramObject) {
        if (a(object, paramInt + 1, paramSet))
          return true; 
      } 
      return false;
    } 
    Class<?> clazz;
    String str;
    if (!(((str = (clazz = paramObject.getClass()).getName()).startsWith("net.minecraft.scoreboard.") || str.startsWith("net.minecraft.text.") || str.startsWith("net.minecraft.client.gui.hud.") || str.startsWith("net.minecraft.client.network.") || str.startsWith("java.util.")) ? 1 : 0))
      return false; 
    while (clazz != null && clazz != Object.class) {
      Field[] arrayOfField;
      int i = (arrayOfField = clazz.getDeclaredFields()).length;
      for (byte b = 0; b < i; b++) {
        Field field;
        if (!Modifier.isStatic((field = arrayOfField[b]).getModifiers()) && !field.getType().isPrimitive() && !field.getDeclaringClass().getName().startsWith("java.lang"))
          try {
            field.setAccessible(true);
            if (a(field.get(paramObject), paramInt + 1, paramSet))
              return true; 
          } catch (Exception exception) {} 
      } 
      clazz = clazz.getSuperclass();
    } 
    return false;
  }
  
  private static boolean a(String paramString) {
    return (paramString != null && paramString.toLowerCase().contains("combat"));
  }
  
  private static boolean a(class_2561 paramclass_2561) {
    return (paramclass_2561 != null && a(paramclass_2561.getString()));
  }
  
  private static float j() {
    return (mc.field_1724 != null) ? (mc.field_1724.method_6032() + mc.field_1724.method_6067()) : -1.0F;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\AutoLog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */