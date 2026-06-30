package water.client.module;

import com.water.module.Category;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_634;
import water.client.Module;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;

public final class SpawnerBot extends Module {
  private final ModeSetting a = new ModeSetting("Mode", "Spawner", new String[] { "Spawner", "Orders" });
  
  private final Setting<Integer> d = new Setting("Delay", Integer.valueOf(300), Integer.valueOf(100), Integer.valueOf(2000));
  
  private a e = a.SPAWNER_OPEN_MENU;
  
  private String f = (String)this.a.getValue();
  
  private long g;
  
  private int h;
  
  private long i;
  
  private boolean j;
  
  public SpawnerBot() {
    super("BoneDropper", Category.DONUT);
    addSetting((Setting)this.a);
    addSetting(this.d);
  }
  
  public final void onEnable() {
    d();
  }
  
  public final void onDisable() {
    this.e = a.SPAWNER_OPEN_MENU;
    this.g = 0L;
  }
  
  public final void onTick() {
    // Byte code:
    //   0: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   3: getfield field_1724 : Lnet/minecraft/class_746;
    //   6: ifnull -> 27
    //   9: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   12: getfield field_1687 : Lnet/minecraft/class_638;
    //   15: ifnull -> 27
    //   18: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   21: getfield field_1761 : Lnet/minecraft/class_636;
    //   24: ifnonnull -> 28
    //   27: return
    //   28: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   31: getfield field_1755 : Lnet/minecraft/class_437;
    //   34: ifnull -> 50
    //   37: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   40: getfield field_1755 : Lnet/minecraft/class_437;
    //   43: instanceof net/minecraft/class_465
    //   46: ifne -> 50
    //   49: return
    //   50: aload_0
    //   51: getfield a : Lwater/client/setting/ModeSetting;
    //   54: invokevirtual getValue : ()Ljava/lang/Object;
    //   57: checkcast java/lang/String
    //   60: aload_0
    //   61: getfield f : Ljava/lang/String;
    //   64: invokevirtual equalsIgnoreCase : (Ljava/lang/String;)Z
    //   67: ifne -> 74
    //   70: aload_0
    //   71: invokevirtual d : ()V
    //   74: invokestatic currentTimeMillis : ()J
    //   77: aload_0
    //   78: getfield g : J
    //   81: lcmp
    //   82: ifge -> 86
    //   85: return
    //   86: aload_0
    //   87: getfield a : Lwater/client/setting/ModeSetting;
    //   90: ldc 'Spawner'
    //   92: invokevirtual is : (Ljava/lang/String;)Z
    //   95: ifeq -> 685
    //   98: aload_0
    //   99: dup
    //   100: astore_1
    //   101: getfield e : Lwater/client/module/SpawnerBot$a;
    //   104: invokevirtual ordinal : ()I
    //   107: tableswitch default -> 673, 0 -> 144, 1 -> 243, 2 -> 261, 3 -> 295, 4 -> 504, 5 -> 672
    //   144: invokestatic c : ()Z
    //   147: ifeq -> 162
    //   150: aload_1
    //   151: getstatic water/client/module/SpawnerBot$a.SPAWNER_WAIT_MENU : Lwater/client/module/SpawnerBot$a;
    //   154: putfield e : Lwater/client/module/SpawnerBot$a;
    //   157: aload_1
    //   158: invokevirtual e : ()V
    //   161: return
    //   162: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   165: getfield field_1765 : Lnet/minecraft/class_239;
    //   168: dup
    //   169: astore_3
    //   170: instanceof net/minecraft/class_3965
    //   173: ifeq -> 196
    //   176: aload_3
    //   177: checkcast net/minecraft/class_3965
    //   180: astore_3
    //   181: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   184: getfield field_1765 : Lnet/minecraft/class_239;
    //   187: invokevirtual method_17783 : ()Lnet/minecraft/class_239$class_240;
    //   190: getstatic net/minecraft/class_239$class_240.field_1332 : Lnet/minecraft/class_239$class_240;
    //   193: if_acmpeq -> 199
    //   196: goto -> 231
    //   199: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   202: getfield field_1761 : Lnet/minecraft/class_636;
    //   205: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   208: getfield field_1724 : Lnet/minecraft/class_746;
    //   211: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
    //   214: aload_3
    //   215: invokevirtual method_2896 : (Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;
    //   218: pop
    //   219: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   222: getfield field_1724 : Lnet/minecraft/class_746;
    //   225: getstatic net/minecraft/class_1268.field_5808 : Lnet/minecraft/class_1268;
    //   228: invokevirtual method_6104 : (Lnet/minecraft/class_1268;)V
    //   231: aload_1
    //   232: getstatic water/client/module/SpawnerBot$a.SPAWNER_WAIT_MENU : Lwater/client/module/SpawnerBot$a;
    //   235: putfield e : Lwater/client/module/SpawnerBot$a;
    //   238: aload_1
    //   239: invokevirtual e : ()V
    //   242: return
    //   243: invokestatic c : ()Z
    //   246: ifeq -> 673
    //   249: aload_1
    //   250: getstatic water/client/module/SpawnerBot$a.SPAWNER_SCAN_GRID : Lwater/client/module/SpawnerBot$a;
    //   253: putfield e : Lwater/client/module/SpawnerBot$a;
    //   256: aload_1
    //   257: invokevirtual e : ()V
    //   260: return
    //   261: invokestatic a : ()Lnet/minecraft/class_1703;
    //   264: dup
    //   265: astore #4
    //   267: ifnull -> 673
    //   270: aload #4
    //   272: invokestatic a : (Lnet/minecraft/class_1703;)Z
    //   275: ifne -> 283
    //   278: aload_1
    //   279: invokevirtual e : ()V
    //   282: return
    //   283: aload_1
    //   284: getstatic water/client/module/SpawnerBot$a.SPAWNER_CLICK_DROPPER : Lwater/client/module/SpawnerBot$a;
    //   287: putfield e : Lwater/client/module/SpawnerBot$a;
    //   290: aload_1
    //   291: invokevirtual e : ()V
    //   294: return
    //   295: invokestatic a : ()Lnet/minecraft/class_1703;
    //   298: dup
    //   299: astore #4
    //   301: ifnull -> 673
    //   304: aload #4
    //   306: invokestatic c : (Lnet/minecraft/class_1703;)Ljava/util/List;
    //   309: dup
    //   310: astore_3
    //   311: invokeinterface isEmpty : ()Z
    //   316: ifne -> 430
    //   319: aload_3
    //   320: invokeinterface stream : ()Ljava/util/stream/Stream;
    //   325: <illegal opcode> applyAsInt : ()Ljava/util/function/ToIntFunction;
    //   330: invokeinterface mapToInt : (Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;
    //   335: invokeinterface max : ()Ljava/util/OptionalInt;
    //   340: ldc -2147483648
    //   342: invokevirtual orElse : (I)I
    //   345: istore #5
    //   347: aload_3
    //   348: getstatic water/client/module/SpawnerBot$b.DROPPER : Lwater/client/module/SpawnerBot$b;
    //   351: iconst_1
    //   352: iload #5
    //   354: invokestatic a : (Ljava/util/List;Lwater/client/module/SpawnerBot$b;ZI)Lnet/minecraft/class_1735;
    //   357: dup
    //   358: astore #5
    //   360: ifnull -> 368
    //   363: aload #5
    //   365: goto -> 431
    //   368: aload_3
    //   369: getstatic water/client/module/SpawnerBot$b.DROPPER : Lwater/client/module/SpawnerBot$b;
    //   372: iconst_1
    //   373: ldc -2147483648
    //   375: invokestatic a : (Ljava/util/List;Lwater/client/module/SpawnerBot$b;ZI)Lnet/minecraft/class_1735;
    //   378: dup
    //   379: astore_2
    //   380: ifnull -> 387
    //   383: aload_2
    //   384: goto -> 431
    //   387: aload_3
    //   388: invokeinterface size : ()I
    //   393: iconst_1
    //   394: isub
    //   395: istore_2
    //   396: iload_2
    //   397: iflt -> 430
    //   400: aload_3
    //   401: iload_2
    //   402: invokeinterface get : (I)Ljava/lang/Object;
    //   407: checkcast net/minecraft/class_1735
    //   410: dup
    //   411: astore #5
    //   413: invokevirtual method_7682 : ()Z
    //   416: ifeq -> 424
    //   419: aload #5
    //   421: goto -> 431
    //   424: iinc #2, -1
    //   427: goto -> 396
    //   430: aconst_null
    //   431: dup
    //   432: astore #5
    //   434: ifnonnull -> 442
    //   437: aload_1
    //   438: invokevirtual e : ()V
    //   441: return
    //   442: aload_1
    //   443: aload #4
    //   445: invokestatic a : (Lnet/minecraft/class_1703;)Z
    //   448: putfield j : Z
    //   451: aload_1
    //   452: getfield j : Z
    //   455: ifne -> 470
    //   458: aload_1
    //   459: getstatic water/client/module/SpawnerBot$a.SPAWNER_SCAN_GRID : Lwater/client/module/SpawnerBot$a;
    //   462: putfield e : Lwater/client/module/SpawnerBot$a;
    //   465: aload_1
    //   466: invokevirtual e : ()V
    //   469: return
    //   470: aload_1
    //   471: getstatic net/minecraft/class_1802.field_8606 : Lnet/minecraft/class_1792;
    //   474: invokestatic a : (Lnet/minecraft/class_1792;)I
    //   477: putfield h : I
    //   480: aload_1
    //   481: invokestatic currentTimeMillis : ()J
    //   484: putfield i : J
    //   487: aload #5
    //   489: invokestatic a : (Lnet/minecraft/class_1735;)V
    //   492: aload_1
    //   493: getstatic water/client/module/SpawnerBot$a.SPAWNER_WAIT_DROP_CONFIRM : Lwater/client/module/SpawnerBot$a;
    //   496: putfield e : Lwater/client/module/SpawnerBot$a;
    //   499: aload_1
    //   500: invokevirtual e : ()V
    //   503: return
    //   504: invokestatic currentTimeMillis : ()J
    //   507: lstore #4
    //   509: invokestatic a : ()Lnet/minecraft/class_1703;
    //   512: astore_2
    //   513: aload_1
    //   514: getfield j : Z
    //   517: ifeq -> 535
    //   520: aload_2
    //   521: ifnull -> 535
    //   524: aload_2
    //   525: invokestatic a : (Lnet/minecraft/class_1703;)Z
    //   528: ifne -> 535
    //   531: iconst_1
    //   532: goto -> 536
    //   535: iconst_0
    //   536: istore_3
    //   537: getstatic net/minecraft/class_1802.field_8606 : Lnet/minecraft/class_1792;
    //   540: invokestatic a : (Lnet/minecraft/class_1792;)I
    //   543: aload_1
    //   544: getfield h : I
    //   547: if_icmple -> 554
    //   550: iconst_1
    //   551: goto -> 555
    //   554: iconst_0
    //   555: istore #6
    //   557: iload_3
    //   558: ifne -> 566
    //   561: iload #6
    //   563: ifeq -> 622
    //   566: aload_2
    //   567: ifnull -> 607
    //   570: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   573: getfield field_1724 : Lnet/minecraft/class_746;
    //   576: ifnull -> 607
    //   579: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   582: getfield field_1755 : Lnet/minecraft/class_437;
    //   585: instanceof net/minecraft/class_465
    //   588: ifeq -> 607
    //   591: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   594: getfield field_1724 : Lnet/minecraft/class_746;
    //   597: invokevirtual method_7346 : ()V
    //   600: getstatic water/client/module/SpawnerBot.mc : Lnet/minecraft/class_310;
    //   603: aconst_null
    //   604: invokevirtual method_1507 : (Lnet/minecraft/class_437;)V
    //   607: aload_1
    //   608: getstatic water/client/module/SpawnerBot$a.SPAWNER_DONE : Lwater/client/module/SpawnerBot$a;
    //   611: putfield e : Lwater/client/module/SpawnerBot$a;
    //   614: aload_1
    //   615: ldc2_w 9223372036854775807
    //   618: putfield g : J
    //   621: return
    //   622: aload_1
    //   623: getfield i : J
    //   626: lconst_0
    //   627: lcmp
    //   628: ifle -> 667
    //   631: lload #4
    //   633: aload_1
    //   634: getfield i : J
    //   637: lsub
    //   638: ldc2_w 4000
    //   641: lcmp
    //   642: ifle -> 667
    //   645: aload_1
    //   646: aload_2
    //   647: ifnonnull -> 656
    //   650: getstatic water/client/module/SpawnerBot$a.SPAWNER_OPEN_MENU : Lwater/client/module/SpawnerBot$a;
    //   653: goto -> 659
    //   656: getstatic water/client/module/SpawnerBot$a.SPAWNER_SCAN_GRID : Lwater/client/module/SpawnerBot$a;
    //   659: putfield e : Lwater/client/module/SpawnerBot$a;
    //   662: aload_1
    //   663: invokevirtual e : ()V
    //   666: return
    //   667: aload_1
    //   668: invokevirtual e : ()V
    //   671: return
    //   672: return
    //   673: aload_1
    //   674: getstatic water/client/module/SpawnerBot$a.SPAWNER_OPEN_MENU : Lwater/client/module/SpawnerBot$a;
    //   677: putfield e : Lwater/client/module/SpawnerBot$a;
    //   680: aload_1
    //   681: invokevirtual e : ()V
    //   684: return
    //   685: aload_0
    //   686: dup
    //   687: astore_1
    //   688: getfield e : Lwater/client/module/SpawnerBot$a;
    //   691: invokevirtual ordinal : ()I
    //   694: tableswitch default -> 871, 6 -> 740, 7 -> 776, 8 -> 805, 9 -> 816, 10 -> 827, 11 -> 838, 12 -> 849, 13 -> 860
    //   740: invokestatic c : ()Z
    //   743: ifne -> 764
    //   746: ldc_w '/order'
    //   749: invokestatic a : (Ljava/lang/String;)V
    //   752: aload_1
    //   753: getstatic water/client/module/SpawnerBot$a.ORDERS_WAIT_MENU : Lwater/client/module/SpawnerBot$a;
    //   756: putfield e : Lwater/client/module/SpawnerBot$a;
    //   759: aload_1
    //   760: invokevirtual e : ()V
    //   763: return
    //   764: aload_1
    //   765: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_CHEST_ONE : Lwater/client/module/SpawnerBot$a;
    //   768: putfield e : Lwater/client/module/SpawnerBot$a;
    //   771: aload_1
    //   772: invokevirtual e : ()V
    //   775: return
    //   776: invokestatic c : ()Z
    //   779: ifne -> 793
    //   782: ldc_w '/order'
    //   785: invokestatic a : (Ljava/lang/String;)V
    //   788: aload_1
    //   789: invokevirtual e : ()V
    //   792: return
    //   793: aload_1
    //   794: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_CHEST_ONE : Lwater/client/module/SpawnerBot$a;
    //   797: putfield e : Lwater/client/module/SpawnerBot$a;
    //   800: aload_1
    //   801: invokevirtual e : ()V
    //   804: return
    //   805: aload_1
    //   806: getstatic water/client/module/SpawnerBot$b.CHEST : Lwater/client/module/SpawnerBot$b;
    //   809: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_BONE : Lwater/client/module/SpawnerBot$a;
    //   812: invokevirtual a : (Lwater/client/module/SpawnerBot$b;Lwater/client/module/SpawnerBot$a;)V
    //   815: return
    //   816: aload_1
    //   817: getstatic water/client/module/SpawnerBot$b.BONE : Lwater/client/module/SpawnerBot$b;
    //   820: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_CHEST_TWO : Lwater/client/module/SpawnerBot$a;
    //   823: invokevirtual a : (Lwater/client/module/SpawnerBot$b;Lwater/client/module/SpawnerBot$a;)V
    //   826: return
    //   827: aload_1
    //   828: getstatic water/client/module/SpawnerBot$b.CHEST : Lwater/client/module/SpawnerBot$b;
    //   831: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_DROPPER_ONE : Lwater/client/module/SpawnerBot$a;
    //   834: invokevirtual a : (Lwater/client/module/SpawnerBot$b;Lwater/client/module/SpawnerBot$a;)V
    //   837: return
    //   838: aload_1
    //   839: getstatic water/client/module/SpawnerBot$b.DROPPER : Lwater/client/module/SpawnerBot$b;
    //   842: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_ARROW : Lwater/client/module/SpawnerBot$a;
    //   845: invokevirtual a : (Lwater/client/module/SpawnerBot$b;Lwater/client/module/SpawnerBot$a;)V
    //   848: return
    //   849: aload_1
    //   850: getstatic water/client/module/SpawnerBot$b.ARROW : Lwater/client/module/SpawnerBot$b;
    //   853: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_DROPPER_TWO : Lwater/client/module/SpawnerBot$a;
    //   856: invokevirtual a : (Lwater/client/module/SpawnerBot$b;Lwater/client/module/SpawnerBot$a;)V
    //   859: return
    //   860: aload_1
    //   861: getstatic water/client/module/SpawnerBot$b.DROPPER : Lwater/client/module/SpawnerBot$b;
    //   864: getstatic water/client/module/SpawnerBot$a.ORDERS_CLICK_CHEST_ONE : Lwater/client/module/SpawnerBot$a;
    //   867: invokevirtual a : (Lwater/client/module/SpawnerBot$b;Lwater/client/module/SpawnerBot$a;)V
    //   870: return
    //   871: aload_1
    //   872: getstatic water/client/module/SpawnerBot$a.ORDERS_SEND_COMMAND : Lwater/client/module/SpawnerBot$a;
    //   875: putfield e : Lwater/client/module/SpawnerBot$a;
    //   878: aload_1
    //   879: invokevirtual e : ()V
    //   882: return
  }
  
  private void a(b paramb, a parama) {
    class_1703 class_1703;
    if ((class_1703 = a()) == null) {
      a("/order");
      e();
      return;
    } 
    class_1735 class_1735;
    if ((class_1735 = a(class_1703, paramb, (paramb == b.DROPPER || paramb == b.ARROW))) == null) {
      e();
      return;
    } 
    a(class_1735);
    this.e = parama;
    e();
  }
  
  private static boolean a(class_1703 paramclass_1703) {
    List<class_1735> list;
    if ((list = b(paramclass_1703)).isEmpty())
      return false; 
    Iterator<class_1735> iterator = list.iterator();
    while (iterator.hasNext()) {
      class_1735 class_1735;
      class_1799 class_1799;
      if ((class_1735 = iterator.next()).method_7682() && ((class_1799 = class_1735.method_7677()).method_7960() || !a(class_1799, b.BONE)))
        return false; 
    } 
    return true;
  }
  
  private static List<class_1735> b(class_1703 paramclass_1703) {
    List<class_1735> list;
    if ((list = c(paramclass_1703)).isEmpty())
      return List.of(); 
    int i = list.stream().mapToInt(paramclass_1735 -> paramclass_1735.field_7872).max().orElse(-2147483648);
    ArrayList<class_1735> arrayList = new ArrayList();
    Iterator<class_1735> iterator = list.iterator();
    while (iterator.hasNext()) {
      class_1735 class_1735;
      if ((class_1735 = iterator.next()).field_7872 < i)
        arrayList.add(class_1735); 
    } 
    return arrayList.isEmpty() ? list : arrayList;
  }
  
  private static class_1735 a(class_1703 paramclass_1703, b paramb, boolean paramBoolean) {
    return a(c(paramclass_1703), paramb, paramBoolean, -2147483648);
  }
  
  private static class_1735 a(List<class_1735> paramList, b paramb, boolean paramBoolean, int paramInt) {
    class_1735 class_1735 = null;
    Iterator<class_1735> iterator = paramList.iterator();
    while (iterator.hasNext()) {
      class_1735 class_17351;
      if ((class_17351 = iterator.next()).method_7682() && (paramInt == Integer.MIN_VALUE || class_17351.field_7872 == paramInt) && a(class_17351.method_7677(), paramb)) {
        if (class_1735 == null) {
          class_1735 = class_17351;
          continue;
        } 
        if (paramBoolean) {
          if (class_17351.field_7872 > class_1735.field_7872 || (class_17351.field_7872 == class_1735.field_7872 && class_17351.field_7873 >= class_1735.field_7873))
            class_1735 = class_17351; 
          continue;
        } 
        if (class_17351.field_7872 < class_1735.field_7872 || (class_17351.field_7872 == class_1735.field_7872 && class_17351.field_7873 < class_1735.field_7873))
          class_1735 = class_17351; 
      } 
    } 
    return class_1735;
  }
  
  private static boolean a(class_1799 paramclass_1799, b paramb) {
    if (paramclass_1799 == null || paramclass_1799.method_7960())
      return false; 
    class_1792 class_1792 = paramclass_1799.method_7909();
    String str = paramclass_1799.method_7964().getString().toLowerCase(Locale.ROOT);
    switch (paramb.ordinal()) {
      default:
        throw new MatchException(null, null);
      case 0:
        return (class_1792 == class_1802.field_8606 || str.contains("bone"));
      case 1:
        return (class_1792 == class_1802.field_8106 || class_1792 == class_1802.field_8247 || class_1792 == class_1802.field_8466 || str.contains("chest") || str.contains("truhe"));
      case 2:
        return (class_1792 == class_1802.field_8878 || str.contains("dropper"));
      case 3:
        break;
    } 
    return (class_1792 == class_1802.field_8107 || str.contains("arrow") || str.contains("pfeil"));
  }
  
  private static List<class_1735> c(class_1703 paramclass_1703) {
    if (paramclass_1703 == null || paramclass_1703.field_7761 == null || paramclass_1703.field_7761.isEmpty())
      return List.of(); 
    int i;
    if ((i = Math.max(0, paramclass_1703.field_7761.size() - 36)) == 0)
      i = paramclass_1703.field_7761.size(); 
    ArrayList<class_1735> arrayList = new ArrayList(i);
    for (byte b = 0; b < i; b++)
      arrayList.add((class_1735)paramclass_1703.field_7761.get(b)); 
    return arrayList;
  }
  
  private static int a(class_1792 paramclass_1792) {
    if (mc.field_1724 == null)
      return 0; 
    int i = 0;
    for (byte b = 0; b < mc.field_1724.method_31548().method_5439(); b++) {
      class_1799 class_1799;
      if (!(class_1799 = mc.field_1724.method_31548().method_5438(b)).method_7960() && class_1799.method_31574(paramclass_1792))
        i += class_1799.method_7947(); 
    } 
    return i;
  }
  
  private static void a(class_1735 paramclass_1735) {
    if (paramclass_1735 == null || mc.field_1724 == null || mc.field_1761 == null)
      return; 
    mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, paramclass_1735.field_7874, 0, class_1713.field_7790, (class_1657)mc.field_1724);
  }
  
  private static class_1703 a() {
    return (!(mc.field_1755 instanceof net.minecraft.class_465) || mc.field_1724 == null) ? null : mc.field_1724.field_7512;
  }
  
  private static boolean c() {
    return (a() != null);
  }
  
  private static void a(String paramString) {
    class_634 class_634;
    if ((class_634 = (class_634)((mc.field_1724 != null) ? mc.field_1724.field_3944 : mc.method_1562())) == null)
      return; 
    String str = paramString.startsWith("/") ? paramString.substring(1) : paramString;
    try {
      class_634.method_45730(str);
      return;
    } catch (Throwable throwable) {
      class_634.method_45729(paramString);
      return;
    } 
  }
  
  private void d() {
    this.f = (String)this.a.getValue();
    this.e = this.a.is("Spawner") ? a.SPAWNER_OPEN_MENU : a.ORDERS_SEND_COMMAND;
    this.g = 0L;
    this.h = 0;
    this.i = 0L;
    this.j = false;
  }
  
  private void e() {
    this.g = System.currentTimeMillis() + ((Integer)this.d.getValue()).intValue();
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
  
  private enum a {
    SPAWNER_OPEN_MENU, SPAWNER_WAIT_MENU, SPAWNER_SCAN_GRID, SPAWNER_CLICK_DROPPER, SPAWNER_WAIT_DROP_CONFIRM, SPAWNER_DONE, ORDERS_SEND_COMMAND, ORDERS_WAIT_MENU, ORDERS_CLICK_CHEST_ONE, ORDERS_CLICK_BONE, ORDERS_CLICK_CHEST_TWO, ORDERS_CLICK_DROPPER_ONE, ORDERS_CLICK_ARROW, ORDERS_CLICK_DROPPER_TWO;
  }
  
  private enum b {
    BONE, CHEST, DROPPER, ARROW;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SpawnerBot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */