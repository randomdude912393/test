package water.client;

import com.water.gui.ClickGUI;
import com.water.module.Category;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_640;
import net.minecraft.class_7923;
import water.client.setting.Setting;
import water.client.util.TimeUtil;

public final class HudRenderer extends Module {
  private static HudRenderer a;
  
  private final Setting<Boolean> d = new Setting("Watermark", Boolean.TRUE);
  
  private final Setting<Boolean> e = new Setting("Coordinates", Boolean.TRUE);
  
  private final Setting<Boolean> f = new Setting("Info", Boolean.TRUE);
  
  private final Setting<Boolean> g = new Setting("Module List", Boolean.TRUE);
  
  private final Setting<Boolean> h = new Setting("Potion Effects", Boolean.TRUE);
  
  private final Setting<Boolean> i = new Setting("Armor", Boolean.TRUE);
  
  private final Setting<Boolean> j = new Setting("Keybinds", Boolean.TRUE);
  
  private final Setting<Boolean> k = new Setting("Notifications", Boolean.TRUE);
  
  private final Setting<Float> l = new Setting("HUD Scale", Float.valueOf(1.0F), Float.valueOf(0.5F), Float.valueOf(3.0F));
  
  private static final EnumMap<a, int[]> m = (EnumMap)new EnumMap<>(a.class);
  
  public static int[] getElementPos(a parama) {
    return m.computeIfAbsent(parama, parama -> {
          class_310 class_310;
          byte b = ((class_310 = class_310.method_1551()) != null) ? class_310.method_22683().method_4486() : 800;
          switch (parama.ordinal()) {
            default:
              throw new MatchException(null, null);
            case 0:
              return new int[] { 8, 8 };
            case 1:
              return new int[] { 8, 28 };
            case 2:
              return new int[] { 8, 44 };
            case 3:
              return new int[] { b - 8, 8 };
            case 4:
              return new int[] { 8, 66 };
            case 5:
              return new int[] { b - 60, 200 };
            case 6:
              return new int[] { 8, 120 };
            case 7:
              break;
          } 
          return new int[] { 8, 50 };
        });
  }
  
  public static void setElementPos(a parama, int paramInt1, int paramInt2) {
    m.put(parama, new int[] { paramInt1, paramInt2 });
    ModuleManager.INSTANCE.onSettingChanged();
  }
  
  public static int getElementW(a parama) {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null)
      return 100; 
    switch (parama.ordinal()) {
      default:
        throw new MatchException(null, null);
      case 0:
        return class_310.field_1772.method_1727("Water +") + 20;
      case 1:
        return class_310.field_1772.method_1727("XYZ: -00000.0 / -256.0 / -00000.0") + 14;
      case 2:
        return class_310.field_1772.method_1727("999 FPS | 999ms | 23:59:59") + 14;
      case 3:
        return 120;
      case 4:
        return 110;
      case 5:
        return class_310.field_1772.method_1727(" 100%") + 22;
      case 6:
        return 120;
      case 7:
        break;
    } 
    return InfoRenderer.getCardW();
  }
  
  public static int[] getElementBounds(a parama) {
    int i;
    String str1;
    int j;
    int m;
    String str2;
    int k;
    ArrayList<?> arrayList;
    List<Module> list;
    String str3;
    int n;
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.field_1724 == null) {
      int[] arrayOfInt1 = getElementPos(parama);
      return new int[] { arrayOfInt1[0], arrayOfInt1[1], getElementW(parama), 14 };
    } 
    class_327 class_327 = class_310.field_1772;
    int[] arrayOfInt = getElementPos(parama);
    switch (parama.ordinal()) {
      default:
        throw new MatchException(null, null);
      case 0:
        m = class_327.method_1727("WATER+") + 20;
        return new int[] { arrayOfInt[0], arrayOfInt[1], m, 14 };
      case 1:
        str2 = String.format("%.0f  %s  %.0f  %s  %.0f", new Object[] { Double.valueOf(class_310.field_1724.method_23317()), "X", Double.valueOf(class_310.field_1724.method_23318()), "Y", Double.valueOf(class_310.field_1724.method_23321()) });
        i = class_327.method_1727(str2) + 14;
        return new int[] { arrayOfInt[0], arrayOfInt[1], i, 14 };
      case 2:
        k = class_310.method_47599();
        i = 0;
        try {
          class_640 class_640;
          if (class_310.method_1562() != null && (class_640 = class_310.method_1562().method_2871(class_310.field_1724.method_5667())) != null)
            i = class_640.method_2959(); 
        } catch (Exception exception) {}
        str1 = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        str3 = "" + k + " FPS  " + k + " PING  " + i;
        n = class_327.method_1727(str3) + 14;
        return new int[] { arrayOfInt[0], arrayOfInt[1], n, 14 };
      case 3:
        return getModuleListBounds();
      case 4:
        if ((arrayList = new ArrayList(((class_310)str1).field_1724.method_6026())).isEmpty())
          return new int[] { arrayOfInt[0], arrayOfInt[1], getElementW(i), 14 }; 
        i = 0;
        for (class_1293 class_1293 : arrayList) {
          int i1;
          if ((i1 = class_327.method_1727(getEffectName(class_1293)) + 14) > i)
            i = i1; 
        } 
        j = arrayList.size() * 12 + (arrayList.size() - 1) * 2;
        return new int[] { arrayOfInt[0], arrayOfInt[1], Math.max(1, i), Math.max(1, j) };
      case 5:
        return new int[] { arrayOfInt[0], arrayOfInt[1], 60, 80 };
      case 6:
        if ((list = c()).isEmpty())
          return new int[] { arrayOfInt[0], arrayOfInt[1], getElementW(i), 14 }; 
        i = 0;
        for (Module module : list) {
          int i1;
          if ((i1 = class_327.method_1727(module.getName() + "  " + module.getName()) + 14) > i)
            i = i1; 
        } 
        j = list.size() * 12 + (list.size() - 1) * 2 + 16;
        return new int[] { arrayOfInt[0], arrayOfInt[1], Math.max(1, i), Math.max(1, j) };
      case 7:
        break;
    } 
    return new int[] { arrayOfInt[0], arrayOfInt[1], InfoRenderer.getCardW(), InfoRenderer.getCardH() };
  }
  
  private static List<Module> c() {
    ArrayList<Module> arrayList = new ArrayList();
    Iterator<Module> iterator = ModuleManager.INSTANCE.getModules().iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).getBind() != 0)
        arrayList.add(module); 
    } 
    arrayList.sort(Comparator.comparing(Module::getName));
    return arrayList;
  }
  
  public static boolean isElementVisible(a parama) {
    if (a == null || !a.isEnabled())
      return false; 
    switch (parama.ordinal()) {
      default:
        throw new MatchException(null, null);
      case 0:
        return ((Boolean)a.d.getValue()).booleanValue();
      case 1:
        return ((Boolean)a.e.getValue()).booleanValue();
      case 2:
        return ((Boolean)a.f.getValue()).booleanValue();
      case 3:
        return ((Boolean)a.g.getValue()).booleanValue();
      case 4:
        return ((Boolean)a.h.getValue()).booleanValue();
      case 5:
        return ((Boolean)a.i.getValue()).booleanValue();
      case 6:
        return ((Boolean)a.j.getValue()).booleanValue();
      case 7:
        break;
    } 
    return InfoRenderer.isActive();
  }
  
  public HudRenderer() {
    super("Hud", Category.CLIENT);
    addSetting(this.d);
    addSetting(this.e);
    addSetting(this.f);
    addSetting(this.g);
    addSetting(this.h);
    addSetting(this.i);
    addSetting(this.j);
    addSetting(this.k);
    addSetting(this.l);
    a = this;
  }
  
  public static float getHudScale() {
    return (a == null) ? 1.0F : ((Float)a.l.getValue()).floatValue();
  }
  
  public static boolean showModuleList() {
    return (a != null && a.isEnabled() && ((Boolean)a.g.getValue()).booleanValue());
  }
  
  public static boolean showNotifications() {
    return (a != null && a.isEnabled() && ((Boolean)a.k.getValue()).booleanValue());
  }
  
  public static int[] getModuleListBounds() {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null)
      return new int[] { 0, 0, 120, 14 }; 
    class_327 class_327 = class_310.field_1772;
    int[] arrayOfInt = getElementPos(a.MODULE_LIST);
    ArrayList<Module> arrayList = new ArrayList();
    Iterator<Module> iterator = ModuleManager.INSTANCE.getModules().iterator();
    while (iterator.hasNext()) {
      Module module;
      if ((module = iterator.next()).isEnabled() && module.getCategory() != Category.CLIENT)
        arrayList.add(module); 
    } 
    if (arrayList.isEmpty())
      return new int[] { arrayOfInt[0], arrayOfInt[1], 80, 12 }; 
    arrayList.sort(Comparator.<Module>comparingInt(paramModule -> paramclass_327.method_1727(paramModule.getName())).reversed());
    int i = class_327.method_1727(((Module)arrayList.get(0)).getName()) + 14;
    int j = arrayList.size() * 12 + (arrayList.size() - 1) * 2;
    return new int[] { arrayOfInt[0] - i, arrayOfInt[1], i, j };
  }
  
  public static void renderHud(class_332 paramclass_332) {
    if (a == null || !a.isEnabled())
      return; 
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.field_1724 == null || class_310.field_1690 == null)
      return; 
    if (class_310.field_1755 instanceof ClickGUI)
      return; 
    if (class_310.method_53526().method_53536())
      return; 
    class_327 class_327 = class_310.field_1772;
    int i = ConfigSerializer.getAccentARGB();
    Math.max(0, (i >> 16 & 0xFF) - 40);
    Math.max(0, (i >> 8 & 0xFF) - 40);
    Math.max(0, (i & 0xFF) - 40);
    class_310.method_22683().method_4486();
    float f = getHudScale();
    paramclass_332.method_51448().pushMatrix();
    paramclass_332.method_51448().scale(f, f);
    if (((Boolean)a.d.getValue()).booleanValue()) {
      int[] arrayOfInt = getElementPos(a.WATERMARK);
      String str1 = "WATER";
      String str2 = "+";
      int j = class_327.method_1727(str1);
      int k = class_327.method_1727(str2);
      int m = j + k + 16;
      TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], arrayOfInt[1], m, 14.0F, 3.0F, -535817192, false);
      paramclass_332.method_51433(class_327, str1, arrayOfInt[0] + 7, arrayOfInt[1] + 3, -1117449, false);
      paramclass_332.method_51433(class_327, str2, arrayOfInt[0] + 7 + j, arrayOfInt[1] + 3, i, false);
    } 
    if (((Boolean)a.e.getValue()).booleanValue()) {
      int[] arrayOfInt = getElementPos(a.COORDINATES);
      double d1 = class_310.field_1724.method_23317();
      double d2 = class_310.field_1724.method_23318();
      double d3 = class_310.field_1724.method_23321();
      String str1 = String.format("%.0f", new Object[] { Double.valueOf(d1) });
      String str2 = String.format("%.0f", new Object[] { Double.valueOf(d2) });
      String str3 = String.format("%.0f", new Object[] { Double.valueOf(d3) });
      int k = class_327.method_1727(str1) + class_327.method_1727("  X  ") + class_327.method_1727(str2) + class_327.method_1727("  Y  ") + class_327.method_1727(str3) + class_327.method_1727("  Z") + 16;
      TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], arrayOfInt[1], k, 14.0F, 3.0F, -535817192, false);
      int j = arrayOfInt[0] + 7;
      paramclass_332.method_51433(class_327, str1, j, arrayOfInt[1] + 3, -1117449, false);
      j += class_327.method_1727(str1);
      paramclass_332.method_51433(class_327, "  X", j, arrayOfInt[1] + 3, i, false);
      j += class_327.method_1727("  X");
      paramclass_332.method_51433(class_327, "  " + str2, j, arrayOfInt[1] + 3, -1117449, false);
      j += class_327.method_1727("  " + str2);
      paramclass_332.method_51433(class_327, "  Y", j, arrayOfInt[1] + 3, i, false);
      j += class_327.method_1727("  Y");
      paramclass_332.method_51433(class_327, "  " + str3, j, arrayOfInt[1] + 3, -1117449, false);
      j += class_327.method_1727("  " + str3);
      paramclass_332.method_51433(class_327, "  Z", j, arrayOfInt[1] + 3, i, false);
    } 
    if (((Boolean)a.f.getValue()).booleanValue()) {
      int[] arrayOfInt = getElementPos(a.INFO);
      int k = class_310.method_47599();
      int m = 0;
      try {
        class_640 class_640;
        if (class_310.method_1562() != null && (class_640 = class_310.method_1562().method_2871(class_310.field_1724.method_5667())) != null)
          m = class_640.method_2959(); 
      } catch (Exception exception) {}
      String str1 = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
      String str2 = "" + k + " FPS";
      String str3 = "" + m + " PING";
      String str4 = "  •  ";
      int j = class_327.method_1727(str2) + class_327.method_1727(str4) + class_327.method_1727(str3) + class_327.method_1727(str4) + class_327.method_1727(str1) + 16;
      TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], arrayOfInt[1], j, 14.0F, 3.0F, -535817192, false);
      int n = arrayOfInt[0] + 7;
      paramclass_332.method_51433(class_327, str2, n, arrayOfInt[1] + 3, -1117449, false);
      n += class_327.method_1727(str2);
      paramclass_332.method_51433(class_327, str4, n, arrayOfInt[1] + 3, i, false);
      n += class_327.method_1727(str4);
      paramclass_332.method_51433(class_327, str3, n, arrayOfInt[1] + 3, -1117449, false);
      n += class_327.method_1727(str3);
      paramclass_332.method_51433(class_327, str4, n, arrayOfInt[1] + 3, i, false);
      n += class_327.method_1727(str4);
      paramclass_332.method_51433(class_327, str1, n, arrayOfInt[1] + 3, -1117449, false);
    } 
    ArrayList<?> arrayList;
    if (((Boolean)a.h.getValue()).booleanValue() && !(arrayList = new ArrayList(class_310.field_1724.method_6026())).isEmpty()) {
      arrayList.sort(Comparator.comparingInt(paramclass_1293 -> paramclass_327.method_1727(getEffectName(paramclass_1293))));
      int[] arrayOfInt;
      int j = (arrayOfInt = getElementPos(a.POTION_EFFECTS))[1];
      Iterator<?> iterator = arrayList.iterator();
      while (iterator.hasNext()) {
        class_1293 class_1293;
        String str = getEffectName(class_1293 = (class_1293)iterator.next());
        int m = class_327.method_1727(str) + 16;
        int k = ((class_1291)class_1293.method_5579().comp_349()).method_5556();
        int n = 0xFF000000 | k & 0xFFFFFF;
        TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], j, m, 12.0F, 3.0F, -535817192, false);
        TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], j, 2.0F, 12.0F, 2.0F, n, false);
        paramclass_332.method_51433(class_327, str, arrayOfInt[0] + 8, j + 2, -3353376, false);
        j += 14;
      } 
    } 
    if (((Boolean)a.i.getValue()).booleanValue()) {
      int[] arrayOfInt = getElementPos(a.ARMOR);
      class_1304[] arrayOfClass_13041 = { class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166 };
      int j = arrayOfInt[1];
      class_1304[] arrayOfClass_13042;
      (arrayOfClass_13042 = arrayOfClass_13041).length;
      for (byte b = 0; b < 4; b++) {
        class_1304 class_1304 = arrayOfClass_13042[b];
        class_1799 class_1799;
        if ((class_1799 = class_310.field_1724.method_6118(class_1304)) != null && !class_1799.method_7960()) {
          int k;
          byte b1;
          if ((b1 = (class_1799.method_7963() && class_1799.method_7936() > 0) ? (int)Math.round((1.0D - class_1799.method_7919() / class_1799.method_7936()) * 100.0D) : 100) >= 66) {
            k = -11870592;
          } else if (b1 >= 33) {
            k = -340971;
          } else {
            k = -1096636;
          } 
          String str = "" + b1 + "%";
          int m = 16 + class_327.method_1727(str) + 8;
          TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], j, m, 16.0F, 3.0F, -535817192, false);
          paramclass_332.method_51427(class_1799, arrayOfInt[0] + 3, j);
          paramclass_332.method_51433(class_327, str, arrayOfInt[0] + 21, j + 4, k, false);
          j += 18;
        } 
      } 
    } 
    List<Module> list;
    if (((Boolean)a.j.getValue()).booleanValue() && !(list = c()).isEmpty()) {
      int[] arrayOfInt = getElementPos(a.KEYBINDS);
      String str = "HOTKEYS";
      int j = class_327.method_1727(str) + 16;
      TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], arrayOfInt[1], j, 14.0F, 3.0F, -535817192, false);
      paramclass_332.method_51433(class_327, str, arrayOfInt[0] + 7, arrayOfInt[1] + 3, i, false);
      int k = arrayOfInt[1] + 14 + 2;
      Iterator<Module> iterator = list.iterator();
      while (iterator.hasNext()) {
        Module module;
        String str1 = (module = iterator.next()).getName().toUpperCase();
        String str2 = ClickGUI.getKeyDisplayNameStatic(module.getBind()).toUpperCase();
        int n = class_327.method_1727(str1);
        int i1 = class_327.method_1727(str2);
        int m = n + i1 + 24;
        TimeUtil.drawRoundedRect(paramclass_332, arrayOfInt[0], k, m, 12.0F, 3.0F, -535817192, false);
        paramclass_332.method_51433(class_327, str1, arrayOfInt[0] + 7, k + 2, -3353376, false);
        paramclass_332.method_51433(class_327, str2, arrayOfInt[0] + 7 + n + 10, k + 2, i, false);
        k += 14;
      } 
    } 
    if (((Boolean)a.g.getValue()).booleanValue()) {
      int[] arrayOfInt = getElementPos(a.MODULE_LIST);
      ArrayList<Module> arrayList1 = new ArrayList();
      Iterator<Module> iterator1 = ModuleManager.INSTANCE.getModules().iterator();
      while (iterator1.hasNext()) {
        Module module;
        if ((module = iterator1.next()).isEnabled() && module.getCategory() != Category.CLIENT)
          arrayList1.add(module); 
      } 
      arrayList1.sort(Comparator.<Module>comparingInt(paramModule -> paramclass_327.method_1727(paramModule.getName())).reversed());
      int j = arrayOfInt[1];
      Iterator<Module> iterator2 = arrayList1.iterator();
      while (iterator2.hasNext()) {
        String str = ((Module)iterator2.next()).getName().toUpperCase();
        int m = class_327.method_1727(str) + 14;
        int k = arrayOfInt[0] - m;
        TimeUtil.drawRoundedRect(paramclass_332, k, j, m, 12.0F, 3.0F, -535817192, false);
        TimeUtil.drawRoundedRect(paramclass_332, (k + m) - 2.0F, j, 2.0F, 12.0F, 2.0F, i, false);
        paramclass_332.method_51433(class_327, str, k + 6, j + 2, -1117449, false);
        j += 14;
      } 
    } 
    paramclass_332.method_51448().popMatrix();
  }
  
  public static String getEffectName(class_1293 paramclass_1293) {
    String[] arrayOfString = class_7923.field_41174.method_10221(paramclass_1293.method_5579().comp_349()).method_12832().split("_");
    StringBuilder stringBuilder = new StringBuilder();
    int i = arrayOfString.length;
    int j;
    for (j = 0; j < i; j++) {
      String str1;
      if (!(str1 = arrayOfString[j]).isEmpty()) {
        stringBuilder.append(Character.toUpperCase(str1.charAt(0)));
        if (str1.length() > 1)
          stringBuilder.append(str1.substring(1)); 
        stringBuilder.append(' ');
      } 
    } 
    String str = stringBuilder.toString().trim();
    if ((i = paramclass_1293.method_5578()) > 0) {
      int k;
      switch (k = i + 1) {
        case 1:
        
        case 2:
        
        case 3:
        
        case 4:
        
        case 5:
        
        case 6:
        
        case 7:
        
        case 8:
        
        case 9:
        
        case 10:
        
        default:
          break;
      } 
      str = str + " " + str;
    } 
    if ((j = paramclass_1293.method_5584()) < 32767) {
      int k = j / 20;
      str = str + " " + str;
    } 
    return str;
  }
  
  public static String a() {
    return "E";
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
  
  public enum a {
    WATERMARK("Watermark"),
    COORDINATES("Coordinates"),
    INFO("Info"),
    MODULE_LIST("Module List"),
    POTION_EFFECTS("Potion Effects"),
    ARMOR("Armor"),
    KEYBINDS("Keybinds"),
    SPOTIFY_HUD("Spotify HUD");
    
    public final String label;
    
    a(String param1String1) {
      this.label = param1String1;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\HudRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */