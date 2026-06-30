package water.client.gui;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1923;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2960;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7923;
import org.lwjgl.opengl.GL11;
import water.client.ClickGUIManager;
import water.client.ConfigSerializer;
import water.client.Module;
import water.client.setting.BlockListSetting;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class ScrollManager extends Module {
  private final BlockListSetting a = new BlockListSetting("Blocks", new class_2248[] { class_2246.field_10260 });
  
  private final Setting<Boolean> d = new Setting("Notification", Boolean.TRUE);
  
  private final Setting<Boolean> e = new Setting("ESP", Boolean.TRUE);
  
  private final Setting<Boolean> f = new Setting("Tracers", Boolean.FALSE);
  
  private final Map<Long, Set<class_2338>> g = new ConcurrentHashMap<>();
  
  private final Map<class_2338, class_2248> h = new ConcurrentHashMap<>();
  
  private final Map<Long, Long> i = new ConcurrentHashMap<>();
  
  private final ArrayDeque<Long> j = new ArrayDeque<>();
  
  private final Set<Long> k = new HashSet<>();
  
  private final Object l = new Object();
  
  private final ConcurrentHashMap<class_2248, Color> m = new ConcurrentHashMap<>();
  
  private volatile Set<class_2248> n = Collections.emptySet();
  
  private long o = -1L;
  
  private int p = 0;
  
  private boolean q = true;
  
  private class_1923 r;
  
  private int s = -1;
  
  private static final boolean t = f();
  
  public ScrollManager() {
    super("Block ESP", Category.RENDER);
    addSetting((Setting)this.a);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
  }
  
  public final void onEnable() {
    e();
    this.o = -1L;
    this.q = true;
    this.p = 0;
    this.r = null;
    this.s = -1;
  }
  
  public final void onDisable() {
    e();
    this.r = null;
    this.s = -1;
  }
  
  public final void onTick() {
    // Byte code:
    //   0: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   3: getfield field_1687 : Lnet/minecraft/class_638;
    //   6: ifnull -> 18
    //   9: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   12: getfield field_1724 : Lnet/minecraft/class_746;
    //   15: ifnonnull -> 19
    //   18: return
    //   19: aload_0
    //   20: invokevirtual c : ()V
    //   23: aload_0
    //   24: getfield n : Ljava/util/Set;
    //   27: invokeinterface isEmpty : ()Z
    //   32: ifeq -> 40
    //   35: aload_0
    //   36: invokevirtual e : ()V
    //   39: return
    //   40: aload_0
    //   41: dup
    //   42: getfield p : I
    //   45: iconst_1
    //   46: iadd
    //   47: putfield p : I
    //   50: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   53: getfield field_1724 : Lnet/minecraft/class_746;
    //   56: invokevirtual method_31476 : ()Lnet/minecraft/class_1923;
    //   59: astore_1
    //   60: invokestatic d : ()I
    //   63: istore_2
    //   64: aload_0
    //   65: getfield q : Z
    //   68: ifne -> 81
    //   71: aload_0
    //   72: getfield p : I
    //   75: bipush #40
    //   77: irem
    //   78: ifne -> 85
    //   81: iconst_1
    //   82: goto -> 86
    //   85: iconst_0
    //   86: dup
    //   87: istore_3
    //   88: ifne -> 117
    //   91: aload_0
    //   92: getfield r : Lnet/minecraft/class_1923;
    //   95: ifnull -> 117
    //   98: aload_0
    //   99: getfield r : Lnet/minecraft/class_1923;
    //   102: aload_1
    //   103: invokevirtual equals : (Ljava/lang/Object;)Z
    //   106: ifeq -> 117
    //   109: aload_0
    //   110: getfield s : I
    //   113: iload_2
    //   114: if_icmpeq -> 639
    //   117: aload_0
    //   118: iload_3
    //   119: istore #4
    //   121: astore_3
    //   122: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   125: getfield field_1687 : Lnet/minecraft/class_638;
    //   128: ifnull -> 140
    //   131: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   134: getfield field_1724 : Lnet/minecraft/class_746;
    //   137: ifnonnull -> 143
    //   140: goto -> 624
    //   143: invokestatic d : ()I
    //   146: istore #5
    //   148: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   151: getfield field_1724 : Lnet/minecraft/class_746;
    //   154: invokevirtual method_31476 : ()Lnet/minecraft/class_1923;
    //   157: astore #6
    //   159: new java/util/ArrayList
    //   162: dup
    //   163: invokespecial <init> : ()V
    //   166: astore #7
    //   168: new java/util/HashSet
    //   171: dup
    //   172: invokespecial <init> : ()V
    //   175: astore #8
    //   177: iload #5
    //   179: ineg
    //   180: istore #9
    //   182: iload #9
    //   184: iload #5
    //   186: if_icmpgt -> 277
    //   189: iload #5
    //   191: ineg
    //   192: istore #10
    //   194: iload #10
    //   196: iload #5
    //   198: if_icmpgt -> 271
    //   201: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   204: getfield field_1687 : Lnet/minecraft/class_638;
    //   207: invokevirtual method_2935 : ()Lnet/minecraft/class_631;
    //   210: aload #6
    //   212: getfield field_9181 : I
    //   215: iload #9
    //   217: iadd
    //   218: aload #6
    //   220: getfield field_9180 : I
    //   223: iload #10
    //   225: iadd
    //   226: iconst_0
    //   227: invokevirtual method_12126 : (IIZ)Lnet/minecraft/class_2818;
    //   230: dup
    //   231: astore #11
    //   233: ifnull -> 265
    //   236: aload #7
    //   238: aload #11
    //   240: invokeinterface add : (Ljava/lang/Object;)Z
    //   245: pop
    //   246: aload #8
    //   248: aload #11
    //   250: invokevirtual method_12004 : ()Lnet/minecraft/class_1923;
    //   253: invokevirtual method_8324 : ()J
    //   256: invokestatic valueOf : (J)Ljava/lang/Long;
    //   259: invokeinterface add : (Ljava/lang/Object;)Z
    //   264: pop
    //   265: iinc #10, 1
    //   268: goto -> 194
    //   271: iinc #9, 1
    //   274: goto -> 182
    //   277: aload #7
    //   279: aload_3
    //   280: aload #6
    //   282: <illegal opcode> applyAsInt : (Lwater/client/gui/ScrollManager;Lnet/minecraft/class_1923;)Ljava/util/function/ToIntFunction;
    //   287: invokestatic comparingInt : (Ljava/util/function/ToIntFunction;)Ljava/util/Comparator;
    //   290: invokeinterface sort : (Ljava/util/Comparator;)V
    //   295: aload_3
    //   296: getfield l : Ljava/lang/Object;
    //   299: dup
    //   300: astore #9
    //   302: monitorenter
    //   303: aload_3
    //   304: getfield j : Ljava/util/ArrayDeque;
    //   307: aload #8
    //   309: <illegal opcode> test : (Ljava/util/Set;)Ljava/util/function/Predicate;
    //   314: invokevirtual removeIf : (Ljava/util/function/Predicate;)Z
    //   317: pop
    //   318: aload_3
    //   319: getfield k : Ljava/util/Set;
    //   322: aload #8
    //   324: invokeinterface retainAll : (Ljava/util/Collection;)Z
    //   329: pop
    //   330: aload #7
    //   332: invokeinterface iterator : ()Ljava/util/Iterator;
    //   337: astore #10
    //   339: aload #10
    //   341: invokeinterface hasNext : ()Z
    //   346: ifeq -> 429
    //   349: aload #10
    //   351: invokeinterface next : ()Ljava/lang/Object;
    //   356: checkcast net/minecraft/class_2818
    //   359: invokevirtual method_12004 : ()Lnet/minecraft/class_1923;
    //   362: invokevirtual method_8324 : ()J
    //   365: lstore #12
    //   367: iload #4
    //   369: ifne -> 389
    //   372: aload_3
    //   373: getfield g : Ljava/util/Map;
    //   376: lload #12
    //   378: invokestatic valueOf : (J)Ljava/lang/Long;
    //   381: invokeinterface containsKey : (Ljava/lang/Object;)Z
    //   386: ifne -> 393
    //   389: iconst_1
    //   390: goto -> 394
    //   393: iconst_0
    //   394: ifeq -> 426
    //   397: aload_3
    //   398: getfield k : Ljava/util/Set;
    //   401: lload #12
    //   403: invokestatic valueOf : (J)Ljava/lang/Long;
    //   406: invokeinterface add : (Ljava/lang/Object;)Z
    //   411: ifeq -> 426
    //   414: aload_3
    //   415: getfield j : Ljava/util/ArrayDeque;
    //   418: lload #12
    //   420: invokestatic valueOf : (J)Ljava/lang/Long;
    //   423: invokevirtual addLast : (Ljava/lang/Object;)V
    //   426: goto -> 339
    //   429: aload #9
    //   431: monitorexit
    //   432: goto -> 441
    //   435: astore_1
    //   436: aload #9
    //   438: monitorexit
    //   439: aload_1
    //   440: athrow
    //   441: aload_3
    //   442: aload #6
    //   444: astore #4
    //   446: astore_3
    //   447: new java/util/ArrayList
    //   450: dup
    //   451: invokespecial <init> : ()V
    //   454: astore #6
    //   456: aload_3
    //   457: getfield g : Ljava/util/Map;
    //   460: invokeinterface keySet : ()Ljava/util/Set;
    //   465: invokeinterface iterator : ()Ljava/util/Iterator;
    //   470: astore #7
    //   472: aload #7
    //   474: invokeinterface hasNext : ()Z
    //   479: ifeq -> 569
    //   482: aload #7
    //   484: invokeinterface next : ()Ljava/lang/Object;
    //   489: checkcast java/lang/Long
    //   492: astore #8
    //   494: new net/minecraft/class_1923
    //   497: dup
    //   498: aload #8
    //   500: invokevirtual longValue : ()J
    //   503: invokestatic method_8325 : (J)I
    //   506: aload #8
    //   508: invokevirtual longValue : ()J
    //   511: invokestatic method_8332 : (J)I
    //   514: invokespecial <init> : (II)V
    //   517: dup
    //   518: astore #9
    //   520: getfield field_9181 : I
    //   523: aload #4
    //   525: getfield field_9181 : I
    //   528: isub
    //   529: invokestatic abs : (I)I
    //   532: iload #5
    //   534: if_icmpgt -> 556
    //   537: aload #9
    //   539: getfield field_9180 : I
    //   542: aload #4
    //   544: getfield field_9180 : I
    //   547: isub
    //   548: invokestatic abs : (I)I
    //   551: iload #5
    //   553: if_icmple -> 566
    //   556: aload #6
    //   558: aload #8
    //   560: invokeinterface add : (Ljava/lang/Object;)Z
    //   565: pop
    //   566: goto -> 472
    //   569: aload #6
    //   571: invokeinterface iterator : ()Ljava/util/Iterator;
    //   576: astore #7
    //   578: aload #7
    //   580: invokeinterface hasNext : ()Z
    //   585: ifeq -> 624
    //   588: aload #7
    //   590: invokeinterface next : ()Ljava/lang/Object;
    //   595: checkcast java/lang/Long
    //   598: astore #8
    //   600: aload_3
    //   601: aload #8
    //   603: invokevirtual longValue : ()J
    //   606: invokevirtual b : (J)V
    //   609: aload_3
    //   610: getfield i : Ljava/util/Map;
    //   613: aload #8
    //   615: invokeinterface remove : (Ljava/lang/Object;)Ljava/lang/Object;
    //   620: pop
    //   621: goto -> 578
    //   624: aload_0
    //   625: iconst_0
    //   626: putfield q : Z
    //   629: aload_0
    //   630: aload_1
    //   631: putfield r : Lnet/minecraft/class_1923;
    //   634: aload_0
    //   635: iload_2
    //   636: putfield s : I
    //   639: iconst_0
    //   640: istore_1
    //   641: iload_1
    //   642: bipush #6
    //   644: if_icmpge -> 741
    //   647: aload_0
    //   648: getfield l : Ljava/lang/Object;
    //   651: dup
    //   652: astore_3
    //   653: monitorenter
    //   654: aload_0
    //   655: getfield j : Ljava/util/ArrayDeque;
    //   658: invokevirtual poll : ()Ljava/lang/Object;
    //   661: checkcast java/lang/Long
    //   664: dup
    //   665: astore_2
    //   666: ifnull -> 680
    //   669: aload_0
    //   670: getfield k : Ljava/util/Set;
    //   673: aload_2
    //   674: invokeinterface remove : (Ljava/lang/Object;)Z
    //   679: pop
    //   680: aload_3
    //   681: monitorexit
    //   682: goto -> 690
    //   685: astore_2
    //   686: aload_3
    //   687: monitorexit
    //   688: aload_2
    //   689: athrow
    //   690: aload_2
    //   691: ifnull -> 741
    //   694: aload_2
    //   695: invokevirtual longValue : ()J
    //   698: invokestatic method_8325 : (J)I
    //   701: istore_3
    //   702: aload_2
    //   703: invokevirtual longValue : ()J
    //   706: invokestatic method_8332 : (J)I
    //   709: istore_2
    //   710: getstatic water/client/gui/ScrollManager.mc : Lnet/minecraft/class_310;
    //   713: getfield field_1687 : Lnet/minecraft/class_638;
    //   716: invokevirtual method_2935 : ()Lnet/minecraft/class_631;
    //   719: iload_3
    //   720: iload_2
    //   721: iconst_0
    //   722: invokevirtual method_12126 : (IIZ)Lnet/minecraft/class_2818;
    //   725: dup
    //   726: astore_2
    //   727: ifnull -> 735
    //   730: aload_0
    //   731: aload_2
    //   732: invokevirtual a : (Lnet/minecraft/class_2818;)V
    //   735: iinc #1, 1
    //   738: goto -> 641
    //   741: return
    // Exception table:
    //   from	to	target	type
    //   303	432	435	finally
    //   654	682	685	finally
  }
  
  public final void onPacketReceive(class_2596<?> paramclass_2596) {
    class_2672 class_2672;
    if (mc.field_1687 == null)
      return; 
    if (paramclass_2596 instanceof class_2672) {
      class_2672 = (class_2672)paramclass_2596;
      a(class_1923.method_8331(class_2672.method_11523(), class_2672.method_11524()));
      return;
    } 
    if (class_2672 instanceof class_2637) {
      ((class_2637)class_2672).method_30621((paramclass_2338, paramclass_2680) -> a((new class_1923(paramclass_2338)).method_8324()));
      return;
    } 
    if (class_2672 instanceof class_2626) {
      class_2626 class_2626 = (class_2626)class_2672;
      a((new class_1923(class_2626.method_11309())).method_8324());
    } 
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null || mc.field_1724 == null || this.g.isEmpty())
      return; 
    if (!((Boolean)this.e.getValue()).booleanValue() && !((Boolean)this.f.getValue()).booleanValue())
      return; 
    Set<class_2248> set;
    if ((set = this.n).isEmpty())
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_2432 = ShaderUtil.getCameraPos(class_4184);
    class_243 class_2433 = ShaderUtil.getCameraForward(class_4184);
    class_243 class_2431 = ShaderUtil.getCameraRight(class_4184);
    class_243 class_2434 = ShaderUtil.getCameraUp(class_2433, class_2431);
    class_243 class_2435 = class_2433.method_1021(150.0D);
    double d = (d() * 16.0D + 16.0D) * (d() * 16.0D + 16.0D);
    null = ShaderUtil.beginWorldBatch(paramclass_4587);
    boolean bool = false;
    GL11.glDisable(2929);
    try {
      boolean bool1;
      Iterator<Set> iterator = this.g.values().iterator();
      while (iterator.hasNext()) {
        Iterator<class_2338> iterator1 = ((Set)iterator.next()).iterator();
        while (iterator1.hasNext()) {
          class_2338 class_2338;
          if ((class_2338 = iterator1.next()).method_40081(mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321()) <= d) {
            class_2248 class_2248;
            if ((class_2248 = this.h.get(class_2338)) == null)
              class_2248 = mc.field_1687.method_8320(class_2338).method_26204(); 
            if (set.contains(class_2248)) {
              Color color2 = a(class_2248, 110);
              double d1 = class_2338.method_10263() - class_2432.field_1352;
              double d2 = class_2338.method_10264() - class_2432.field_1351;
              double d3 = class_2338.method_10260() - class_2432.field_1350;
              Color color1 = new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 255);
              if (((Boolean)this.e.getValue()).booleanValue()) {
                null.renderOutlineBox(d1 + 0.0625D, d2 + 0.0625D, d3 + 0.0625D, d1 + 1.0D - 0.0625D, d2 + 1.0D - 0.0625D, d3 + 1.0D - 0.0625D, color1);
                null.renderFilledBox(d1 + 0.0625D, d2 + 0.0625D, d3 + 0.0625D, d1 + 1.0D - 0.0625D, d2 + 1.0D - 0.0625D, d3 + 1.0D - 0.0625D, color2);
              } 
              if (((Boolean)this.f.getValue()).booleanValue()) {
                class_243 class_243 = ShaderUtil.getSpreadTracerEnd(new class_243(d1 + 0.5D, d2 + 0.5D, d3 + 0.5D), class_2433, class_2431, class_2434, 24.0D, 2.75D);
                null.renderLine(color1, class_2435, class_243, ConfigSerializer.tracerLineWidth());
              } 
              bool1 = true;
            } 
          } 
        } 
      } 
      if (bool1)
        null.flush(); 
      return;
    } finally {
      GL11.glEnable(2929);
    } 
  }
  
  private void c() {
    long l;
    if ((l = this.a.getVersion()) == this.o)
      return; 
    this.o = l;
    this.n = Set.copyOf(this.a.getSelectedBlocks());
    e();
    this.q = true;
  }
  
  public final boolean isSelected(class_2248 paramclass_2248) {
    c();
    return this.a.contains(paramclass_2248);
  }
  
  public final int getSelectedCount() {
    c();
    return this.a.size();
  }
  
  public final Set<class_2248> getSelectedBlocks() {
    return new LinkedHashSet<>(this.a.getSelectedBlocks());
  }
  
  public final void setSelectedBlocks(Set<class_2248> paramSet) {
    this.a.clear();
    for (class_2248 class_2248 : paramSet)
      this.a.toggle(class_2248); 
    this.q = true;
  }
  
  public final boolean isNotifyEnabled() {
    return ((Boolean)this.d.getValue()).booleanValue();
  }
  
  public final void setNotifyEnabled(boolean paramBoolean) {
    this.d.setValue(Boolean.valueOf(paramBoolean));
  }
  
  public final boolean isTracersEnabled() {
    return ((Boolean)this.f.getValue()).booleanValue();
  }
  
  public final void setTracersEnabled(boolean paramBoolean) {
    this.f.setValue(Boolean.valueOf(paramBoolean));
  }
  
  public final void setBlockColors(Map<class_2248, Color> paramMap) {
    this.m.clear();
    this.m.putAll(paramMap);
  }
  
  public final Map<class_2248, Color> getBlockColors() {
    return new LinkedHashMap<>(this.m);
  }
  
  private void a(long paramLong) {
    synchronized (this.l) {
      if (this.k.contains(Long.valueOf(paramLong))) {
        this.j.remove(Long.valueOf(paramLong));
        this.j.addFirst(Long.valueOf(paramLong));
        return;
      } 
      if (!this.k.add(Long.valueOf(paramLong)))
        return; 
      this.j.addFirst(Long.valueOf(paramLong));
      return;
    } 
  }
  
  private void a(class_2818 paramclass_2818) {
    Set<class_2248> set;
    if ((set = this.n).isEmpty())
      return; 
    int i = mc.field_1687.method_31607();
    int j = mc.field_1687.method_31607() + mc.field_1687.method_31605();
    int k = mc.field_1687.method_32891();
    class_1923 class_19231;
    long l = (class_19231 = paramclass_2818.method_12004()).method_8324();
    Set set1 = this.g.get(Long.valueOf(l));
    HashSet<class_2338> hashSet = new HashSet();
    class_2248 class_2248 = null;
    class_2338 class_2338 = null;
    class_2826[] arrayOfClass_2826 = paramclass_2818.method_12006();
    for (byte b = 0; b < arrayOfClass_2826.length; b++) {
      class_2826 class_2826;
      int m;
      if ((class_2826 = arrayOfClass_2826[b]) != null && !class_2826.method_38292() && (m = (k + b) * 16) + 16 > i && m < j)
        for (byte b1 = 0; b1 < 16; b1++) {
          for (byte b2 = 0; b2 < 16; b2++) {
            for (byte b3 = 0; b3 < 16; b3++) {
              class_2248 class_22481 = class_2826.method_12254(b1, b3, b2).method_26204();
              if (set.contains(class_22481)) {
                class_2338 class_23381 = new class_2338(class_19231.method_8326() + b1, m + b3, class_19231.method_8328() + b2);
                hashSet.add(class_23381);
                this.h.put(class_23381, class_22481);
                if (class_2248 == null && (set1 == null || !set1.contains(class_23381))) {
                  class_2248 = class_22481;
                  class_2338 = class_23381;
                } 
              } 
            } 
          } 
        }  
    } 
    if (set1 != null)
      for (class_2338 class_23381 : set1) {
        if (!hashSet.contains(class_23381))
          this.h.remove(class_23381); 
      }  
    if (hashSet.isEmpty()) {
      b(l);
      this.i.remove(Long.valueOf(l));
      return;
    } 
    this.g.put(Long.valueOf(l), hashSet);
    if (class_2248 != null && class_2338 != null) {
      class_2338 class_23381 = class_2338;
      class_2248 class_22481 = class_2248;
      ScrollManager scrollManager;
      if (!((Boolean)(scrollManager = this).d.getValue()).booleanValue() || mc.field_1724 == null)
        return; 
      long l1 = System.currentTimeMillis();
      long l2 = ((Long)scrollManager.i.getOrDefault(Long.valueOf(l), Long.valueOf(0L))).longValue();
      if (l1 - l2 >= 750L) {
        scrollManager.i.put(Long.valueOf(l), Long.valueOf(l1));
        class_2248 class_22482 = class_22481;
        class_1799 class_1799;
        ClickGUIManager.INSTANCE.push(a(class_22481) + " found", "X " + class_23381.method_10263() + "  Y " + class_23381.method_10264() + "  Z " + class_23381.method_10260(), (class_1799 = new class_1799((class_1935)class_22482.method_8389())).method_7960() ? class_1799.field_8037 : class_1799, scrollManager.a(class_22481, 255).getRGB());
        mc.field_1687.method_43128((class_1297)mc.field_1724, mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321(), class_3417.field_14627, class_3419.field_15250, 0.6F, 0.95F);
      } 
    } 
  }
  
  private static int d() {
    return mc.field_1690.method_38521();
  }
  
  private void b(long paramLong) {
    Set set;
    if ((set = this.g.remove(Long.valueOf(paramLong))) == null)
      return; 
    for (class_2338 class_2338 : set)
      this.h.remove(class_2338); 
  }
  
  private Color a(class_2248 paramclass_2248, int paramInt) {
    Color color;
    if ((color = this.m.get(paramclass_2248)) != null)
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), paramInt); 
    class_2960 class_2960;
    String str = ((class_2960 = class_7923.field_41175.method_10221(paramclass_2248)) == null) ? "" : class_2960.method_12832();
    return (paramclass_2248 == class_2246.field_10260) ? new Color(138, 126, 166, paramInt) : (str.contains("diamond") ? new Color(0, 255, 255, paramInt) : (str.contains("ancient_debris") ? new Color(196, 120, 72, paramInt) : (str.contains("emerald") ? new Color(0, 255, 127, paramInt) : (str.contains("gold") ? new Color(255, 215, 0, paramInt) : (str.contains("iron") ? new Color(213, 213, 213, paramInt) : (str.contains("redstone") ? new Color(255, 70, 70, paramInt) : (str.contains("lapis") ? new Color(70, 110, 255, paramInt) : new Color(255, 255, 0, paramInt))))))));
  }
  
  private static String a(class_2248 paramclass_2248) {
    try {
      return paramclass_2248.method_9518().getString();
    } catch (Exception exception) {
      class_2960 class_2960;
      return ((class_2960 = class_7923.field_41175.method_10221(paramclass_2248)) == null) ? "Block" : class_2960.toString();
    } 
  }
  
  private void e() {
    this.g.clear();
    this.h.clear();
    this.i.clear();
    synchronized (this.l) {
      this.j.clear();
      this.k.clear();
      return;
    } 
  }
  
  public static String a() {
    return "V";
  }
  
  private static boolean f() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\gui\ScrollManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */