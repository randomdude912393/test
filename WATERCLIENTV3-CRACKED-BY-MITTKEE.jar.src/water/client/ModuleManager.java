package water.client;

import com.water.module.Category;
import java.awt.Color;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2248;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_7923;
import water.client.gui.ClickGuiPanel;
import water.client.gui.ColorPicker;
import water.client.gui.ConfigShareScreen;
import water.client.gui.HudEditorRenderer;
import water.client.gui.ModuleButtonRenderer;
import water.client.gui.ModuleListRenderer;
import water.client.gui.PanelRenderer;
import water.client.gui.ScrollManager;
import water.client.gui.SearchRenderer;
import water.client.gui.SettingsPanel;
import water.client.gui.TooltipRenderer;
import water.client.module.ActivityDebug;
import water.client.module.AntiTrap;
import water.client.module.AutoCrystal;
import water.client.module.AutoLog;
import water.client.module.AutoTPA;
import water.client.module.AutoTool;
import water.client.module.AutoTotem;
import water.client.module.ChatMacro;
import water.client.module.ChunkFinder;
import water.client.module.ChunkToggle;
import water.client.module.CoordSnapper;
import water.client.module.FakeRoles;
import water.client.module.FastPlace;
import water.client.module.FreeLook;
import water.client.module.HomeSetter;
import water.client.module.NameProtect;
import water.client.module.NameTags;
import water.client.module.RadiusDebug;
import water.client.module.RegionMap;
import water.client.module.ShieldBreaker;
import water.client.module.SkinChanger;
import water.client.module.SpawnerBot;
import water.client.module.SpawnerProtect;
import water.client.module.SpearSwap;
import water.client.module.Sprint;
import water.client.module.SwingSpeed;
import water.client.module.TabDetector;
import water.client.module.Triggerbot;
import water.client.setting.BooleanSetting;
import water.client.setting.Setting;

public class ModuleManager {
  public static final ModuleManager INSTANCE = new ModuleManager();
  
  private final List<Module> a = new ArrayList<>();
  
  private boolean b = false;
  
  private boolean c = false;
  
  private static final boolean d = c();
  
  public void init() {
    if (this.b)
      return; 
    this.a.add(new ConfigSerializer());
    this.a.add(new HudRenderer());
    this.a.add(new InfoRenderer());
    this.a.add(new PlayerUtility());
    this.a.add(new InventoryManager());
    this.a.add(new RotationManager("Elytra Swap", Category.COMBAT));
    this.a.add(new WorldUtility());
    this.a.add(new ShieldBreaker());
    this.a.add(new NetworkUtility());
    this.a.add(new RotationManager("Mace Swap", Category.COMBAT));
    this.a.add(new Triggerbot());
    this.a.add(new MathUtility());
    this.a.add(new ChatUtility());
    this.a.add(new RenderUtility());
    this.a.add(new ColorUtility());
    this.a.add(new TimerUtility());
    this.a.add(new RotationUtility());
    this.a.add(new SpearSwap());
    this.a.add(new AutoCrystal());
    this.a.add(new SearchRenderer());
    this.a.add(new ScrollManager());
    this.a.add(new SettingsPanel());
    this.a.add(new ModuleListRenderer());
    this.a.add(new ClickGuiPanel());
    this.a.add(new ColorPicker());
    this.a.add(new ConfigShareScreen());
    this.a.add(new ModuleButtonRenderer());
    this.a.add(new TooltipRenderer());
    this.a.add(new ChunkToggle());
    this.a.add(new RadiusDebug());
    this.a.add(new AutoTotem());
    this.a.add(new HudEditorRenderer());
    this.a.add(new SwingSpeed());
    this.a.add(new NameTags());
    this.a.add(new AutoTool());
    this.a.add(new Sprint());
    this.a.add(new NameProtect());
    this.a.add(new FreeLook());
    this.a.add(new SkinChanger());
    this.a.add(new HomeSetter());
    this.a.add(new PanelRenderer());
    this.a.add(new CoordSnapper());
    this.a.add(new FastPlace());
    this.a.add(new TabDetector());
    this.a.add(new AutoLog());
    this.a.add(new AutoTPA());
    this.a.add(new ChatMacro());
    this.a.add(new ChunkFinder());
    this.a.add(new FakeRoles());
    this.a.add(new AntiTrap());
    this.a.add(new ActivityDebug());
    this.a.add(new SpawnerProtect());
    this.a.add(new BooleanSetting());
    this.a.add(new SpawnerBot());
    this.a.add(new RegionMap());
    this.b = true;
    loadConfig();
  }
  
  public void onSettingChanged() {
    if (!this.b || this.c)
      return; 
    saveConfig();
  }
  
  public void saveConfig() {
    if (!this.b || this.c)
      return; 
    Path path = b();
    try {
      Files.createDirectories(path.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
      BufferedWriter bufferedWriter = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
      try {
        bufferedWriter.write("XENON_CONFIG_V2");
        bufferedWriter.newLine();
        for (Module module : this.a) {
          bufferedWriter.write("MODULE");
          bufferedWriter.write(9);
          bufferedWriter.write(a(module.getName()));
          bufferedWriter.write(9);
          bufferedWriter.write(Integer.toString(module.getBind()));
          bufferedWriter.write(9);
          boolean bool = (module instanceof ModuleActivationKey) ? ((ModuleActivationKey)module).getActivationKey() : false;
          bufferedWriter.write(Integer.toString(bool));
          bufferedWriter.write(9);
          bufferedWriter.write(Boolean.toString(module.isEnabled()));
          bufferedWriter.newLine();
          Iterator<Setting<?>> iterator1 = module.getSettings().iterator();
          while (iterator1.hasNext()) {
            Setting setting1;
            Setting setting2;
            null = (setting2 = setting1 = iterator1.next()).getValue();
            null = setting2;
            StringBuilder stringBuilder = new StringBuilder();
            for (class_2248 class_2248 : null.getSelectedBlocks()) {
              class_2960 class_2960;
              if ((class_2960 = class_7923.field_41175.method_10221(class_2248)) != null) {
                if (!stringBuilder.isEmpty())
                  stringBuilder.append(','); 
                stringBuilder.append(class_2960);
              } 
            } 
            String str;
            Color color;
            if ((str = (String)((setting2 instanceof water.client.setting.BlockListSetting) ? stringBuilder.toString() : ((bool instanceof Boolean) ? Boolean.toString(((Boolean)bool).booleanValue()) : ((bool instanceof Float) ? Float.toString(((Float)bool).floatValue()) : ((bool instanceof Integer) ? Integer.toString(((Integer)bool).intValue()) : ((bool instanceof Double) ? Double.toString(((Double)bool).doubleValue()) : ((bool instanceof String) ? (String)bool : ((bool instanceof Color) ? ("" + (color = (Color)bool).getRed() + "," + (color = (Color)bool).getRed() + "," + color.getGreen() + "," + color.getBlue()) : null)))))))) != null) {
              bufferedWriter.write("SETTING");
              bufferedWriter.write(9);
              bufferedWriter.write(a(module.getName()));
              bufferedWriter.write(9);
              bufferedWriter.write(a(setting1.getName()));
              bufferedWriter.write(9);
              bufferedWriter.write(a(str));
              bufferedWriter.newLine();
            } 
          } 
        } 
        HudRenderer.a[] arrayOfA;
        int i = (arrayOfA = HudRenderer.a.values()).length;
        for (byte b = 0; b < i; b++) {
          HudRenderer.a a;
          int[] arrayOfInt = HudRenderer.getElementPos(a = arrayOfA[b]);
          bufferedWriter.write("HUDPOS");
          bufferedWriter.write(9);
          bufferedWriter.write(a.name());
          bufferedWriter.write(9);
          bufferedWriter.write(Integer.toString(arrayOfInt[0]));
          bufferedWriter.write(9);
          bufferedWriter.write(Integer.toString(arrayOfInt[1]));
          bufferedWriter.newLine();
        } 
        Iterator<Module> iterator = this.a.iterator();
        while (iterator.hasNext()) {
          Module module;
          if (module = iterator.next() instanceof ScrollManager)
            for (Map.Entry entry : ((ScrollManager)module).getBlockColors().entrySet()) {
              class_2960 class_2960;
              if ((class_2960 = class_7923.field_41175.method_10221(entry.getKey())) != null) {
                Color color = (Color)entry.getValue();
                bufferedWriter.write("BLOCKCOLOR");
                bufferedWriter.write(9);
                bufferedWriter.write(a(class_2960.toString()));
                bufferedWriter.write(9);
                bufferedWriter.write("" + color.getRed() + "," + color.getRed() + "," + color.getGreen() + "," + color.getBlue());
                bufferedWriter.newLine();
              } 
            }  
        } 
        if (bufferedWriter != null) {
          bufferedWriter.close();
          return;
        } 
      } catch (Throwable throwable) {
        if (bufferedWriter != null)
          try {
            bufferedWriter.close();
          } catch (Throwable throwable1) {
            throwable.addSuppressed(throwable1);
          }  
        throw throwable;
      } 
      return;
    } catch (IOException iOException) {
      return;
    } 
  }
  
  public void loadConfig() {
    // Byte code:
    //   0: invokestatic b : ()Ljava/nio/file/Path;
    //   3: dup
    //   4: astore_1
    //   5: iconst_0
    //   6: anewarray java/nio/file/LinkOption
    //   9: invokestatic exists : (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
    //   12: ifne -> 16
    //   15: return
    //   16: aload_0
    //   17: iconst_1
    //   18: putfield c : Z
    //   21: aload_1
    //   22: getstatic java/nio/charset/StandardCharsets.UTF_8 : Ljava/nio/charset/Charset;
    //   25: invokestatic readAllLines : (Ljava/nio/file/Path;Ljava/nio/charset/Charset;)Ljava/util/List;
    //   28: invokeinterface iterator : ()Ljava/util/Iterator;
    //   33: astore_1
    //   34: aload_1
    //   35: invokeinterface hasNext : ()Z
    //   40: ifeq -> 1006
    //   43: aload_1
    //   44: invokeinterface next : ()Ljava/lang/Object;
    //   49: checkcast java/lang/String
    //   52: dup
    //   53: astore_2
    //   54: ifnull -> 34
    //   57: aload_2
    //   58: invokevirtual isBlank : ()Z
    //   61: ifne -> 34
    //   64: ldc_w 'XENON_CONFIG_V2'
    //   67: aload_2
    //   68: invokevirtual equals : (Ljava/lang/Object;)Z
    //   71: ifne -> 34
    //   74: aload_2
    //   75: ldc_w 'MODULE\\t'
    //   78: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   81: ifeq -> 170
    //   84: aload_0
    //   85: aload_2
    //   86: astore_3
    //   87: astore_2
    //   88: aload_3
    //   89: ldc_w '\\t'
    //   92: iconst_5
    //   93: invokevirtual split : (Ljava/lang/String;I)[Ljava/lang/String;
    //   96: dup
    //   97: astore_3
    //   98: arraylength
    //   99: iconst_5
    //   100: if_icmplt -> 167
    //   103: aload_2
    //   104: aload_3
    //   105: iconst_1
    //   106: aaload
    //   107: invokestatic b : (Ljava/lang/String;)Ljava/lang/String;
    //   110: invokevirtual getModuleByName : (Ljava/lang/String;)Lwater/client/Module;
    //   113: dup
    //   114: astore #4
    //   116: ifnull -> 167
    //   119: aload #4
    //   121: aload_3
    //   122: iconst_2
    //   123: aaload
    //   124: invokestatic parseInt : (Ljava/lang/String;)I
    //   127: putfield c : I
    //   130: aload #4
    //   132: instanceof water/client/ModuleActivationKey
    //   135: ifeq -> 152
    //   138: aload #4
    //   140: checkcast water/client/ModuleActivationKey
    //   143: aload_3
    //   144: iconst_3
    //   145: aaload
    //   146: invokestatic parseInt : (Ljava/lang/String;)I
    //   149: putfield a : I
    //   152: aload #4
    //   154: aload_3
    //   155: iconst_4
    //   156: aaload
    //   157: invokestatic parseBoolean : (Ljava/lang/String;)Z
    //   160: putfield b : Z
    //   163: goto -> 34
    //   166: pop
    //   167: goto -> 34
    //   170: aload_2
    //   171: ldc_w 'SETTING\\t'
    //   174: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   177: ifeq -> 598
    //   180: aload_0
    //   181: aload_2
    //   182: astore_3
    //   183: astore_2
    //   184: aload_3
    //   185: ldc_w '\\t'
    //   188: iconst_4
    //   189: invokevirtual split : (Ljava/lang/String;I)[Ljava/lang/String;
    //   192: dup
    //   193: astore_3
    //   194: arraylength
    //   195: iconst_4
    //   196: if_icmplt -> 595
    //   199: aload_2
    //   200: aload_3
    //   201: iconst_1
    //   202: aaload
    //   203: invokestatic b : (Ljava/lang/String;)Ljava/lang/String;
    //   206: invokevirtual getModuleByName : (Ljava/lang/String;)Lwater/client/Module;
    //   209: dup
    //   210: astore #4
    //   212: ifnull -> 595
    //   215: aload #4
    //   217: aload_3
    //   218: iconst_2
    //   219: aaload
    //   220: invokestatic b : (Ljava/lang/String;)Ljava/lang/String;
    //   223: astore #7
    //   225: invokevirtual getSettings : ()Ljava/util/List;
    //   228: invokeinterface iterator : ()Ljava/util/Iterator;
    //   233: astore #5
    //   235: aload #5
    //   237: invokeinterface hasNext : ()Z
    //   242: ifeq -> 274
    //   245: aload #5
    //   247: invokeinterface next : ()Ljava/lang/Object;
    //   252: checkcast water/client/setting/Setting
    //   255: dup
    //   256: astore #4
    //   258: aload #7
    //   260: invokevirtual matchesName : (Ljava/lang/String;)Z
    //   263: ifeq -> 271
    //   266: aload #4
    //   268: goto -> 275
    //   271: goto -> 235
    //   274: aconst_null
    //   275: dup
    //   276: astore #5
    //   278: ifnull -> 595
    //   281: aload #5
    //   283: aload_3
    //   284: iconst_3
    //   285: aaload
    //   286: invokestatic b : (Ljava/lang/String;)Ljava/lang/String;
    //   289: astore_3
    //   290: dup
    //   291: astore_2
    //   292: invokevirtual getValue : ()Ljava/lang/Object;
    //   295: astore #4
    //   297: aload_2
    //   298: instanceof water/client/setting/BlockListSetting
    //   301: ifeq -> 421
    //   304: aload_2
    //   305: checkcast water/client/setting/BlockListSetting
    //   308: aload_3
    //   309: astore_2
    //   310: new java/util/LinkedHashSet
    //   313: dup
    //   314: invokespecial <init> : ()V
    //   317: astore_3
    //   318: aload_2
    //   319: ifnull -> 329
    //   322: aload_2
    //   323: invokevirtual isBlank : ()Z
    //   326: ifeq -> 333
    //   329: aload_3
    //   330: goto -> 415
    //   333: aload_2
    //   334: ldc_w ','
    //   337: invokevirtual split : (Ljava/lang/String;)[Ljava/lang/String;
    //   340: dup
    //   341: astore_2
    //   342: arraylength
    //   343: istore #4
    //   345: iconst_0
    //   346: istore #5
    //   348: iload #5
    //   350: iload #4
    //   352: if_icmpge -> 414
    //   355: aload_2
    //   356: iload #5
    //   358: aaload
    //   359: invokevirtual trim : ()Ljava/lang/String;
    //   362: dup
    //   363: astore #6
    //   365: invokevirtual isEmpty : ()Z
    //   368: ifne -> 408
    //   371: aload #6
    //   373: invokestatic method_12829 : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   376: dup
    //   377: astore #6
    //   379: ifnull -> 408
    //   382: getstatic net/minecraft/class_7923.field_41175 : Lnet/minecraft/class_7922;
    //   385: aload #6
    //   387: invokeinterface method_63535 : (Lnet/minecraft/class_2960;)Ljava/lang/Object;
    //   392: checkcast net/minecraft/class_2248
    //   395: dup
    //   396: astore #6
    //   398: ifnull -> 408
    //   401: aload_3
    //   402: aload #6
    //   404: invokevirtual add : (Ljava/lang/Object;)Z
    //   407: pop
    //   408: iinc #5, 1
    //   411: goto -> 348
    //   414: aload_3
    //   415: invokevirtual setValue : (Ljava/util/Set;)V
    //   418: goto -> 34
    //   421: aload #4
    //   423: instanceof java/lang/Boolean
    //   426: ifeq -> 443
    //   429: aload_2
    //   430: aload_3
    //   431: invokestatic parseBoolean : (Ljava/lang/String;)Z
    //   434: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   437: invokevirtual setValue : (Ljava/lang/Object;)V
    //   440: goto -> 34
    //   443: aload #4
    //   445: instanceof java/lang/Float
    //   448: ifeq -> 465
    //   451: aload_2
    //   452: aload_3
    //   453: invokestatic parseFloat : (Ljava/lang/String;)F
    //   456: invokestatic valueOf : (F)Ljava/lang/Float;
    //   459: invokevirtual setValue : (Ljava/lang/Object;)V
    //   462: goto -> 34
    //   465: aload #4
    //   467: instanceof java/lang/Integer
    //   470: ifeq -> 490
    //   473: aload_2
    //   474: aload_3
    //   475: invokestatic parseFloat : (Ljava/lang/String;)F
    //   478: invokestatic round : (F)I
    //   481: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   484: invokevirtual setValue : (Ljava/lang/Object;)V
    //   487: goto -> 34
    //   490: aload #4
    //   492: instanceof java/lang/Double
    //   495: ifeq -> 512
    //   498: aload_2
    //   499: aload_3
    //   500: invokestatic parseDouble : (Ljava/lang/String;)D
    //   503: invokestatic valueOf : (D)Ljava/lang/Double;
    //   506: invokevirtual setValue : (Ljava/lang/Object;)V
    //   509: goto -> 34
    //   512: aload #4
    //   514: instanceof java/lang/String
    //   517: ifeq -> 528
    //   520: aload_2
    //   521: aload_3
    //   522: invokevirtual setValue : (Ljava/lang/Object;)V
    //   525: goto -> 34
    //   528: aload #4
    //   530: instanceof java/awt/Color
    //   533: ifeq -> 591
    //   536: aload_3
    //   537: ldc_w ','
    //   540: iconst_4
    //   541: invokevirtual split : (Ljava/lang/String;I)[Ljava/lang/String;
    //   544: dup
    //   545: astore #4
    //   547: arraylength
    //   548: iconst_4
    //   549: if_icmpne -> 591
    //   552: aload_2
    //   553: new java/awt/Color
    //   556: dup
    //   557: aload #4
    //   559: iconst_0
    //   560: aaload
    //   561: invokestatic parseInt : (Ljava/lang/String;)I
    //   564: aload #4
    //   566: iconst_1
    //   567: aaload
    //   568: invokestatic parseInt : (Ljava/lang/String;)I
    //   571: aload #4
    //   573: iconst_2
    //   574: aaload
    //   575: invokestatic parseInt : (Ljava/lang/String;)I
    //   578: aload #4
    //   580: iconst_3
    //   581: aaload
    //   582: invokestatic parseInt : (Ljava/lang/String;)I
    //   585: invokespecial <init> : (IIII)V
    //   588: invokevirtual setValue : (Ljava/lang/Object;)V
    //   591: goto -> 34
    //   594: pop
    //   595: goto -> 34
    //   598: aload_2
    //   599: ldc_w 'HUDPOS\\t'
    //   602: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   605: ifeq -> 665
    //   608: aload_2
    //   609: ldc_w '\\t'
    //   612: invokevirtual split : (Ljava/lang/String;)[Ljava/lang/String;
    //   615: dup
    //   616: astore_3
    //   617: arraylength
    //   618: iconst_4
    //   619: if_icmpge -> 625
    //   622: goto -> 34
    //   625: aload_3
    //   626: iconst_1
    //   627: aaload
    //   628: invokestatic valueOf : (Ljava/lang/String;)Lwater/client/HudRenderer$a;
    //   631: astore #4
    //   633: aload_3
    //   634: iconst_2
    //   635: aaload
    //   636: invokestatic parseInt : (Ljava/lang/String;)I
    //   639: istore #5
    //   641: aload_3
    //   642: iconst_3
    //   643: aaload
    //   644: invokestatic parseInt : (Ljava/lang/String;)I
    //   647: istore #6
    //   649: aload #4
    //   651: iload #5
    //   653: iload #6
    //   655: invokestatic setElementPos : (Lwater/client/HudRenderer$a;II)V
    //   658: goto -> 34
    //   661: pop
    //   662: goto -> 34
    //   665: aload_2
    //   666: ldc_w 'BLOCKCOLOR\\t'
    //   669: invokevirtual startsWith : (Ljava/lang/String;)Z
    //   672: ifeq -> 905
    //   675: aload_0
    //   676: aload_2
    //   677: astore_3
    //   678: astore_2
    //   679: aload_3
    //   680: ldc_w '\\t'
    //   683: invokevirtual split : (Ljava/lang/String;)[Ljava/lang/String;
    //   686: dup
    //   687: astore_3
    //   688: arraylength
    //   689: iconst_3
    //   690: if_icmpge -> 696
    //   693: goto -> 34
    //   696: aload_3
    //   697: iconst_1
    //   698: aaload
    //   699: invokestatic b : (Ljava/lang/String;)Ljava/lang/String;
    //   702: astore #4
    //   704: aload_3
    //   705: iconst_2
    //   706: aaload
    //   707: ldc_w ','
    //   710: invokevirtual split : (Ljava/lang/String;)[Ljava/lang/String;
    //   713: dup
    //   714: astore #5
    //   716: arraylength
    //   717: iconst_4
    //   718: if_icmpge -> 724
    //   721: goto -> 34
    //   724: aload #5
    //   726: iconst_0
    //   727: aaload
    //   728: invokevirtual trim : ()Ljava/lang/String;
    //   731: invokestatic parseInt : (Ljava/lang/String;)I
    //   734: istore #6
    //   736: aload #5
    //   738: iconst_1
    //   739: aaload
    //   740: invokevirtual trim : ()Ljava/lang/String;
    //   743: invokestatic parseInt : (Ljava/lang/String;)I
    //   746: istore #7
    //   748: aload #5
    //   750: iconst_2
    //   751: aaload
    //   752: invokevirtual trim : ()Ljava/lang/String;
    //   755: invokestatic parseInt : (Ljava/lang/String;)I
    //   758: istore_3
    //   759: aload #5
    //   761: iconst_3
    //   762: aaload
    //   763: invokevirtual trim : ()Ljava/lang/String;
    //   766: invokestatic parseInt : (Ljava/lang/String;)I
    //   769: istore #5
    //   771: aload #4
    //   773: invokestatic method_12829 : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   776: dup
    //   777: astore #4
    //   779: ifnonnull -> 785
    //   782: goto -> 34
    //   785: getstatic net/minecraft/class_7923.field_41175 : Lnet/minecraft/class_7922;
    //   788: aload #4
    //   790: invokeinterface method_63535 : (Lnet/minecraft/class_2960;)Ljava/lang/Object;
    //   795: checkcast net/minecraft/class_2248
    //   798: dup
    //   799: astore #4
    //   801: ifnull -> 812
    //   804: aload #4
    //   806: getstatic net/minecraft/class_2246.field_10124 : Lnet/minecraft/class_2248;
    //   809: if_acmpne -> 815
    //   812: goto -> 34
    //   815: aload_2
    //   816: getfield a : Ljava/util/List;
    //   819: invokeinterface iterator : ()Ljava/util/Iterator;
    //   824: astore_2
    //   825: aload_2
    //   826: invokeinterface hasNext : ()Z
    //   831: ifeq -> 898
    //   834: aload_2
    //   835: invokeinterface next : ()Ljava/lang/Object;
    //   840: checkcast water/client/Module
    //   843: dup
    //   844: astore #8
    //   846: instanceof water/client/gui/ScrollManager
    //   849: ifeq -> 895
    //   852: aload #8
    //   854: checkcast water/client/gui/ScrollManager
    //   857: dup
    //   858: astore #8
    //   860: invokevirtual getBlockColors : ()Ljava/util/Map;
    //   863: dup
    //   864: astore #9
    //   866: aload #4
    //   868: new java/awt/Color
    //   871: dup
    //   872: iload #6
    //   874: iload #7
    //   876: iload_3
    //   877: iload #5
    //   879: invokespecial <init> : (IIII)V
    //   882: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   887: pop
    //   888: aload #8
    //   890: aload #9
    //   892: invokevirtual setBlockColors : (Ljava/util/Map;)V
    //   895: goto -> 825
    //   898: goto -> 34
    //   901: pop
    //   902: goto -> 34
    //   905: aload_0
    //   906: aload_2
    //   907: astore_3
    //   908: astore_2
    //   909: aload_3
    //   910: ldc_w ':'
    //   913: iconst_4
    //   914: invokevirtual split : (Ljava/lang/String;I)[Ljava/lang/String;
    //   917: dup
    //   918: astore_3
    //   919: arraylength
    //   920: iconst_2
    //   921: if_icmplt -> 1003
    //   924: aload_2
    //   925: aload_3
    //   926: iconst_0
    //   927: aaload
    //   928: invokevirtual getModuleByName : (Ljava/lang/String;)Lwater/client/Module;
    //   931: dup
    //   932: astore #4
    //   934: ifnull -> 1003
    //   937: aload_3
    //   938: arraylength
    //   939: iconst_2
    //   940: if_icmplt -> 954
    //   943: aload #4
    //   945: aload_3
    //   946: iconst_1
    //   947: aaload
    //   948: invokestatic parseInt : (Ljava/lang/String;)I
    //   951: putfield c : I
    //   954: aload_3
    //   955: arraylength
    //   956: iconst_3
    //   957: if_icmplt -> 982
    //   960: aload #4
    //   962: instanceof water/client/ModuleActivationKey
    //   965: ifeq -> 982
    //   968: aload #4
    //   970: checkcast water/client/ModuleActivationKey
    //   973: aload_3
    //   974: iconst_2
    //   975: aaload
    //   976: invokestatic parseInt : (Ljava/lang/String;)I
    //   979: putfield a : I
    //   982: aload_3
    //   983: arraylength
    //   984: iconst_4
    //   985: if_icmplt -> 999
    //   988: aload #4
    //   990: aload_3
    //   991: iconst_3
    //   992: aaload
    //   993: invokestatic parseBoolean : (Ljava/lang/String;)Z
    //   996: putfield b : Z
    //   999: goto -> 34
    //   1002: pop
    //   1003: goto -> 34
    //   1006: aload_0
    //   1007: iconst_0
    //   1008: putfield c : Z
    //   1011: return
    //   1012: pop
    //   1013: aload_0
    //   1014: iconst_0
    //   1015: putfield c : Z
    //   1018: return
    //   1019: astore_1
    //   1020: aload_0
    //   1021: iconst_0
    //   1022: putfield c : Z
    //   1025: aload_1
    //   1026: athrow
    // Exception table:
    //   from	to	target	type
    //   21	1006	1012	java/io/IOException
    //   21	1006	1019	finally
    //   119	163	166	java/lang/Exception
    //   297	418	594	java/lang/Exception
    //   421	440	594	java/lang/Exception
    //   443	462	594	java/lang/Exception
    //   465	487	594	java/lang/Exception
    //   490	509	594	java/lang/Exception
    //   512	525	594	java/lang/Exception
    //   528	591	594	java/lang/Exception
    //   608	622	661	java/lang/Exception
    //   625	658	661	java/lang/Exception
    //   679	693	901	java/lang/Exception
    //   696	721	901	java/lang/Exception
    //   724	782	901	java/lang/Exception
    //   785	812	901	java/lang/Exception
    //   815	898	901	java/lang/Exception
    //   937	999	1002	java/lang/Exception
  }
  
  public boolean isLoadingConfig() {
    return this.c;
  }
  
  public List<Module> getModules() {
    return this.a;
  }
  
  public List<Module> getModulesInCategory(Category paramCategory) {
    ArrayList<Module> arrayList = new ArrayList();
    Iterator<Module> iterator = this.a.iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).getCategory() == paramCategory)
        arrayList.add(module); 
    } 
    return arrayList;
  }
  
  public Module getModuleByName(String paramString) {
    Iterator<Module> iterator = this.a.iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).getName().equalsIgnoreCase(paramString))
        return module; 
    } 
    return null;
  }
  
  public void onTick() {
    Iterator<Module> iterator = this.a.iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).isEnabled())
        module.onTick(); 
    } 
  }
  
  public void onRender(class_4587 paramclass_4587, float paramFloat) {
    Iterator<Module> iterator = this.a.iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).isEnabled())
        module.onRender(paramclass_4587, paramFloat); 
    } 
  }
  
  public void onPacketReceive(class_2596<?> paramclass_2596) {
    Iterator<Module> iterator = this.a.iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).isEnabled())
        module.onPacketReceive(paramclass_2596); 
    } 
  }
  
  public boolean onPacketSend(class_2596<?> paramclass_2596) {
    boolean bool = false;
    Iterator<Module> iterator = this.a.iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).isEnabled())
        try {
          bool |= module.onPacketSend(paramclass_2596);
        } catch (Exception exception) {} 
    } 
    return bool;
  }
  
  private static Path b() {
    return (class_310.method_1551()).field_1697.toPath().resolve("water_config.txt");
  }
  
  private static String a(String paramString) {
    return Base64.getEncoder().encodeToString(paramString.getBytes(StandardCharsets.UTF_8));
  }
  
  private static String b(String paramString) {
    if (paramString == null || paramString.isEmpty())
      return ""; 
    try {
      return new String(Base64.getDecoder().decode(paramString), StandardCharsets.UTF_8);
    } catch (IllegalArgumentException illegalArgumentException) {
      return paramString;
    } 
  }
  
  public static String a() {
    return "L";
  }
  
  private static boolean c() {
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\ModuleManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */