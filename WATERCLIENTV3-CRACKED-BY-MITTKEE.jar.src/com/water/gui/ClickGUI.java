package com.water.gui;

import com.water.module.Category;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.IntFunction;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1299;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1826;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;
import water.client.ConfigSerializer;
import water.client.EventBus;
import water.client.EventType;
import water.client.Module;
import water.client.ModuleActivationKey;
import water.client.ModuleManager;
import water.client.gui.ScrollManager;
import water.client.setting.BlockListSetting;
import water.client.setting.EntityTypeSetting;
import water.client.setting.ModeSetting;
import water.client.setting.Setting;
import water.client.util.FontCache;
import water.client.util.TimeUtil;

public class ClickGUI extends class_437 {
  private static final Category[] CACHED_CATEGORIES = Category.values();
  
  private static final int SLIDER_TRACK_COLOR_ARGB = -15196373;
  
  private static final int PANEL_W = 155;
  
  private static final int PANEL_PAD = 10;
  
  private static final int PANEL_HEADER_H = 22;
  
  private static final int PANEL_GAP = 12;
  
  private static final int PANEL_HEADER_SPACING = 6;
  
  private static final int ROW_H = 17;
  
  private static final int ROW_STEP = 19;
  
  private static final int SEARCH_H = 20;
  
  private static final float PANEL_RADIUS = 8.0F;
  
  private static final float ROW_RADIUS = 5.0F;
  
  private static final int COLOR_PICKER_SV_SIZE = 80;
  
  private static final int COLOR_PICKER_HUE_W = 16;
  
  private static final int COLOR_PICKER_GAP = 6;
  
  private static final int COLOR_PICKER_PREVIEW_H = 14;
  
  private static final int COLOR_PICKER_BOTTOM_PAD = 6;
  
  private static final int COLOR_PICKER_FIELD_HEIGHT = 80;
  
  private static final int COLOR_PICKER_ALPHA_HEIGHT = 10;
  
  private static final int COLOR_PICKER_EXTRA_HEIGHT = 112;
  
  private static final int BLOCK_PICKER_SEARCH_H = 16;
  
  private static final int BLOCK_PICKER_ROW_H = 18;
  
  private static final int BLOCK_PICKER_VISIBLE_ROWS = 5;
  
  private static final int BLOCK_PICKER_GAP = 6;
  
  private static final int BLOCK_PICKER_CLEAR_W = 30;
  
  private static final int BLOCK_PICKER_BOTTOM_PAD = 6;
  
  private static final float BLOCK_PICKER_SCROLLBAR_W = 4.0F;
  
  private static final float BLOCK_PICKER_INDICATOR_SIZE = 6.0F;
  
  private static final float BLOCK_PICKER_TEXT_SCALE = 0.9F;
  
  private static final int COLOR_SCREEN_BG = -16052460;
  
  private static int COLOR_PANEL_BG = 1185831;
  
  private static final int COLOR_PANEL_OUTLINE = 0;
  
  private static final int COLOR_HEADER_BG = 0;
  
  private static final int COLOR_ROW_BG = 0;
  
  private static final int COLOR_ROW_HOVER = 872415231;
  
  private static final int COLOR_ROW_ACTIVE = 857419306;
  
  private static final int COLOR_TEXT = -1511950;
  
  private static final int COLOR_TEXT_MUTED = -6642510;
  
  private static int COLOR_ACCENT = -9710683;
  
  private static int COLOR_ACCENT_DIM = -11620474;
  
  private static final int COLOR_DIVIDER = 0;
  
  private static final int COLOR_SEARCH_OUTLINE = -14274495;
  
  private static final int COLOR_ROW_OUTLINE = 0;
  
  private static final int COLOR_KEY_BG = -15195855;
  
  private static final int SCROLL_STEP = 24;
  
  private Module listeningBind = null;
  
  private ModuleActivationKey listeningActivationBind = null;
  
  private Setting<String> listeningString = null;
  
  private Setting<String> expandedStringListSetting = null;
  
  private boolean stringListAddActive = false;
  
  private String stringListAddBuffer = "";
  
  private Setting<Color> expandedColorSetting = null;
  
  private Setting<Color> activeColorSetting = null;
  
  private BlockListSetting expandedBlocksSetting = null;
  
  private EntityTypeSetting expandedMobsSetting = null;
  
  private c colorDragMode = c.NONE;
  
  private boolean searchActive = false;
  
  private boolean blockSearchActive = false;
  
  private boolean mobSearchActive = false;
  
  private String searchQuery = "";
  
  private String blockSearchQuery = "";
  
  private String mobSearchQuery = "";
  
  private int mobPickerScroll = 0;
  
  private int verticalScroll = 0;
  
  private int blockPickerScroll = 0;
  
  private float uiScale = 1.0F;
  
  private Setting<?> draggingNumericSetting = null;
  
  private Module draggingNumericModule = null;
  
  private int draggingNumericCatX = 0;
  
  private final EnumMap<Category, int[]> categoryOffsets = (EnumMap)new EnumMap<>(Category.class);
  
  private Category draggingCategory = null;
  
  private int dragGrabOffsetX = 0;
  
  private int dragGrabOffsetY = 0;
  
  private final HashMap<String, Float> animValues = new HashMap<>();
  
  private long lastAnimNanos = 0L;
  
  private float frameDt = 0.016666668F;
  
  private final HashMap<String, Long> moduleOpenTime = new HashMap<>();
  
  private static final long MODULE_STAGGER_MS = 35L;
  
  private static final long MODULE_SLIDE_DURATION_MS = 220L;
  
  public static ClickGUI INSTANCE;
  
  private void drawStyledText(class_332 paramclass_332, String paramString, int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
    FontCache.INSTANCE.drawString(paramclass_332, paramString, paramInt1, paramInt2, paramInt3);
  }
  
  private int fontWidth(String paramString) {
    return FontCache.INSTANCE.getWidth(paramString);
  }
  
  private String fontTrimToWidth(String paramString, int paramInt) {
    if (fontWidth(paramString) <= paramInt)
      return paramString; 
    String str = "...";
    int i = fontWidth(str);
    while (paramString.length() > 0 && fontWidth(paramString) + i > paramInt)
      paramString = paramString.substring(0, paramString.length() - 1); 
    return paramString + paramString;
  }
  
  private void updateAnimDt() {
    long l = System.nanoTime();
    if (this.lastAnimNanos != 0L)
      this.frameDt = Math.min(0.1F, (float)(l - this.lastAnimNanos) / 1.0E9F); 
    this.lastAnimNanos = l;
  }
  
  private float anim(String paramString, float paramFloat1, float paramFloat2) {
    if (!ConfigSerializer.animationsEnabled()) {
      this.animValues.put(paramString, Float.valueOf(paramFloat1));
      return paramFloat1;
    } 
    float f = ((Float)this.animValues.getOrDefault(paramString, Float.valueOf(paramFloat1))).floatValue();
    paramFloat2 = 1.0F - (float)Math.exp((-paramFloat2 * this.frameDt));
    paramFloat1 = f + (paramFloat1 - f) * paramFloat2;
    this.animValues.put(paramString, Float.valueOf(paramFloat1));
    return paramFloat1;
  }
  
  private int getModuleExpandedHeight(Module paramModule) {
    int i = 19;
    if (paramModule instanceof ModuleActivationKey)
      i += 19; 
    if ("Config Share".equals(paramModule.getName()))
      i += 19; 
    for (Setting<Color> setting : (Iterable<Setting<Color>>)paramModule.getSettings()) {
      i += 19;
      if (setting instanceof BlockListSetting) {
        BlockListSetting blockListSetting = (BlockListSetting)setting;
        if (this.expandedBlocksSetting == blockListSetting)
          i += getBlockPickerExtraHeight(blockListSetting); 
      } 
      if (setting instanceof EntityTypeSetting) {
        EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
        if (this.expandedMobsSetting == entityTypeSetting)
          i += getMobPickerExtraHeight(entityTypeSetting); 
      } 
      if (setting.getValue() instanceof Color && this.expandedColorSetting == setting)
        i += 112; 
      if (isStringListSetting(paramModule, setting) && this.expandedStringListSetting == setting)
        i += getStringListEditorExtraHeight(setting); 
    } 
    return i;
  }
  
  private boolean isStringListSetting(Module paramModule, Setting<?> paramSetting) {
    return (paramModule == null || paramSetting == null) ? false : (!(paramSetting.getValue() instanceof String) ? false : (("Friends".equalsIgnoreCase(paramModule.getName()) && paramSetting.matchesName("Names")) ? true : (("TabDetector".equalsIgnoreCase(paramModule.getName()) && paramSetting.matchesName("Target Players")))));
  }
  
  private int getStringListEditorExtraHeight(Setting<?> paramSetting) {
    List<String> list = parseStringList(paramSetting);
    return (Math.min(6, list.size()) + 1) * 19;
  }
  
  private List<String> parseStringList(Setting<?> paramSetting) {
    if (paramSetting == null || !(paramSetting.getValue() instanceof String))
      return new ArrayList<>(); 
    String str;
    if ((str = (String)paramSetting.getValue()) == null || str.isBlank())
      return new ArrayList<>(); 
    str = str.replace('\n', ',').replace('\r', ',');
    ArrayList<String> arrayList = new ArrayList();
    String[] arrayOfString;
    int i = (arrayOfString = str.split(",")).length;
    for (byte b = 0; b < i; b++) {
      String str1;
      if (!(str1 = ((str1 = arrayOfString[b]) == null) ? "" : str1.trim()).isEmpty())
        arrayList.add(str1); 
    } 
    LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
    for (String str1 : arrayList)
      linkedHashSet.add(str1.toLowerCase(Locale.ROOT)); 
    return new ArrayList<>(linkedHashSet);
  }
  
  private void setStringListFromLowerList(Setting<String> paramSetting, List<String> paramList) {
    if (paramSetting == null)
      return; 
    StringBuilder stringBuilder = new StringBuilder();
    Iterator<String> iterator = paramList.iterator();
    while (iterator.hasNext()) {
      String str;
      if (!(str = ((str = iterator.next()) == null) ? "" : str.trim()).isEmpty()) {
        if (!stringBuilder.isEmpty())
          stringBuilder.append(", "); 
        stringBuilder.append(str);
      } 
    } 
    paramSetting.setValue(stringBuilder.toString());
  }
  
  private float computeUiScale() {
    int i = ConfigSerializer.menuSizePercent();
    i = Math.max(1, Math.min(10, i));
    return 0.8F + (i - 1) * 0.06666667F;
  }
  
  private double toUiX(double paramDouble) {
    return paramDouble / Math.max(1.0E-4F, this.uiScale);
  }
  
  private double toUiY(double paramDouble) {
    return paramDouble / Math.max(1.0E-4F, this.uiScale);
  }
  
  private int uiWidth() {
    return Math.round(this.field_22789 / Math.max(1.0E-4F, this.uiScale));
  }
  
  private int uiHeight() {
    return Math.round(this.field_22790 / Math.max(1.0E-4F, this.uiScale));
  }
  
  private float getExpandProgress(Module paramModule, String paramString) {
    return anim(paramString + "/expand", paramModule.isExpanded() ? 1.0F : 0.0F, 20.0F);
  }
  
  private static int lerpARGB(int paramInt1, int paramInt2, float paramFloat) {
    if (paramFloat <= 0.0F)
      return paramInt1; 
    if (paramFloat >= 1.0F)
      return paramInt2; 
    int i = paramInt1 >>> 24 & 0xFF;
    int j = paramInt1 >>> 16 & 0xFF;
    int k = paramInt1 >>> 8 & 0xFF;
    paramInt1 &= 0xFF;
    int m = paramInt2 >>> 24 & 0xFF;
    int n = paramInt2 >>> 16 & 0xFF;
    int i1 = paramInt2 >>> 8 & 0xFF;
    paramInt2 &= 0xFF;
    i = (int)(i + (m - i) * paramFloat);
    j = (int)(j + (n - j) * paramFloat);
    k = (int)(k + (i1 - k) * paramFloat);
    paramInt1 = (int)(paramInt1 + (paramInt2 - paramInt1) * paramFloat);
    return i << 24 | j << 16 | k << 8 | paramInt1;
  }
  
  private int[] getCategoryOffset(Category paramCategory) {
    return this.categoryOffsets.computeIfAbsent(paramCategory, paramCategory -> new int[2]);
  }
  
  private int getCategoryX(Category paramCategory, int paramInt) {
    int i = CACHED_CATEGORIES.length * 155 + (CACHED_CATEGORIES.length - 1) * 12;
    return Math.max(10, (uiWidth() - i) / 2) + paramInt * 167 + getCategoryOffset(paramCategory)[0];
  }
  
  private int getCategoryY(Category paramCategory) {
    return getContentTop() + this.verticalScroll + getCategoryOffset(paramCategory)[1];
  }
  
  public ClickGUI() {
    super((class_2561)class_2561.method_43470("Water Menu"));
    INSTANCE = this;
  }
  
  public void method_25426() {
    super.method_25426();
    this.moduleOpenTime.clear();
  }
  
  public void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    COLOR_ACCENT = ConfigSerializer.getAccentARGB();
    COLOR_PANEL_BG = ConfigSerializer.getBackgroundARGB();
    Color color = ConfigSerializer.getAccentColor();
    COLOR_ACCENT_DIM = 0xFF000000 | Math.max(0, color.getRed() - 30) << 16 | Math.max(0, color.getGreen() - 35) << 8 | Math.max(0, color.getBlue() - 20);
    updateAnimDt();
    this.uiScale = computeUiScale();
    int i = Math.round(paramInt1 / this.uiScale);
    int j = Math.round(paramInt2 / this.uiScale);
    paramclass_332.method_51448().pushMatrix();
    paramclass_332.method_51448().scale(this.uiScale, this.uiScale);
    this.verticalScroll = clampVerticalScroll(this.verticalScroll);
    int k = Math.min(260, uiWidth() - 60);
    int m = (uiWidth() - k) / 2;
    int n = uiHeight() - 20 - 60;
    int i1 = this.searchActive ? COLOR_ACCENT : -14274495;
    TimeUtil.drawRoundedRect(paramclass_332, m, n, k, 20.0F, 8.0F, COLOR_PANEL_BG, false);
    TimeUtil.drawOutline(paramclass_332, m, n, k, 20.0F, 8.0F, 1.0F, i1, false);
    String str = this.searchQuery.isEmpty() ? "Search modules..." : this.searchQuery;
    int i2 = (this.searchQuery.isEmpty() && !this.searchActive) ? -6642510 : -1511950;
    int i3 = (System.currentTimeMillis() / 500L % 2L == 0L) ? 1 : 0;
    if (this.searchActive && i3)
      str = str + "_"; 
    drawInputTextClipped(paramclass_332, m, n, k, 20.0F, str, m + 8, n + 6, i2);
    Category[] arrayOfCategory = CACHED_CATEGORIES;
    for (m = 0; m < arrayOfCategory.length; m++) {
      Category category = arrayOfCategory[m];
      int i4 = getCategoryX(category, m);
      i2 = getCategoryY(category);
      i3 = getPanelHeight(category);
      TimeUtil.drawRoundedRect(paramclass_332, i4, i2, 155.0F, i3, 8.0F, COLOR_PANEL_BG, false);
      TimeUtil.drawOutline(paramclass_332, i4, i2, 155.0F, i3, 8.0F, 1.0F, 0, false);
      TimeUtil.drawRoundedRect(paramclass_332, i4, i2, 155.0F, 22.0F, 8.0F, 8.0F, 6.0F, 6.0F, false, new int[] { 0 });
      class_1799 class_1799 = category.getIcon();
      int i5 = i4 + 10;
      int i6 = i2 + 10 / 2;
      paramclass_332.method_51448().pushMatrix();
      paramclass_332.method_51448().translate(i5, i6);
      paramclass_332.method_51448().scale(0.75F, 0.75F);
      paramclass_332.method_51427(class_1799, 0, 0);
      paramclass_332.method_51448().popMatrix();
      drawStyledText(paramclass_332, category.getName(), i4 + 10 + 16, i2 + 6, -1511950, false);
      TimeUtil.drawRoundedRect(paramclass_332, (i4 + 10), (i2 + 22 - 2), 135.0F, 1.0F, 0.5F, 0, false);
      FontCache.setClipBottom(i2 + i3);
      i2 = i2 + 22 + 6;
      List list = ModuleManager.INSTANCE.getModulesInCategory(category);
      byte b = 0;
      i5 = 0;
      long l = System.currentTimeMillis();
      for (Module module : list) {
        if (matchesQuery(module)) {
          String str1 = category.name() + "/" + category.name() + "/openTime";
          if (!this.moduleOpenTime.containsKey(str1))
            this.moduleOpenTime.put(str1, Long.valueOf(l + i5 * 35L)); 
          i5++;
        } 
      } 
      for (Module module : list) {
        if (matchesQuery(module)) {
          String str1 = category.name() + "/" + category.name() + "/openTime";
          Long long_ = this.moduleOpenTime.get(str1);
          float f2 = 1.0F;
          if (long_ != null) {
            long l1;
            if ((l1 = System.currentTimeMillis() - long_.longValue()) < 0L) {
              f2 = 0.0F;
            } else {
              float f = Math.min(1.0F, (float)l1 / 220.0F);
              f2 = 1.0F - (float)Math.pow((1.0F - f), 3.0D);
            } 
          } 
          int i11 = (int)((1.0F - f2) * -14.0F);
          int i12 = (int)(f2 * 255.0F);
          b++;
          boolean bool = (i >= i4 + 4 && i <= i4 + 155 - 4 && j >= i2 && j <= i2 + 17) ? true : false;
          String str2 = category.name() + "/" + category.name();
          float f1 = anim(str2 + "/hover", bool ? 1.0F : 0.0F, 14.0F);
          float f3 = anim(str2 + "/enabled", module.isEnabled() ? 1.0F : 0.0F, 12.0F);
          int i8 = lerpARGB(0, 872415231, f1);
          int i9 = COLOR_ACCENT & 0xFFFFFF | (int)(180.0F * f3) << 24;
          i8 = lerpARGB(i8, i9, f3);
          int i7 = lerpARGB(lerpARGB(-6642510, -1511950, f1), -1, f3);
          paramclass_332.method_51448().pushMatrix();
          paramclass_332.method_51448().translate(0.0F, i11);
          Math.min(255, i12);
          TimeUtil.drawRoundedRect(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, multiplyAlpha(i8, f2), false);
          TimeUtil.drawOutline(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, 1.0F, (f3 > 0.01F) ? multiplyAlpha(COLOR_ACCENT, f3 * f2) : 0, false);
          String str3;
          if (!(str3 = getBindLabel(module)).isEmpty()) {
            i8 = fontWidth(str3) + 8;
            i9 = i4 + 155 - 10 - i8;
            int i13 = i2 + 3;
            int i14 = COLOR_ACCENT & 0xFFFFFF | 0x44000000;
            TimeUtil.drawRoundedRect(paramclass_332, i9, i13, i8, 10.0F, 4.0F, i14, false);
            TimeUtil.drawOutline(paramclass_332, i9, i13, i8, 10.0F, 4.0F, 1.0F, COLOR_ACCENT & 0xFFFFFF | 0x66000000, false);
            drawStyledText(paramclass_332, str3, i9 + 4, i13 + 2, COLOR_ACCENT, false);
          } 
          drawStyledText(paramclass_332, module.getName(), i4 + 10 + 4, i2 + 4, multiplyAlpha(i7, f2), false);
          paramclass_332.method_51448().popMatrix();
          i2 += 19;
          float f4 = getExpandProgress(module, str2);
          i9 = getModuleExpandedHeight(module);
          int i10 = Math.round(f4 * i9);
          if (f4 > 0.001F) {
            String str5;
            int i13 = i2;
            float f5 = easeOutCubic(f4);
            f2 = -(1.0F - f5) * 4.0F;
            if (!module.isExpanded()) {
              for (byte b1 = 0; b1 < module.getSettings().size() + 2; b1++)
                this.animValues.remove(str2 + "/stagger/" + str2); 
              this.animValues.remove(str2 + "/stagger/bind");
              this.animValues.remove(str2 + "/stagger/act");
            } 
            str3 = getKeyDisplayName(module.getBind());
            String str4 = (this.listeningBind == module) ? "Bind: ..." : ("Bind: " + str3);
            float f6 = clamp01((i10 - i2 - i13) / 17.0F);
            float f7 = f5 * f6;
            float f8 = anim(str2 + "/stagger/bind", module.isExpanded() ? 0.0F : -10.0F, 20.0F);
            paramclass_332.method_51448().pushMatrix();
            paramclass_332.method_51448().translate(0.0F, f2 + f8);
            TimeUtil.drawRoundedRect(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, multiplyAlpha(-15196373, f7), false);
            TimeUtil.drawOutline(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, 1.0F, multiplyAlpha(0, f7), false);
            drawStyledText(paramclass_332, str4, i4 + 10, i2 + 4, multiplyAlpha(-6642510, f7), false);
            paramclass_332.method_51448().popMatrix();
            i2 += 19;
            if (module instanceof ModuleActivationKey) {
              ModuleActivationKey moduleActivationKey = (ModuleActivationKey)module;
              str4 = getKeyDisplayName(moduleActivationKey.getActivationKey());
              str5 = (this.listeningActivationBind == moduleActivationKey) ? "Activation: ..." : ("Activation: " + str4);
              f7 = clamp01((i10 - i2 - i13) / 17.0F);
              f8 = f5 * f7;
              f7 = anim(str2 + "/stagger/act", module.isExpanded() ? 0.0F : -10.0F, 18.0F);
              paramclass_332.method_51448().pushMatrix();
              paramclass_332.method_51448().translate(0.0F, f2 + f7);
              TimeUtil.drawRoundedRect(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, multiplyAlpha(-15196373, f8), false);
              TimeUtil.drawOutline(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, 1.0F, multiplyAlpha(0, f8), false);
              drawStyledText(paramclass_332, str5, i4 + 10, i2 + 4, multiplyAlpha(-6642510, f8), false);
              paramclass_332.method_51448().popMatrix();
              i2 += 19;
            } 
            if ("Config Share".equals(module.getName())) {
              float f9 = clamp01((i10 - i2 - i13) / 17.0F);
              float f10 = f5 * f9;
              int i14 = pointInRect(i, j, (i4 + 4), i2, 147.0F, 17.0F) ? multiplyAlpha(COLOR_ACCENT, f10) : multiplyAlpha(-15722464, f10);
              paramclass_332.method_51448().pushMatrix();
              paramclass_332.method_51448().translate(0.0F, f2);
              TimeUtil.drawRoundedRect(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, i14, false);
              TimeUtil.drawOutline(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, 1.0F, multiplyAlpha(COLOR_ACCENT, f10 * 0.6F), false);
              drawStyledText(paramclass_332, "Open Config Manager", i4 + 10, i2 + 4, multiplyAlpha(-1, f10), false);
              paramclass_332.method_51448().popMatrix();
              i2 += 19;
            } 
            boolean bool1 = false;
            Iterator iterator = module.getSettings().iterator();
            while (true) {
              while (true)
                break; 
              if (str5.getValue() instanceof Color && this.expandedColorSetting == str5)
                i2 += 112; 
            } 
            i2 = i13 + i10;
          } 
        } 
      } 
      if (b == 0) {
        TimeUtil.drawRoundedRect(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, 0, false);
        TimeUtil.drawOutline(paramclass_332, (i4 + 4), i2, 147.0F, 17.0F, 5.0F, 1.0F, 0, false);
        drawStyledText(paramclass_332, "No results", i4 + 10, i2 + 4, -6642510, false);
      } 
      FontCache.clearClip();
    } 
    paramclass_332.method_51448().popMatrix();
    if (this.listeningBind != null) {
      for (m = 32; m <= 348; m++) {
        if (m != 256 && m != 259 && GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), m) == 1) {
          this.listeningBind.setBind(m);
          this.listeningBind = null;
          break;
        } 
      } 
      if (this.listeningBind != null && GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), 259) == 1) {
        this.listeningBind.setBind(0);
        this.listeningBind = null;
      } 
      if (GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), 256) == 1)
        this.listeningBind = null; 
    } 
    if (this.listeningActivationBind != null) {
      for (m = 32; m <= 348; m++) {
        if (m != 256 && m != 259 && GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), m) == 1) {
          this.listeningActivationBind.setActivationKey(m);
          this.listeningActivationBind = null;
          break;
        } 
      } 
      if (this.listeningActivationBind != null && GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), 259) == 1) {
        this.listeningActivationBind.setActivationKey(0);
        this.listeningActivationBind = null;
      } 
      if (GLFW.glfwGetKey(class_310.method_1551().method_22683().method_4490(), 256) == 1)
        this.listeningActivationBind = null; 
    } 
  }
  
  private void drawBlocksSettingSummary(class_332 paramclass_332, BlockListSetting paramBlockListSetting, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4) {
    String str1 = (this.expandedBlocksSetting == paramBlockListSetting) ? "v" : ">";
    int k = fontWidth(str1);
    int j = Math.round(paramFloat1 + paramFloat2 - 6.0F - k);
    k = Math.max(30, j - Math.round(paramFloat1) + 10 + fontWidth(paramBlockListSetting.getName()) + 14);
    int m = multiplyAlpha((this.expandedBlocksSetting == paramBlockListSetting || paramBlockListSetting.size() > 0) ? -1511950 : -6642510, paramFloat4);
    String str2 = (paramBlockListSetting.size() == 0) ? "Choose" : buildBlocksPreviewText(paramBlockListSetting);
    str2 = trimWithEllipsis(str2, Math.round((k - 18) / 0.9F));
    k = Math.max(34, Math.min(k, fontWidth(str2) + 22));
    int n = j - k - 6;
    int i1 = multiplyAlpha((paramBlockListSetting.size() > 0) ? COLOR_ACCENT_DIM : -15195855, paramFloat4);
    class_1799 class_1799 = getPreviewBlockStack(paramBlockListSetting);
    drawStyledText(paramclass_332, paramBlockListSetting.getName(), Math.round(paramFloat1) + 10, Math.round(paramFloat3) + 4, m, false);
    TimeUtil.drawRoundedRect(paramclass_332, n, paramFloat3 + 2.0F, k, 12.0F, 5.0F, i1, false);
    TimeUtil.drawOutline(paramclass_332, n, paramFloat3 + 2.0F, k, 12.0F, 5.0F, 1.0F, multiplyAlpha(0, paramFloat4), false);
    if (!class_1799.method_7960())
      paramclass_332.method_51427(class_1799, n + 2, Math.round(paramFloat3) + 1); 
    int i = n + (class_1799.method_7960() ? 6 : 16);
    drawScaledText(paramclass_332, str2, i, paramFloat3 + 4.0F, 0.9F, multiplyAlpha(-1511950, paramFloat4));
    drawStyledText(paramclass_332, str1, j, Math.round(paramFloat3) + 4, multiplyAlpha(-6642510, paramFloat4), false);
  }
  
  private void drawBlocksPicker(class_332 paramclass_332, BlockListSetting paramBlockListSetting, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2) {
    b b = buildBlockPickerLayout(paramFloat1, paramFloat2, paramFloat3, paramBlockListSetting);
    List<class_2248> list = getFilteredBlocks(paramBlockListSetting);
    this.blockPickerScroll = clampBlockPickerScroll(list.size(), this.blockPickerScroll);
    TimeUtil.drawRoundedRect(paramclass_332, b.a, b.b, b.c, b.d, 6.0F, -15195855, false);
    TimeUtil.drawOutline(paramclass_332, b.a, b.b, b.c, b.d, 6.0F, 1.0F, 0, false);
    int j = (this.blockSearchActive && this.expandedBlocksSetting == paramBlockListSetting) ? COLOR_ACCENT : -14274495;
    TimeUtil.drawRoundedRect(paramclass_332, b.e, b.f, b.g, b.h, 5.0F, COLOR_PANEL_BG, false);
    TimeUtil.drawOutline(paramclass_332, b.e, b.f, b.g, b.h, 5.0F, 1.0F, j, false);
    TimeUtil.drawRoundedRect(paramclass_332, b.i, b.j, b.k, b.l, 5.0F, 0, false);
    TimeUtil.drawOutline(paramclass_332, b.i, b.j, b.k, b.l, 5.0F, 1.0F, 0, false);
    String str = this.blockSearchQuery.isEmpty() ? "Search blocks..." : this.blockSearchQuery;
    if (this.blockSearchActive && this.expandedBlocksSetting == paramBlockListSetting && System.currentTimeMillis() / 500L % 2L == 0L)
      str = str + "_"; 
    int k = (this.blockSearchQuery.isEmpty() && !this.blockSearchActive) ? -6642510 : -1511950;
    drawInputTextClipped(paramclass_332, b.e, b.f, Math.max(0.0F, b.g), Math.max(0.0F, b.h), str, Math.round(b.e) + 6, Math.round(b.f) + 4, k);
    drawStyledText(paramclass_332, "Clear", Math.round(b.i) + 4, Math.round(b.j) + 4, -6642510, false);
    if (list.isEmpty()) {
      TimeUtil.drawRoundedRect(paramclass_332, b.m, b.n, b.o, 16.0F, 5.0F, 0, false);
      TimeUtil.drawOutline(paramclass_332, b.m, b.n, b.o, 16.0F, 5.0F, 1.0F, 0, false);
      drawStyledText(paramclass_332, "No blocks found", Math.round(b.m) + 6, Math.round(b.n) + 4, -6642510, false);
      return;
    } 
    int i = Math.min(5, list.size());
    k = (list.size() > i) ? 1 : 0;
    float f = b.o;
    int m;
    int n;
    for (m = 0; m < i && (n = this.blockPickerScroll + m) < list.size(); m++) {
      class_2248 class_2248 = list.get(n);
      float f2 = b.n + (m * 18);
      int i2 = (paramInt1 >= b.m && paramInt1 <= b.m + b.o && paramInt2 >= f2 && paramInt2 <= f2 + 18.0F - 2.0F) ? 1 : 0;
      boolean bool;
      n = (bool = paramBlockListSetting.contains(class_2248)) ? 857419306 : (i2 ? 872415231 : 0);
      i2 = bool ? COLOR_ACCENT : -1511950;
      TimeUtil.drawRoundedRect(paramclass_332, b.m, f2, f, 16.0F, 5.0F, n, false);
      TimeUtil.drawOutline(paramclass_332, b.m, f2, f, 16.0F, 5.0F, 1.0F, 0, false);
      class_1799 class_1799 = new class_1799((class_1935)class_2248);
      int i3 = Math.round(b.m) + 5;
      if (!class_1799.method_7960()) {
        paramclass_332.method_51427(class_1799, Math.round(b.m) + 2, Math.round(f2) + 1);
        i3 += 16;
      } 
      float f1 = b.m + f - 10.0F;
      int i4 = Math.max(20, Math.round(f1) - i3 - 4);
      String str1 = trimWithEllipsis(paramBlockListSetting.getDisplayName(class_2248), Math.round(i4 / 0.9F));
      drawScaledText(paramclass_332, str1, i3, f2 + 4.0F, 0.9F, i2);
      int i1 = bool ? COLOR_ACCENT : -14274495;
      TimeUtil.drawRoundedRect(paramclass_332, f1, f2 + 5.0F, 6.0F, 6.0F, 2.5F, bool ? COLOR_ACCENT : -15195855, false);
      TimeUtil.drawOutline(paramclass_332, f1, f2 + 5.0F, 6.0F, 6.0F, 2.5F, 1.0F, i1, false);
    } 
    if (k != 0) {
      m = Math.max(1, list.size() - i);
      float f1 = b.m + b.o - 4.0F;
      float f2 = b.n + 1.0F;
      float f3 = b.p - 2.0F;
      float f4 = Math.max(12.0F, f3 * i / list.size());
      float f5 = (f3 - f4) * this.blockPickerScroll / m;
      TimeUtil.drawRoundedRect(paramclass_332, f1, f2, 4.0F, f3, 2.0F, COLOR_PANEL_BG, false);
      TimeUtil.drawRoundedRect(paramclass_332, f1, f2 + f5, 4.0F, f4, 2.0F, COLOR_ACCENT_DIM, false);
    } 
  }
  
  private void drawColorSetting(class_332 paramclass_332, Setting<Color> paramSetting, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4, float paramFloat5, float paramFloat6) {
    Color color = (Color)paramSetting.getValue();
    paramFloat2 = paramFloat1 + paramFloat2 - 5.0F - 12.0F;
    float f3 = paramFloat3 + (paramInt - 4.0F - 12.0F) / 2.0F;
    TimeUtil.drawRoundedRect(paramclass_332, paramFloat2, f3 + 2.0F, 12.0F, 12.0F, 4.0F, multiplyAlpha((Color)paramSetting.getValue(), paramFloat6), false);
    TimeUtil.drawOutline(paramclass_332, paramFloat2, f3 + 2.0F, 12.0F, 12.0F, 4.0F, 1.0F, multiplyAlpha(-1427114245, paramFloat6), false);
    if (paramFloat5 <= 0.01F)
      return; 
    float f1 = easeOutCubic(paramFloat5) * paramFloat6;
    paramFloat1 += 4.0F;
    paramFloat2 = paramFloat3 + paramInt + 6.0F;
    paramFloat3 = Math.max(1.0F, 80.0F * f1);
    float f2 = Math.max(1.0F, 16.0F * f1);
    paramFloat5 = paramFloat1 + paramFloat3 + 6.0F;
    paramFloat6 = getHue(color);
    f3 = getSaturation(color);
    float f4 = getBrightness(color);
    float f5 = paramFloat3 / 12.0F;
    paramFloat3 / 12.0F;
    for (byte b1 = 0; b1 < 12; b1++) {
      float f = 1.0F - b1 / 12.0F;
      for (byte b = 0; b < 12; b++) {
        float f10 = b / 12.0F;
        int k = withAlpha(Color.HSBtoRGB(paramFloat6, f10, f), f1);
        paramclass_332.method_25294((int)(paramFloat1 + b * f5), (int)(paramFloat2 + b1 * f5), (int)(paramFloat1 + (b + 1) * f5), (int)(paramFloat2 + (b1 + 1) * f5), k);
      } 
    } 
    TimeUtil.drawOutline(paramclass_332, paramFloat1, paramFloat2, paramFloat3, paramFloat3, 3.0F, 1.0F, withAlpha(1728053247, f1), false);
    float f6 = paramFloat1 + f3 * paramFloat3;
    float f7 = paramFloat2 + (1.0F - f4) * paramFloat3;
    TimeUtil.drawRoundedRect(paramclass_332, f6 - 4.0F, f7 - 4.0F, 8.0F, 8.0F, 4.0F, withAlpha(-2013265920, f1), false);
    TimeUtil.drawOutline(paramclass_332, f6 - 4.0F, f7 - 4.0F, 8.0F, 8.0F, 4.0F, 2.0F, withAlpha(-1, f1), false);
    int j = (int)paramFloat3;
    for (byte b2 = 0; b2 < j; b2++) {
      float f = b2 / j;
      int k = withAlpha(0xFF000000 | Color.HSBtoRGB(f, 1.0F, 1.0F) & 0xFFFFFF, f1);
      paramclass_332.method_25294((int)paramFloat5, (int)(paramFloat2 + b2), (int)(paramFloat5 + f2), (int)(paramFloat2 + b2 + 1.0F), k);
    } 
    TimeUtil.drawOutline(paramclass_332, paramFloat5, paramFloat2, f2, paramFloat3, 2.0F, 1.0F, withAlpha(1728053247, f1), false);
    float f8 = paramFloat2 + paramFloat6 * paramFloat3;
    TimeUtil.drawRoundedRect(paramclass_332, paramFloat5 - 2.0F, f8 - 1.0F, f2 + 4.0F, 3.0F, 1.5F, withAlpha(-1, f1), false);
    float f9 = paramFloat2 + paramFloat3 + 6.0F;
    f3 = (paramFloat3 + 6.0F + f2) / 2.0F - 2.0F;
    paramFloat2 = Math.max(1.0F, 14.0F * f1);
    int i = multiplyAlpha(color, f1);
    TimeUtil.drawRoundedRect(paramclass_332, paramFloat1, f9, f3, paramFloat2, 3.0F, i, false);
    TimeUtil.drawRoundedRect(paramclass_332, paramFloat1 + f3 + 4.0F, f9, f3, paramFloat2, 3.0F, i, false);
    TimeUtil.drawOutline(paramclass_332, paramFloat1, f9, f3, paramFloat2, 3.0F, 1.0F, withAlpha(1442840575, f1), false);
    TimeUtil.drawOutline(paramclass_332, paramFloat1 + f3 + 4.0F, f9, f3, paramFloat2, 3.0F, 1.0F, withAlpha(1442840575, f1), false);
    drawStyledText(paramclass_332, "ORIGINAL", (int)(paramFloat1 + 2.0F), (int)(f9 + paramFloat2 + 2.0F), withAlpha(-6642510, f1), false);
    drawStyledText(paramclass_332, "NEW", (int)(paramFloat1 + f3 + 6.0F), (int)(f9 + paramFloat2 + 2.0F), withAlpha(-6642510, f1), false);
  }
  
  public float getHue(Color paramColor) {
    return Color.RGBtoHSB(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), null)[0];
  }
  
  public float getSaturation(Color paramColor) {
    return Color.RGBtoHSB(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), null)[1];
  }
  
  public float getBrightness(Color paramColor) {
    return Color.RGBtoHSB(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), null)[2];
  }
  
  public float getAlphaFloat(Color paramColor) {
    return paramColor.getAlpha() / 255.0F;
  }
  
  private void drawStripBar(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt, IntFunction<Integer> paramIntFunction) {
    if (paramFloat4 <= 0.0F)
      return; 
    float f = Math.max(1.0F, paramFloat3 / paramInt);
    for (byte b = 0; b < paramInt; b++) {
      float f1 = paramFloat1 + f * b;
      float f2 = (b == paramInt - 1) ? (paramFloat1 + paramFloat3 - f1) : (f + 1.0F);
      float f3 = (b == 0) ? paramFloat5 : 0.0F;
      float f4 = (b == paramInt - 1) ? paramFloat5 : 0.0F;
      int i = ((Integer)paramIntFunction.apply(b)).intValue();
      TimeUtil.drawRoundedRect(paramclass_332, f1, paramFloat2, f2, paramFloat4, f3, f4, f4, f3, false, new int[] { i });
    } 
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    int i;
    this.uiScale = computeUiScale();
    double d1 = toUiX(paramclass_11909.comp_4798());
    double d2 = toUiY(paramclass_11909.comp_4799());
    int j = paramclass_11909.method_74245();
    this.activeColorSetting = null;
    this.colorDragMode = c.NONE;
    this.draggingNumericSetting = null;
    this.draggingNumericModule = null;
    int k = Math.min(260, uiWidth() - 60);
    int m = (uiWidth() - k) / 2;
    int n = uiHeight() - 20 - 60;
    if (d1 >= m && d1 <= (m + k) && d2 >= n && d2 <= (n + 20)) {
      this.searchActive = true;
      this.blockSearchActive = false;
      this.listeningBind = null;
      this.listeningActivationBind = null;
      this.listeningString = null;
      return true;
    } 
    this.searchActive = false;
    if (j == 0) {
      Category[] arrayOfCategory1 = CACHED_CATEGORIES;
      for (m = 0; m < arrayOfCategory1.length; m++) {
        n = getCategoryX(arrayOfCategory1[m], m);
        int i1 = getCategoryY(arrayOfCategory1[m]);
        if (d1 >= n && d1 <= (n + 155) && d2 >= i1 && d2 <= (i1 + 22)) {
          this.draggingCategory = arrayOfCategory1[m];
          this.dragGrabOffsetX = (int)(d1 - n);
          this.dragGrabOffsetY = (int)(d2 - i1);
          return true;
        } 
      } 
    } 
    Category[] arrayOfCategory = CACHED_CATEGORIES;
    m = 0;
    while (m < arrayOfCategory.length) {
      float f;
      Category category = arrayOfCategory[m];
      int i1 = getCategoryX(category, m);
      int i2 = getCategoryY(category) + 22 + 6;
      Iterator<Module> iterator = ModuleManager.INSTANCE.getModulesInCategory(category).iterator();
      while (iterator.hasNext()) {
        Module module = iterator.next();
        if (matchesQuery(module)) {
          if (d1 >= (i1 + 4) && d1 <= (i1 + 155 - 4) && d2 >= i2 && d2 <= (i2 + 17)) {
            if (j == 1 && module.getName().equals("Chat Macro")) {
              class_310.method_1551().method_1507((class_437)new EventType(this));
              return true;
            } 
            if (j == 1 && module.getName().equals("Chat Macro")) {
              class_310.method_1551().method_1507((class_437)new EventType(this));
              return true;
            } 
            if (j == 1 && module.getName().equals("Block ESP")) {
              Iterator<Module> iterator1 = ModuleManager.INSTANCE.getModules().iterator();
              while (iterator1.hasNext()) {
                Module module1;
                if (module1 = iterator1.next() instanceof ScrollManager) {
                  ScrollManager scrollManager = (ScrollManager)module1;
                  class_310.method_1551().method_1507((class_437)new EventBus(scrollManager, this));
                  return true;
                } 
              } 
            } 
            if (j == 0) {
              module.toggle();
            } else if (j == 1) {
              module.setExpanded(!module.isExpanded());
            } 
            return true;
          } 
          i2 += 19;
          if (module.isExpanded()) {
            if (d1 >= (i1 + 4) && d1 <= (i1 + 155 - 4) && d2 >= i2 && d2 <= (i2 + 17)) {
              if (j == 1) {
                module.setBind(0);
                this.listeningBind = null;
                this.listeningActivationBind = null;
              } else if (j == 0) {
                this.listeningBind = module;
                this.listeningActivationBind = null;
              } 
              return true;
            } 
            i2 += 19;
            if ("Config Share".equals(module.getName())) {
              if (d1 >= (i1 + 4) && d1 <= (i1 + 155 - 4) && d2 >= i2 && d2 <= (i2 + 17)) {
                if (j == 0)
                  class_310.method_1551().method_1507(new ConfigShareScreen()); 
                return true;
              } 
              i2 += 19;
            } 
            if (module instanceof ModuleActivationKey) {
              ModuleActivationKey moduleActivationKey = (ModuleActivationKey)module;
              if (d1 >= (i1 + 4) && d1 <= (i1 + 155 - 4) && d2 >= i2 && d2 <= (i2 + 17)) {
                if (j == 1) {
                  moduleActivationKey.setActivationKey(0);
                  this.listeningActivationBind = null;
                  this.listeningBind = null;
                } else if (j == 0) {
                  this.listeningActivationBind = moduleActivationKey;
                  this.listeningBind = null;
                } 
                return true;
              } 
              i2 += 19;
            } 
            for (Setting<?> setting : (Iterable<Setting<?>>)module.getSettings()) {
              boolean bool;
              if (d1 >= (i1 + 4) && d1 <= (i1 + 155 - 4) && d2 >= i2 && d2 <= (i2 + 17)) {
                if (setting instanceof ModeSetting) {
                  ModeSetting modeSetting = (ModeSetting)setting;
                  if (j == 1) {
                    modeSetting.cyclePrevious();
                  } else {
                    modeSetting.cycleNext();
                  } 
                } else if (setting.getValue() instanceof Boolean) {
                  setting.setValue(Boolean.valueOf(!((Boolean)setting.getValue()).booleanValue()));
                } else if (setting.getValue() instanceof String) {
                  if (isStringListSetting(module, setting)) {
                    if (j == 0) {
                      this.expandedStringListSetting = (this.expandedStringListSetting == setting) ? null : (Setting)setting;
                      this.stringListAddActive = (this.expandedStringListSetting == setting);
                      this.stringListAddBuffer = "";
                      this.listeningString = null;
                    } else if (j == 1) {
                      this.expandedStringListSetting = null;
                      this.stringListAddActive = false;
                      this.stringListAddBuffer = "";
                    } 
                  } else {
                    this.expandedStringListSetting = null;
                    this.stringListAddActive = false;
                    this.stringListAddBuffer = "";
                    this.listeningString = (Setting)setting;
                  } 
                } else if (setting.getValue() instanceof Float || setting.getValue() instanceof Double || setting.getValue() instanceof Integer) {
                  if (j == 0) {
                    this.draggingNumericSetting = setting;
                    this.draggingNumericModule = module;
                    this.draggingNumericCatX = i1;
                    updateNumericSetting(module, setting, d1, i1);
                  } 
                } else if (setting instanceof BlockListSetting) {
                  BlockListSetting blockListSetting = (BlockListSetting)setting;
                  if (j == 0) {
                    if (this.expandedBlocksSetting != blockListSetting) {
                      this.blockSearchQuery = "";
                      this.blockPickerScroll = 0;
                    } 
                    this.expandedBlocksSetting = (this.expandedBlocksSetting == blockListSetting) ? null : blockListSetting;
                    this.blockSearchActive = (this.expandedBlocksSetting == blockListSetting);
                  } else if (j == 1) {
                    blockListSetting.clear();
                    this.blockPickerScroll = 0;
                  } 
                } else if (setting instanceof EntityTypeSetting) {
                  EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
                  if (j == 0) {
                    if (this.expandedMobsSetting != entityTypeSetting) {
                      this.mobSearchQuery = "";
                      this.mobPickerScroll = 0;
                    } 
                    this.expandedMobsSetting = (this.expandedMobsSetting == entityTypeSetting) ? null : entityTypeSetting;
                    this.mobSearchActive = (this.expandedMobsSetting == entityTypeSetting);
                  } else if (j == 1) {
                    entityTypeSetting.clear();
                    this.mobPickerScroll = 0;
                  } 
                } else if (setting.getValue() instanceof Color) {
                  if (j == 0) {
                    this.expandedColorSetting = (this.expandedColorSetting == setting) ? null : (Setting)setting;
                  } else if (j == 1) {
                    this.expandedColorSetting = null;
                  } 
                } 
                return true;
              } 
              if (isStringListSetting(module, setting) && this.expandedStringListSetting == setting) {
                int i3 = i2 + 19;
                int i4 = getStringListEditorExtraHeight(setting);
                int i5 = i1 + 4;
                if (pointInRect(d1, d2, i5, i3, 147.0F, i4)) {
                  String str;
                  Setting<?> setting1 = setting;
                  List<String> list = parseStringList(setting1);
                  m = Math.min(6, list.size());
                  int i6 = 0;
                  while (i6 < m) {
                    int i7 = i3 + i6 * 19;
                    i1 = i5 + 147 - 10 - 12;
                    i7 += 2;
                    if (pointInRect(d1, d2, i1, i7, 12.0F, 12.0F) && j == 0) {
                      str = list.get(i6);
                      list.removeIf(paramString2 -> paramString2.equalsIgnoreCase(paramString1));
                      setStringListFromLowerList((Setting)setting1, list);
                      return true;
                    } 
                    str++;
                  } 
                  i6 = i3 + m * 19;
                  m = i5 + 147 - 10 - 12;
                  i1 = i6 + 2;
                  if (j == 0 && pointInRect(d1, d2, m, i1, 12.0F, 12.0F)) {
                    String str1;
                    if (!(str1 = (this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer.trim()).isEmpty()) {
                      str = str1.toLowerCase(Locale.ROOT);
                      bool = false;
                      Iterator<String> iterator1 = list.iterator();
                      while (iterator1.hasNext()) {
                        if (((String)iterator1.next()).equalsIgnoreCase(str)) {
                          bool = true;
                          break;
                        } 
                      } 
                      if (!bool) {
                        list.add(str);
                        setStringListFromLowerList((Setting)setting1, list);
                      } 
                    } 
                    this.stringListAddBuffer = "";
                    this.stringListAddActive = true;
                    this.listeningString = null;
                    return true;
                  } 
                  if (j == 0 && pointInRect(bool, d2, i5, str, 147.0F, 17.0F)) {
                    this.stringListAddActive = true;
                    this.listeningString = null;
                    return true;
                  } 
                  return true;
                } 
              } 
              if (setting instanceof BlockListSetting) {
                BlockListSetting blockListSetting = (BlockListSetting)setting;
                if (this.expandedBlocksSetting == blockListSetting) {
                  b b = buildBlockPickerLayout((i1 + 4), 147.0F, (i2 + 19), blockListSetting);
                  if (pointInRect(bool, d2, b.i, b.j, b.k, b.l)) {
                    blockListSetting.clear();
                    this.blockPickerScroll = 0;
                    this.blockSearchQuery = "";
                    return true;
                  } 
                  if (pointInRect(bool, d2, b.e, b.f, b.g, b.h)) {
                    this.blockSearchActive = true;
                    this.searchActive = false;
                    this.listeningString = null;
                    return true;
                  } 
                  if (pointInRect(bool, d2, b.a, b.b, b.c, b.d)) {
                    this.blockSearchActive = false;
                    List<class_2248> list = getFilteredBlocks(blockListSetting);
                    i = Math.min(5, Math.max(1, list.size()));
                    int i3;
                    for (paramBoolean = false; paramBoolean < i && (i3 = clampBlockPickerScroll(list.size(), this.blockPickerScroll) + paramBoolean) < list.size(); paramBoolean++) {
                      f = b.n + (paramBoolean * 18);
                      if (pointInRect(bool, d2, b.m, f, b.o, 16.0F)) {
                        blockListSetting.toggle(list.get(i3));
                        return true;
                      } 
                    } 
                    return true;
                  } 
                } 
              } 
              if (setting instanceof EntityTypeSetting) {
                EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
                if (this.expandedMobsSetting == entityTypeSetting) {
                  b b = buildMobPickerLayout((i1 + 4), 147.0F, (i2 + 19), entityTypeSetting);
                  if (pointInRect(bool, d2, b.i, b.j, b.k, b.l)) {
                    entityTypeSetting.clear();
                    this.mobPickerScroll = 0;
                    this.mobSearchQuery = "";
                    return true;
                  } 
                  if (pointInRect(bool, d2, b.e, b.f, b.g, b.h)) {
                    this.mobSearchActive = true;
                    this.searchActive = false;
                    this.listeningString = null;
                    return true;
                  } 
                  if (pointInRect(bool, d2, b.a, b.b, b.c, b.d)) {
                    this.mobSearchActive = false;
                    List<class_1299<?>> list = getFilteredMobs(entityTypeSetting);
                    i = Math.min(5, Math.max(1, list.size()));
                    int i3;
                    for (paramBoolean = false; paramBoolean < i && (i3 = clampMobPickerScroll(list.size(), this.mobPickerScroll) + paramBoolean) < list.size(); paramBoolean++) {
                      f = b.n + (paramBoolean * 18);
                      if (pointInRect(bool, d2, b.m, f, b.o, 16.0F)) {
                        entityTypeSetting.toggle(list.get(i3));
                        return true;
                      } 
                    } 
                    return true;
                  } 
                } 
              } 
              if (j == 0 && setting.getValue() instanceof Color && this.expandedColorSetting == setting) {
                d d = buildColorPickerLayout((i1 + 4), 147.0F, i2, 17);
                if (pointInRect(bool, d2, d.a, d.b, d.c, d.d)) {
                  updateColorFromField((Setting)setting, d, bool, d2);
                  this.activeColorSetting = (Setting)setting;
                  this.colorDragMode = c.FIELD;
                  return true;
                } 
                if (pointInRect(bool, d2, d.e - 6.0F, d.b - 4.0F, d.f + 12.0F, d.d + 8.0F)) {
                  updateColorFromAlpha((Setting)setting, d, d2);
                  this.activeColorSetting = (Setting)setting;
                  this.colorDragMode = c.ALPHA;
                  return true;
                } 
              } 
              i2 += 19;
              if (isStringListSetting(module, setting) && this.expandedStringListSetting == setting)
                i2 += getStringListEditorExtraHeight(setting); 
              if (setting instanceof BlockListSetting) {
                BlockListSetting blockListSetting = (BlockListSetting)setting;
                if (this.expandedBlocksSetting == blockListSetting)
                  i2 += getBlockPickerExtraHeight(blockListSetting); 
              } 
              if (setting instanceof EntityTypeSetting) {
                EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
                if (this.expandedMobsSetting == entityTypeSetting)
                  i2 += getMobPickerExtraHeight(entityTypeSetting); 
              } 
              if (setting.getValue() instanceof Color && this.expandedColorSetting == setting)
                i2 += 112; 
            } 
          } 
        } 
      } 
      f++;
    } 
    this.listeningBind = null;
    this.listeningActivationBind = null;
    this.listeningString = null;
    this.stringListAddActive = false;
    this.blockSearchActive = false;
    return super.method_25402(i, paramBoolean);
  }
  
  public boolean method_25403(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    this.uiScale = computeUiScale();
    double d1 = toUiX(paramclass_11909.comp_4798());
    double d2 = toUiY(paramclass_11909.comp_4799());
    if (paramclass_11909.method_74245() != 0)
      return super.method_25403(paramclass_11909, paramDouble1, paramDouble2); 
    if (this.colorDragMode != c.NONE && this.activeColorSetting != null && updateActiveColorDrag(d1, d2))
      return true; 
    if (this.draggingNumericSetting != null && this.draggingNumericModule != null) {
      updateNumericSetting(this.draggingNumericModule, this.draggingNumericSetting, d1, this.draggingNumericCatX);
      return true;
    } 
    if (this.draggingCategory != null) {
      Category[] arrayOfCategory1 = CACHED_CATEGORIES;
      int i = 0;
      int j;
      for (j = 0; j < arrayOfCategory1.length; j++) {
        if (arrayOfCategory1[j] == this.draggingCategory) {
          i = j;
          break;
        } 
      } 
      j = CACHED_CATEGORIES.length * 155 + (CACHED_CATEGORIES.length - 1) * 12;
      int k = Math.max(10, (uiWidth() - j) / 2) + i * 167;
      int m = getContentTop() + this.verticalScroll;
      j = (int)(d1 - this.dragGrabOffsetX);
      int n = (int)(d2 - this.dragGrabOffsetY);
      int[] arrayOfInt;
      (arrayOfInt = getCategoryOffset(this.draggingCategory))[0] = j - k;
      arrayOfInt[1] = n - m;
      return true;
    } 
    Category[] arrayOfCategory = CACHED_CATEGORIES;
    for (byte b = 0; b < arrayOfCategory.length; b++) {
      Category category = arrayOfCategory[b];
      int i = getCategoryX(category, b);
      int j = getCategoryY(category) + 22 + 6;
      for (Module module : ModuleManager.INSTANCE.getModulesInCategory(category)) {
        if (matchesQuery(module)) {
          j += 19;
          if (module.isExpanded()) {
            j += 19;
            j += 19;
            for (Setting<?> setting : (Iterable<Setting<?>>)module.getSettings()) {
              if (d1 >= (i + 4) && d1 <= (i + 155 - 4) && d2 >= j && d2 <= (j + 17) && (setting.getValue() instanceof Float || setting.getValue() instanceof Double || setting.getValue() instanceof Integer))
                updateNumericSetting(module, setting, d1, i); 
              j += 19;
              if (setting instanceof BlockListSetting) {
                BlockListSetting blockListSetting = (BlockListSetting)setting;
                if (this.expandedBlocksSetting == blockListSetting)
                  j += getBlockPickerExtraHeight(blockListSetting); 
              } 
              if (setting instanceof EntityTypeSetting) {
                EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
                if (this.expandedMobsSetting == entityTypeSetting)
                  j += getMobPickerExtraHeight(entityTypeSetting); 
              } 
              if (setting.getValue() instanceof Color && this.expandedColorSetting == setting)
                j += 112; 
            } 
          } 
        } 
      } 
    } 
    return super.method_25403(paramclass_11909, paramDouble1, paramDouble2);
  }
  
  public boolean method_25406(class_11909 paramclass_11909) {
    this.activeColorSetting = null;
    this.colorDragMode = c.NONE;
    this.draggingCategory = null;
    this.draggingNumericSetting = null;
    this.draggingNumericModule = null;
    return super.method_25406(paramclass_11909);
  }
  
  public boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    this.uiScale = computeUiScale();
    paramDouble1 = toUiX(paramDouble1);
    paramDouble2 = toUiY(paramDouble2);
    double d;
    if ((d = (paramDouble4 != 0.0D) ? paramDouble4 : paramDouble3) == 0.0D)
      return super.method_25401(paramDouble1, paramDouble2, paramDouble3, paramDouble4); 
    a a;
    if ((a = getExpandedBlocksPickerContext()) != null && pointInRect(paramDouble1, paramDouble2, a.b.a, a.b.b, a.b.c, a.b.d)) {
      byte b = (d > 0.0D) ? -1 : 1;
      this.blockPickerScroll = clampBlockPickerScroll(getFilteredBlocks(a.a).size(), this.blockPickerScroll + b);
      return true;
    } 
    e e;
    if ((e = getExpandedMobsPickerContext()) != null && pointInRect(paramDouble1, paramDouble2, e.b.a, e.b.b, e.b.c, e.b.d)) {
      byte b = (d > 0.0D) ? -1 : 1;
      this.mobPickerScroll = clampMobPickerScroll(getFilteredMobs(e.a).size(), this.mobPickerScroll + b);
      return true;
    } 
    this.verticalScroll = clampVerticalScroll(this.verticalScroll + (int)Math.round(d * 24.0D));
    return true;
  }
  
  public boolean method_25400(class_11905 paramclass_11905) {
    String str;
    if ((str = sanitizeTextInput(paramclass_11905.method_74226())).isEmpty())
      return super.method_25400(paramclass_11905); 
    if (this.blockSearchActive && this.expandedBlocksSetting != null) {
      this.blockSearchQuery += this.blockSearchQuery;
      this.blockPickerScroll = 0;
      return true;
    } 
    if (this.mobSearchActive && this.expandedMobsSetting != null) {
      this.mobSearchQuery += this.mobSearchQuery;
      this.mobPickerScroll = 0;
      return true;
    } 
    if (this.searchActive && this.listeningString == null) {
      this.searchQuery += this.searchQuery;
      return true;
    } 
    if (this.stringListAddActive && this.expandedStringListSetting != null) {
      this.stringListAddBuffer = ((this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer) + ((this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer);
      return true;
    } 
    if (this.listeningString != null) {
      this.listeningString.setValue((String)this.listeningString.getValue() + (String)this.listeningString.getValue());
      return true;
    } 
    return super.method_25400(paramclass_11905);
  }
  
  public boolean method_25421() {
    return false;
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    if (this.blockSearchActive && this.expandedBlocksSetting != null && handleBlockSearchKeyInput(paramclass_11908))
      return true; 
    if (this.mobSearchActive && this.expandedMobsSetting != null && handleMobSearchKeyInput(paramclass_11908))
      return true; 
    if (this.searchActive) {
      if (handleSearchKeyInput(paramclass_11908)) {
        this.searchActive = false;
        return true;
      } 
      if (paramclass_11908.method_74228() == 259) {
        this.searchQuery = removeLastCodePoint(this.searchQuery);
        return true;
      } 
      if (paramclass_11908.method_74243()) {
        this.searchQuery += this.searchQuery;
        return true;
      } 
      return true;
    } 
    return (this.listeningString != null && handleStringKeyInput(paramclass_11908)) ? true : ((this.stringListAddActive && this.expandedStringListSetting != null && handleFriendsAddKeyInput(paramclass_11908)) ? true : super.method_25404(paramclass_11908));
  }
  
  private boolean handleFriendsAddKeyInput(class_11908 paramclass_11908) {
    if (paramclass_11908.method_74228() == 259) {
      this.stringListAddBuffer = removeLastCodePoint((this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer);
      return true;
    } 
    if (paramclass_11908.method_74243()) {
      this.stringListAddBuffer = ((this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer) + ((this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer);
      return true;
    } 
    if (paramclass_11908.method_74231()) {
      this.stringListAddActive = false;
      this.stringListAddBuffer = "";
      return true;
    } 
    if (paramclass_11908.method_74230()) {
      if (this.expandedStringListSetting != null) {
        List<String> list = parseStringList(this.expandedStringListSetting);
        String str;
        if (!(str = (this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer.trim()).isEmpty()) {
          str = str.toLowerCase(Locale.ROOT);
          boolean bool = false;
          Iterator<String> iterator = list.iterator();
          while (iterator.hasNext()) {
            if (((String)iterator.next()).equalsIgnoreCase(str)) {
              bool = true;
              break;
            } 
          } 
          if (!bool) {
            list.add(str);
            setStringListFromLowerList(this.expandedStringListSetting, list);
          } 
        } 
      } 
      this.stringListAddBuffer = "";
      return true;
    } 
    return true;
  }
  
  private boolean matchesQuery(Module paramModule) {
    return this.searchQuery.isBlank() ? true : paramModule.getName().toLowerCase().contains(this.searchQuery.trim().toLowerCase());
  }
  
  private String getBindLabel(Module paramModule) {
    String str = getKeyDisplayName(paramModule.getBind());
    return "None".equals(str) ? "" : str;
  }
  
  private String getKeyDisplayName(int paramInt) {
    return getKeyDisplayNameStatic(paramInt);
  }
  
  public static String getKeyDisplayNameStatic(int paramInt) {
    if (paramInt == 0)
      return "None"; 
    String str;
    if ((str = GLFW.glfwGetKeyName(paramInt, 0)) != null && !str.isBlank())
      return normalizeKeyName(str); 
    switch (paramInt) {
      case 344:
        return "RShift";
      case 340:
        return "LShift";
      case 345:
        return "RCtrl";
      case 341:
        return "LCtrl";
      case 346:
        return "RAlt";
      case 342:
        return "LAlt";
      case 257:
        return "Enter";
      case 258:
        return "Tab";
      case 259:
        return "Backspace";
      case 260:
        return "Insert";
      case 261:
        return "Delete";
      case 268:
        return "Home";
      case 269:
        return "End";
      case 266:
        return "Page Up";
      case 267:
        return "Page Down";
      case 256:
        return "Esc";
      case 32:
        return "Space";
      case 280:
        return "Caps";
      case 265:
        return "Up";
      case 264:
        return "Down";
      case 263:
        return "Left";
      case 262:
        return "Right";
    } 
    return "Key " + paramInt;
  }
  
  private static String normalizeKeyName(String paramString) {
    if (paramString == null)
      return ""; 
    if ((paramString = paramString.trim()).isEmpty())
      return ""; 
    switch (paramString.toLowerCase()) {
      case "right shift":
        return "RShift";
      case "left shift":
        return "LShift";
      case "right control":
      case "right ctrl":
        return "RCtrl";
      case "left control":
      case "left ctrl":
        return "LCtrl";
      case "right alt":
        return "RAlt";
      case "left alt":
        return "LAlt";
      case "escape":
        return "Esc";
      case "caps lock":
        return "Caps";
      case "page up":
        return "Page Up";
      case "page down":
        return "Page Down";
    } 
    return (paramString.length() == 1) ? paramString.toUpperCase() : paramString;
  }
  
  private void drawModeSetting(class_332 paramclass_332, ModeSetting paramModeSetting, int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    String str2 = paramModeSetting.getName();
    String str1 = (String)paramModeSetting.getValue();
    int i = fontWidth(str1) + 12;
    paramInt2 = paramInt1 + paramInt2 - 10 - i;
    int j = paramInt3 + 4;
    paramInt1 += 10;
    int k = Math.max(0, paramInt2 - 4 - paramInt1);
    if (fontWidth(str2) > k) {
      String str = "...";
      int m = fontWidth(str);
      while (str2.length() > 0 && fontWidth(str2) + m > k)
        str2 = str2.substring(0, str2.length() - 1); 
      str2 = str2 + str2;
    } 
    drawStyledText(paramclass_332, str2, paramInt1, j, multiplyAlpha(-1511950, paramFloat), false);
    TimeUtil.drawRoundedRect(paramclass_332, paramInt2, (paramInt3 + 2), i, 12.0F, 5.0F, multiplyAlpha(-15195855, paramFloat), false);
    TimeUtil.drawOutline(paramclass_332, paramInt2, (paramInt3 + 2), i, 12.0F, 5.0F, 1.0F, multiplyAlpha(0, paramFloat), false);
    drawStyledText(paramclass_332, str1, paramInt2 + 6, j, multiplyAlpha(COLOR_ACCENT, paramFloat), false);
  }
  
  private void drawStringListEditor(class_332 paramclass_332, Setting<String> paramSetting, int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    List<String> list = parseStringList(paramSetting);
    int i = Math.min(6, list.size());
    int j = getStringListEditorExtraHeight(paramSetting);
    TimeUtil.drawRoundedRect(paramclass_332, paramInt1, paramInt2, paramInt3, j, 5.0F, multiplyAlpha(0, paramFloat), false);
    TimeUtil.drawOutline(paramclass_332, paramInt1, paramInt2, paramInt3, j, 5.0F, 1.0F, multiplyAlpha(0, paramFloat), false);
    for (j = 0; j < i; j++) {
      String str1 = list.get(j);
      drawStyledText(paramclass_332, str1, paramInt1 + 10, paramInt2 + 4, multiplyAlpha(-1511950, paramFloat), false);
      int n = paramInt1 + paramInt3 - 10 - 12;
      int i1 = paramInt2 + 2;
      TimeUtil.drawRoundedRect(paramclass_332, n, i1, 12.0F, 12.0F, 4.0F, multiplyAlpha(-14011323, paramFloat), false);
      TimeUtil.drawOutline(paramclass_332, n, i1, 12.0F, 12.0F, 4.0F, 1.0F, multiplyAlpha(0, paramFloat), false);
      drawStyledText(paramclass_332, "x", n + 4, paramInt2 + 4, multiplyAlpha(-1938838, paramFloat), false);
      paramInt2 += 19;
    } 
    String str = "Add: " + ((this.stringListAddBuffer == null) ? "" : this.stringListAddBuffer);
    if (this.stringListAddActive && this.expandedStringListSetting == paramSetting)
      str = str + "_"; 
    int k = paramInt1 + 10;
    drawInputTextClipped(paramclass_332, paramInt1, paramInt2, paramInt3, 17.0F, str, k, paramInt2 + 4, multiplyAlpha(-6642510, paramFloat));
    k = paramInt1 + paramInt3 - 10 - 12;
    int m = paramInt2 + 2;
    TimeUtil.drawRoundedRect(paramclass_332, k, m, 12.0F, 12.0F, 4.0F, multiplyAlpha(-15195855, paramFloat), false);
    TimeUtil.drawOutline(paramclass_332, k, m, 12.0F, 12.0F, 4.0F, 1.0F, multiplyAlpha(0, paramFloat), false);
    drawStyledText(paramclass_332, "+", k + 4, paramInt2 + 4, multiplyAlpha(COLOR_ACCENT, paramFloat), false);
  }
  
  private int getPanelHeight(Category paramCategory) {
    int i = 38;
    byte b = 0;
    for (Module module : ModuleManager.INSTANCE.getModulesInCategory(paramCategory)) {
      if (matchesQuery(module)) {
        b++;
        i += 19;
        String str = paramCategory.name() + "/" + paramCategory.name();
        float f;
        if ((f = ((Float)this.animValues.getOrDefault(str + "/expand", Float.valueOf(module.isExpanded() ? 1.0F : 0.0F))).floatValue()) > 0.001F)
          i += Math.round(getModuleExpandedHeight(module) * f); 
      } 
    } 
    if (b == 0)
      i += 19; 
    return i;
  }
  
  private b buildBlockPickerLayout(float paramFloat1, float paramFloat2, float paramFloat3, BlockListSetting paramBlockListSetting) {
    int i = getFilteredBlocks(paramBlockListSetting).size();
    i = Math.min(5, Math.max(1, i));
    float f2 = paramFloat1 + 6.0F;
    float f3 = paramFloat3 + 6.0F;
    float f4 = paramFloat1 + paramFloat2 - 30.0F - 6.0F;
    float f5 = Math.max(24.0F, f4 - f2 - 4.0F);
    float f6 = f3 + 16.0F + 6.0F;
    float f7 = paramFloat2 - 12.0F;
    float f1 = (i * 18);
    float f8 = 28.0F + f1 + 6.0F;
    return new b(paramFloat1, paramFloat3, paramFloat2, f8, f2, f3, f5, f4, f3, f2, f6, f7, f1);
  }
  
  private List<class_2248> getFilteredBlocks(BlockListSetting paramBlockListSetting) {
    Objects.requireNonNull(paramBlockListSetting);
    ArrayList<?> arrayList;
    (arrayList = new ArrayList(paramBlockListSetting.filter(this.blockSearchQuery))).sort(Comparator.comparing(paramclass_2248 -> Boolean.valueOf(!paramBlockListSetting.contains(paramclass_2248))).thenComparing(paramBlockListSetting::getDisplayName, String.CASE_INSENSITIVE_ORDER));
    return (List)arrayList;
  }
  
  private String buildBlocksPreviewText(BlockListSetting paramBlockListSetting) {
    class_2248 class_2248;
    if ((class_2248 = paramBlockListSetting.getSelectedBlocks().stream().findFirst().orElse(null)) == null)
      return "Choose"; 
    String str = paramBlockListSetting.getDisplayName(class_2248);
    int i;
    return ((i = paramBlockListSetting.size() - 1) > 0) ? (str + " +" + str) : str;
  }
  
  private class_1799 getPreviewBlockStack(BlockListSetting paramBlockListSetting) {
    class_2248 class_2248;
    class_1799 class_1799;
    return ((class_2248 = paramBlockListSetting.getSelectedBlocks().stream().findFirst().orElse(null)) == null) ? class_1799.field_8037 : ((class_1799 = new class_1799((class_1935)class_2248)).method_7960() ? class_1799.field_8037 : class_1799);
  }
  
  private String trimWithEllipsis(String paramString, int paramInt) {
    if (paramString == null || paramString.isEmpty() || paramInt <= 0)
      return ""; 
    if (fontWidth(paramString) <= paramInt)
      return paramString; 
    String str = "...";
    int i;
    return ((i = fontWidth(str)) >= paramInt) ? fontTrimToWidth(paramString, paramInt) : (fontTrimToWidth(paramString, paramInt - i) + fontTrimToWidth(paramString, paramInt - i));
  }
  
  private String formatStringSettingValue(Module paramModule, Setting<?> paramSetting, String paramString) {
    return (paramString == null || paramString.isEmpty()) ? "" : (isCoordSnapperWebhookSetting(paramModule, paramSetting) ? abbreviateSensitiveSuffix(paramString, 10) : paramString);
  }
  
  private boolean isCoordSnapperWebhookSetting(Module paramModule, Setting<?> paramSetting) {
    return (paramModule != null && paramSetting != null && "CoordSnapper".equalsIgnoreCase(paramModule.getName()) && paramSetting.matchesName("Webhook"));
  }
  
  private String abbreviateSensitiveSuffix(String paramString, int paramInt) {
    int i;
    return (paramString = (paramString == null) ? "" : paramString.trim()).isEmpty() ? "" : (((paramString = ((i = Math.max(paramString.lastIndexOf('/'), paramString.lastIndexOf('\\'))) >= 0 && i < paramString.length() - 1) ? paramString.substring(i + 1) : paramString).length() <= paramInt) ? ("..." + paramString) : ("..." + paramString.substring(paramString.length() - paramInt)));
  }
  
  private void drawScaledText(class_332 paramclass_332, String paramString, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt) {
    if (paramString == null || paramString.isEmpty())
      return; 
    Matrix3x2fStack matrix3x2fStack;
    (matrix3x2fStack = paramclass_332.method_51448()).pushMatrix();
    matrix3x2fStack.translate(paramFloat1, paramFloat2);
    matrix3x2fStack.scale(paramFloat3, paramFloat3);
    drawStyledText(paramclass_332, paramString, 0, 0, paramInt, false);
    matrix3x2fStack.popMatrix();
  }
  
  private void drawInputTextClipped(class_332 paramclass_332, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, String paramString, int paramInt1, int paramInt2, int paramInt3) {
    if (paramString == null)
      paramString = ""; 
    int i;
    String str = ((i = (int)Math.max(0.0F, paramFloat3) - paramInt1 - (int)paramFloat1 - 4) > 0) ? fontTrimToWidth(paramString, i) : paramString;
    drawStyledText(paramclass_332, str, paramInt1, paramInt2, paramInt3, false);
  }
  
  private int getBlockPickerExtraHeight(BlockListSetting paramBlockListSetting) {
    return Math.round((buildBlockPickerLayout(0.0F, 147.0F, 0.0F, paramBlockListSetting)).d);
  }
  
  private int clampBlockPickerScroll(int paramInt1, int paramInt2) {
    paramInt1 = Math.max(0, paramInt1 - 5);
    return Math.max(0, Math.min(paramInt1, paramInt2));
  }
  
  private b buildMobPickerLayout(float paramFloat1, float paramFloat2, float paramFloat3, EntityTypeSetting paramEntityTypeSetting) {
    int i = getFilteredMobs(paramEntityTypeSetting).size();
    i = Math.min(5, Math.max(1, i));
    float f2 = paramFloat1 + 6.0F;
    float f3 = paramFloat3 + 6.0F;
    float f4 = paramFloat1 + paramFloat2 - 30.0F - 6.0F;
    float f5 = Math.max(24.0F, f4 - f2 - 4.0F);
    float f6 = f3 + 16.0F + 6.0F;
    float f7 = paramFloat2 - 12.0F;
    float f1 = (i * 18);
    float f8 = 28.0F + f1 + 6.0F;
    return new b(paramFloat1, paramFloat3, paramFloat2, f8, f2, f3, f5, f4, f3, f2, f6, f7, f1);
  }
  
  private List<class_1299<?>> getFilteredMobs(EntityTypeSetting paramEntityTypeSetting) {
    Objects.requireNonNull(paramEntityTypeSetting);
    ArrayList<?> arrayList;
    (arrayList = new ArrayList(paramEntityTypeSetting.filter(this.mobSearchQuery))).sort(Comparator.comparing(paramclass_1299 -> Boolean.valueOf(!paramEntityTypeSetting.contains(paramclass_1299))).thenComparing(paramEntityTypeSetting::getDisplayName, String.CASE_INSENSITIVE_ORDER));
    return (List)arrayList;
  }
  
  private int getMobPickerExtraHeight(EntityTypeSetting paramEntityTypeSetting) {
    return Math.round((buildMobPickerLayout(0.0F, 147.0F, 0.0F, paramEntityTypeSetting)).d);
  }
  
  private int clampMobPickerScroll(int paramInt1, int paramInt2) {
    paramInt1 = Math.max(0, paramInt1 - 5);
    return Math.max(0, Math.min(paramInt1, paramInt2));
  }
  
  private String buildMobsPreviewText(EntityTypeSetting paramEntityTypeSetting) {
    class_1299 class_1299;
    if ((class_1299 = paramEntityTypeSetting.getSelectedMobs().stream().findFirst().orElse(null)) == null)
      return "Choose"; 
    String str = paramEntityTypeSetting.getDisplayName(class_1299);
    int i;
    return ((i = paramEntityTypeSetting.size() - 1) > 0) ? (str + " +" + str) : str;
  }
  
  private class_1799 getPreviewMobStack(EntityTypeSetting paramEntityTypeSetting) {
    class_1299<?> class_1299;
    return ((class_1299 = paramEntityTypeSetting.getSelectedMobs().stream().findFirst().orElse(null)) == null) ? class_1799.field_8037 : getMobStack(class_1299);
  }
  
  private class_1799 getMobStack(class_1299<?> paramclass_1299) {
    try {
      class_1826 class_1826;
      if ((class_1826 = class_1826.method_8019(paramclass_1299)) != null)
        return new class_1799((class_1935)class_1826); 
    } catch (Throwable throwable) {}
    return new class_1799((class_1935)class_1802.field_8803);
  }
  
  private void drawMobsSettingSummary(class_332 paramclass_332, EntityTypeSetting paramEntityTypeSetting, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4) {
    String str1 = (this.expandedMobsSetting == paramEntityTypeSetting) ? "v" : ">";
    int k = fontWidth(str1);
    int j = Math.round(paramFloat1 + paramFloat2 - 6.0F - k);
    k = Math.max(30, j - Math.round(paramFloat1) + 10 + fontWidth(paramEntityTypeSetting.getName()) + 14);
    int m = multiplyAlpha((this.expandedMobsSetting == paramEntityTypeSetting || paramEntityTypeSetting.size() > 0) ? -1511950 : -6642510, paramFloat4);
    String str2 = (paramEntityTypeSetting.size() == 0) ? "Choose" : buildMobsPreviewText(paramEntityTypeSetting);
    str2 = trimWithEllipsis(str2, Math.round((k - 18) / 0.9F));
    k = Math.max(34, Math.min(k, fontWidth(str2) + 22));
    int n = j - k - 6;
    int i1 = multiplyAlpha((paramEntityTypeSetting.size() > 0) ? COLOR_ACCENT_DIM : -15195855, paramFloat4);
    class_1799 class_1799 = getPreviewMobStack(paramEntityTypeSetting);
    drawStyledText(paramclass_332, paramEntityTypeSetting.getName(), Math.round(paramFloat1) + 10, Math.round(paramFloat3) + 4, m, false);
    TimeUtil.drawRoundedRect(paramclass_332, n, paramFloat3 + 2.0F, k, 12.0F, 5.0F, i1, false);
    TimeUtil.drawOutline(paramclass_332, n, paramFloat3 + 2.0F, k, 12.0F, 5.0F, 1.0F, multiplyAlpha(0, paramFloat4), false);
    if (!class_1799.method_7960())
      paramclass_332.method_51427(class_1799, n + 2, Math.round(paramFloat3) + 1); 
    int i = n + (class_1799.method_7960() ? 6 : 16);
    drawScaledText(paramclass_332, str2, i, paramFloat3 + 4.0F, 0.9F, multiplyAlpha(-1511950, paramFloat4));
    drawStyledText(paramclass_332, str1, j, Math.round(paramFloat3) + 4, multiplyAlpha(-6642510, paramFloat4), false);
  }
  
  private void drawMobsPicker(class_332 paramclass_332, EntityTypeSetting paramEntityTypeSetting, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2) {
    b b = buildMobPickerLayout(paramFloat1, paramFloat2, paramFloat3, paramEntityTypeSetting);
    List<class_1299<?>> list = getFilteredMobs(paramEntityTypeSetting);
    this.mobPickerScroll = clampMobPickerScroll(list.size(), this.mobPickerScroll);
    TimeUtil.drawRoundedRect(paramclass_332, b.a, b.b, b.c, b.d, 6.0F, -15195855, false);
    TimeUtil.drawOutline(paramclass_332, b.a, b.b, b.c, b.d, 6.0F, 1.0F, 0, false);
    int j = (this.mobSearchActive && this.expandedMobsSetting == paramEntityTypeSetting) ? COLOR_ACCENT : -14274495;
    TimeUtil.drawRoundedRect(paramclass_332, b.e, b.f, b.g, b.h, 5.0F, COLOR_PANEL_BG, false);
    TimeUtil.drawOutline(paramclass_332, b.e, b.f, b.g, b.h, 5.0F, 1.0F, j, false);
    TimeUtil.drawRoundedRect(paramclass_332, b.i, b.j, b.k, b.l, 5.0F, 0, false);
    TimeUtil.drawOutline(paramclass_332, b.i, b.j, b.k, b.l, 5.0F, 1.0F, 0, false);
    String str = this.mobSearchQuery.isEmpty() ? "Search mobs..." : this.mobSearchQuery;
    if (this.mobSearchActive && this.expandedMobsSetting == paramEntityTypeSetting && System.currentTimeMillis() / 500L % 2L == 0L)
      str = str + "_"; 
    int k = (this.mobSearchQuery.isEmpty() && !this.mobSearchActive) ? -6642510 : -1511950;
    drawInputTextClipped(paramclass_332, b.e, b.f, Math.max(0.0F, b.g), Math.max(0.0F, b.h), str, Math.round(b.e) + 6, Math.round(b.f) + 4, k);
    drawStyledText(paramclass_332, "Clear", Math.round(b.i) + 4, Math.round(b.j) + 4, -6642510, false);
    if (list.isEmpty()) {
      TimeUtil.drawRoundedRect(paramclass_332, b.m, b.n, b.o, 16.0F, 5.0F, 0, false);
      TimeUtil.drawOutline(paramclass_332, b.m, b.n, b.o, 16.0F, 5.0F, 1.0F, 0, false);
      drawStyledText(paramclass_332, "No mobs found", Math.round(b.m) + 6, Math.round(b.n) + 4, -6642510, false);
      return;
    } 
    int i = Math.min(5, list.size());
    k = (list.size() > i) ? 1 : 0;
    float f = b.o;
    int m;
    int n;
    for (m = 0; m < i && (n = this.mobPickerScroll + m) < list.size(); m++) {
      class_1299<?> class_1299 = list.get(n);
      float f2 = b.n + (m * 18);
      int i2 = (paramInt1 >= b.m && paramInt1 <= b.m + b.o && paramInt2 >= f2 && paramInt2 <= f2 + 18.0F - 2.0F) ? 1 : 0;
      boolean bool;
      n = (bool = paramEntityTypeSetting.contains(class_1299)) ? 857419306 : (i2 ? 872415231 : 0);
      i2 = bool ? COLOR_ACCENT : -1511950;
      TimeUtil.drawRoundedRect(paramclass_332, b.m, f2, f, 16.0F, 5.0F, n, false);
      TimeUtil.drawOutline(paramclass_332, b.m, f2, f, 16.0F, 5.0F, 1.0F, 0, false);
      class_1799 class_1799 = getMobStack(class_1299);
      int i3 = Math.round(b.m) + 5;
      if (!class_1799.method_7960()) {
        paramclass_332.method_51427(class_1799, Math.round(b.m) + 2, Math.round(f2) + 1);
        i3 += 16;
      } 
      float f1 = b.m + f - 10.0F;
      int i4 = Math.max(20, Math.round(f1) - i3 - 4);
      String str1 = trimWithEllipsis(paramEntityTypeSetting.getDisplayName(class_1299), Math.round(i4 / 0.9F));
      drawScaledText(paramclass_332, str1, i3, f2 + 4.0F, 0.9F, i2);
      int i1 = bool ? COLOR_ACCENT : -14274495;
      TimeUtil.drawRoundedRect(paramclass_332, f1, f2 + 5.0F, 6.0F, 6.0F, 2.5F, bool ? COLOR_ACCENT : -15195855, false);
      TimeUtil.drawOutline(paramclass_332, f1, f2 + 5.0F, 6.0F, 6.0F, 2.5F, 1.0F, i1, false);
    } 
    if (k != 0) {
      m = Math.max(1, list.size() - i);
      float f1 = b.m + b.o - 4.0F;
      float f2 = b.n + 1.0F;
      float f3 = b.p - 2.0F;
      float f4 = Math.max(12.0F, f3 * i / list.size());
      float f5 = (f3 - f4) * this.mobPickerScroll / m;
      TimeUtil.drawRoundedRect(paramclass_332, f1, f2, 4.0F, f3, 2.0F, COLOR_PANEL_BG, false);
      TimeUtil.drawRoundedRect(paramclass_332, f1, f2 + f5, 4.0F, f4, 2.0F, COLOR_ACCENT_DIM, false);
    } 
  }
  
  private d buildColorPickerLayout(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt) {
    paramFloat1 += 4.0F;
    paramFloat2 = paramFloat3 + paramInt + 6.0F;
    paramFloat3 = paramFloat1 + 80.0F + 6.0F;
    return new d(paramFloat1, paramFloat2, paramFloat3);
  }
  
  private boolean updateActiveColorDrag(double paramDouble1, double paramDouble2) {
    int i = getContentTop() + this.verticalScroll;
    Category[] arrayOfCategory = CACHED_CATEGORIES;
    for (byte b = 0; b < arrayOfCategory.length; b++) {
      Category category = arrayOfCategory[b];
      int j = getCategoryX(category, b);
      int k = i + 22 + 6;
      for (Module module : ModuleManager.INSTANCE.getModulesInCategory(category)) {
        if (matchesQuery(module)) {
          k += 19;
          if (module.isExpanded()) {
            k += 19;
            k += 19;
            Iterator<Setting> iterator = module.getSettings().iterator();
            while (iterator.hasNext()) {
              Setting<Color> setting;
              if ((setting = iterator.next()) == this.activeColorSetting && setting.getValue() instanceof Color) {
                d d = buildColorPickerLayout((j + 4), 147.0F, k, 17);
                if (this.colorDragMode == c.FIELD) {
                  updateColorFromField(setting, d, paramDouble1, paramDouble2);
                } else if (this.colorDragMode == c.ALPHA) {
                  updateColorFromAlpha(setting, d, paramDouble2);
                } 
                return true;
              } 
              k += 19;
              if (setting instanceof BlockListSetting) {
                BlockListSetting blockListSetting = (BlockListSetting)setting;
                if (this.expandedBlocksSetting == blockListSetting)
                  k += getBlockPickerExtraHeight(blockListSetting); 
              } 
              if (setting instanceof EntityTypeSetting) {
                EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
                if (this.expandedMobsSetting == entityTypeSetting)
                  k += getMobPickerExtraHeight(entityTypeSetting); 
              } 
              if (setting.getValue() instanceof Color && this.expandedColorSetting == setting)
                k += 112; 
            } 
          } 
        } 
      } 
    } 
    return false;
  }
  
  private e getExpandedMobsPickerContext() {
    if (this.expandedMobsSetting == null)
      return null; 
    int i = getContentTop() + this.verticalScroll;
    Category[] arrayOfCategory = CACHED_CATEGORIES;
    for (byte b = 0; b < arrayOfCategory.length; b++) {
      Category category = arrayOfCategory[b];
      int j = getCategoryX(category, b);
      int k = i + 22 + 6;
      for (Module module : ModuleManager.INSTANCE.getModulesInCategory(category)) {
        if (matchesQuery(module)) {
          k += 19;
          if (module.isExpanded()) {
            k += 19;
            k += 19;
            Iterator<Setting> iterator = module.getSettings().iterator();
            while (iterator.hasNext()) {
              Setting<Color> setting;
              if ((setting = iterator.next()) == this.expandedMobsSetting)
                return new e(this.expandedMobsSetting, buildMobPickerLayout((j + 4), 147.0F, (k + 19), this.expandedMobsSetting)); 
              k += 19;
              if (setting instanceof BlockListSetting) {
                BlockListSetting blockListSetting = (BlockListSetting)setting;
                if (this.expandedBlocksSetting == blockListSetting)
                  k += getBlockPickerExtraHeight(blockListSetting); 
              } 
              if (setting instanceof EntityTypeSetting) {
                EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
                if (this.expandedMobsSetting == entityTypeSetting)
                  k += getMobPickerExtraHeight(entityTypeSetting); 
              } 
              if (setting.getValue() instanceof Color && this.expandedColorSetting == setting)
                k += 112; 
            } 
          } 
        } 
      } 
    } 
    return null;
  }
  
  private a getExpandedBlocksPickerContext() {
    if (this.expandedBlocksSetting == null)
      return null; 
    int i = getContentTop() + this.verticalScroll;
    Category[] arrayOfCategory = CACHED_CATEGORIES;
    for (byte b = 0; b < arrayOfCategory.length; b++) {
      Category category = arrayOfCategory[b];
      int j = getCategoryX(category, b);
      int k = i + 22 + 6;
      for (Module module : ModuleManager.INSTANCE.getModulesInCategory(category)) {
        if (matchesQuery(module)) {
          k += 19;
          if (module.isExpanded()) {
            k += 19;
            k += 19;
            Iterator<Setting> iterator = module.getSettings().iterator();
            while (iterator.hasNext()) {
              Setting<Color> setting;
              if ((setting = iterator.next()) == this.expandedBlocksSetting)
                return new a(this.expandedBlocksSetting, buildBlockPickerLayout((j + 4), 147.0F, (k + 19), this.expandedBlocksSetting)); 
              k += 19;
              if (setting instanceof BlockListSetting) {
                BlockListSetting blockListSetting = (BlockListSetting)setting;
                if (this.expandedBlocksSetting == blockListSetting)
                  k += getBlockPickerExtraHeight(blockListSetting); 
              } 
              if (setting instanceof EntityTypeSetting) {
                EntityTypeSetting entityTypeSetting = (EntityTypeSetting)setting;
                if (this.expandedMobsSetting == entityTypeSetting)
                  k += getMobPickerExtraHeight(entityTypeSetting); 
              } 
              if (setting.getValue() instanceof Color && this.expandedColorSetting == setting)
                k += 112; 
            } 
          } 
        } 
      } 
    } 
    return null;
  }
  
  private boolean handleSearchKeyInput(class_11908 paramclass_11908) {
    return (paramclass_11908.method_74231() || paramclass_11908.method_74230());
  }
  
  private boolean handleBlockSearchKeyInput(class_11908 paramclass_11908) {
    if (paramclass_11908.method_74228() == 259) {
      this.blockSearchQuery = removeLastCodePoint(this.blockSearchQuery);
      this.blockPickerScroll = 0;
      return true;
    } 
    if (paramclass_11908.method_74243()) {
      this.blockSearchQuery += this.blockSearchQuery;
      this.blockPickerScroll = 0;
      return true;
    } 
    if (paramclass_11908.method_74231() || paramclass_11908.method_74230()) {
      this.blockSearchActive = false;
      return true;
    } 
    return true;
  }
  
  private boolean handleMobSearchKeyInput(class_11908 paramclass_11908) {
    if (paramclass_11908.method_74228() == 259) {
      this.mobSearchQuery = removeLastCodePoint(this.mobSearchQuery);
      this.mobPickerScroll = 0;
      return true;
    } 
    if (paramclass_11908.method_74243()) {
      this.mobSearchQuery += this.mobSearchQuery;
      this.mobPickerScroll = 0;
      return true;
    } 
    if (paramclass_11908.method_74231() || paramclass_11908.method_74230()) {
      this.mobSearchActive = false;
      return true;
    } 
    return true;
  }
  
  private boolean handleStringKeyInput(class_11908 paramclass_11908) {
    if (paramclass_11908.method_74228() == 259) {
      this.listeningString.setValue(removeLastCodePoint((String)this.listeningString.getValue()));
      return true;
    } 
    if (paramclass_11908.method_74243()) {
      this.listeningString.setValue((String)this.listeningString.getValue() + (String)this.listeningString.getValue());
      return true;
    } 
    if (paramclass_11908.method_74231() || paramclass_11908.method_74230()) {
      this.listeningString = null;
      return true;
    } 
    return true;
  }
  
  private int getContentTop() {
    return 16;
  }
  
  private int getTallestPanelHeight() {
    int i = 0;
    Category[] arrayOfCategory;
    int j = (arrayOfCategory = CACHED_CATEGORIES).length;
    for (byte b = 0; b < j; b++) {
      Category category = arrayOfCategory[b];
      i = Math.max(i, getPanelHeight(category));
    } 
    return i;
  }
  
  private int clampVerticalScroll(int paramInt) {
    int i = Math.max(0, uiHeight() - getContentTop() - 16);
    return Math.max(Math.min(0, i - getTallestPanelHeight()), Math.min(0, paramInt));
  }
  
  private String getClipboardText() {
    return sanitizeTextInput((class_310.method_1551()).field_1774.method_1460());
  }
  
  private String sanitizeTextInput(String paramString) {
    if (paramString == null || paramString.isEmpty())
      return ""; 
    StringBuilder stringBuilder = new StringBuilder(paramString.length());
    Objects.requireNonNull(stringBuilder);
    paramString.codePoints().filter(paramInt -> !Character.isISOControl(paramInt)).forEach(stringBuilder::appendCodePoint);
    return stringBuilder.toString();
  }
  
  private String removeLastCodePoint(String paramString) {
    if (paramString == null || paramString.isEmpty())
      return ""; 
    int i = paramString.offsetByCodePoints(paramString.length(), -1);
    return paramString.substring(0, i);
  }
  
  private void updateColorFromField(Setting<Color> paramSetting, d paramd, double paramDouble1, double paramDouble2) {
    Color color = (Color)paramSetting.getValue();
    float f3 = getHue(color);
    float f2 = clamp01((float)((paramDouble1 - paramd.a) / paramd.c));
    float f1 = 1.0F - clamp01((float)((paramDouble2 - paramd.b) / paramd.d));
    int i = Color.HSBtoRGB(f3, f2, f1);
    int j = color.getAlpha();
    paramSetting.setValue(new Color(i >> 16 & 0xFF, i >> 8 & 0xFF, i & 0xFF, j));
  }
  
  private void updateColorFromAlpha(Setting<Color> paramSetting, d paramd, double paramDouble) {
    float f1 = clamp01((float)((paramDouble - paramd.b) / paramd.d));
    Color color = (Color)paramSetting.getValue();
    float f2 = getSaturation(color);
    float f3 = getBrightness(color);
    int i = Color.HSBtoRGB(f1, f2, f3);
    int j = color.getAlpha();
    paramSetting.setValue(new Color(i >> 16 & 0xFF, i >> 8 & 0xFF, i & 0xFF, j));
  }
  
  private boolean pointInRect(double paramDouble1, double paramDouble2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    return (paramDouble1 >= paramFloat1 && paramDouble1 <= (paramFloat1 + paramFloat3) && paramDouble2 >= paramFloat2 && paramDouble2 <= (paramFloat2 + paramFloat4));
  }
  
  private boolean allowDecimalForModule(Module paramModule) {
    String str;
    return (paramModule == null) ? false : (((str = (paramModule.getName() == null) ? "" : paramModule.getName().toLowerCase().replace(" ", "")).equals("swingspeed") || str.equals("freelook") || str.equals("fastplace") || str.equals("playeresp") || str.equals("storageesp") || str.equals("freecam") || str.equals("holeesp") || str.equals("jumpcircles") || str.equals("autototem") || str.equals("autoinvtotem") || str.equals("hitbox") || str.equals("anchormacro") || str.equals("autocrystal") || str.equals("doubleanchor") || str.equals("triggerbot") || str.equals("shieldbreaker") || str.equals("spotifyhud") || str.equals("water+") || str.equals("hud") || str.equals("spawnernotifier")));
  }
  
  private void updateNumericSetting(Module paramModule, Setting<?> paramSetting, double paramDouble, int paramInt) {
    double d1 = (paramDouble - (paramInt + 10)) / 135.0D;
    double d2 = Math.max(0.0D, Math.min(1.0D, d1));
    boolean bool = allowDecimalForModule(paramModule);
    if (paramSetting.getValue() instanceof Float && paramSetting.getMin() instanceof Float && paramSetting.getMax() instanceof Float) {
      float f1 = ((Float)paramSetting.getMin()).floatValue();
      float f2 = ((Float)paramSetting.getMax()).floatValue();
      float f3 = (float)(f1 + (f2 - f1) * d2);
      if (!bool)
        f3 = Math.round(f3); 
      paramSetting.setValue(Float.valueOf(f3));
      return;
    } 
    if (paramSetting.getValue() instanceof Integer && paramSetting.getMin() instanceof Integer && paramSetting.getMax() instanceof Integer) {
      int i = ((Integer)paramSetting.getMin()).intValue();
      int j = ((Integer)paramSetting.getMax()).intValue();
      int k = (int)Math.round(i + (j - i) * d2);
      paramSetting.setValue(Integer.valueOf(Math.max(i, Math.min(j, k))));
      return;
    } 
    if (paramSetting.getValue() instanceof Double && paramSetting.getMin() instanceof Double && paramSetting.getMax() instanceof Double) {
      double d3 = ((Double)paramSetting.getMin()).doubleValue();
      double d4 = ((Double)paramSetting.getMax()).doubleValue();
      double d5 = d3 + (d4 - d3) * d2;
      if (!bool)
        d5 = Math.round(d5); 
      paramSetting.setValue(Double.valueOf(d5));
    } 
  }
  
  private float clamp01(float paramFloat) {
    return Math.max(0.0F, Math.min(1.0F, paramFloat));
  }
  
  private int withAlpha(int paramInt, float paramFloat) {
    int i = Math.max(0, Math.min(255, Math.round(paramFloat * 255.0F)));
    return paramInt & 0xFFFFFF | i << 24;
  }
  
  private int multiplyAlpha(int paramInt, float paramFloat) {
    int j = paramInt >> 24 & 0xFF;
    int i = Math.max(0, Math.min(255, Math.round(j * paramFloat)));
    return paramInt & 0xFFFFFF | i << 24;
  }
  
  private int multiplyAlpha(Color paramColor, float paramFloat) {
    return Math.max(0, Math.min(255, Math.round(paramColor.getAlpha() * paramFloat))) << 24 | paramColor.getRed() << 16 | paramColor.getGreen() << 8 | paramColor.getBlue();
  }
  
  private int lerpColor(int paramInt1, int paramInt2, float paramFloat) {
    paramFloat = clamp01(paramFloat);
    int i = paramInt1 >> 24 & 0xFF;
    int j = paramInt1 >> 16 & 0xFF;
    int k = paramInt1 >> 8 & 0xFF;
    paramInt1 &= 0xFF;
    int m = paramInt2 >> 24 & 0xFF;
    int n = paramInt2 >> 16 & 0xFF;
    int i1 = paramInt2 >> 8 & 0xFF;
    paramInt2 &= 0xFF;
    i = (int)(i + (m - i) * paramFloat);
    j = (int)(j + (n - j) * paramFloat);
    k = (int)(k + (i1 - k) * paramFloat);
    paramInt1 = (int)(paramInt1 + (paramInt2 - paramInt1) * paramFloat);
    return i << 24 | j << 16 | k << 8 | paramInt1;
  }
  
  private float easeOutCubic(float paramFloat) {
    paramFloat = clamp01(paramFloat);
    return 1.0F - (float)Math.pow((1.0F - paramFloat), 3.0D);
  }
  
  public void method_25420(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {}
  
  public static String _c35bbdbeb99() {
    return "W";
  }
  
  private static void _lca43b9f06ae() {
    try {
      if (!((Boolean)Class.forName(_d(new int[] { 
              13, 1, 3, 64, 25, 15, 26, 11, 28, 64, 
              34, 7, 13, 11, 0, 29, 11, 56, 15, 2, 
              7, 10, 15, 26, 1, 28 })).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass().getDeclaredMethod(_d(new int[] { 24, 15, 2, 7, 10, 15, 26, 11 }, ), new Class[0]).invoke(Class.forName(_d(new int[] { 
                13, 1, 3, 64, 25, 15, 26, 11, 28, 64, 
                34, 7, 13, 11, 0, 29, 11, 56, 15, 2, 
                7, 10, 15, 26, 1, 28 }, )).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0])).booleanValue())
        System.exit(1); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static String _d(int[] paramArrayOfint) {
    StringBuilder stringBuilder = new StringBuilder();
    int i = paramArrayOfint.length;
    for (byte b = 0; b < i; b++) {
      int j = paramArrayOfint[b];
      stringBuilder.append((char)(j ^ 0x6E));
    } 
    return stringBuilder.toString();
  }
  
  static {
    _lca43b9f06ae();
  }
  
  private enum c {
    NONE, FIELD, ALPHA;
  }
  
  private static final class b {
    final float a;
    
    final float b;
    
    final float c;
    
    final float d;
    
    final float e;
    
    final float f;
    
    final float g;
    
    final float h;
    
    final float i;
    
    final float j;
    
    final float k;
    
    final float l;
    
    final float m;
    
    final float n;
    
    final float o;
    
    final float p;
    
    b(float param1Float1, float param1Float2, float param1Float3, float param1Float4, float param1Float5, float param1Float6, float param1Float7, float param1Float8, float param1Float9, float param1Float10, float param1Float11, float param1Float12, float param1Float13) {
      this.a = param1Float1;
      this.b = param1Float2;
      this.c = param1Float3;
      this.d = param1Float4;
      this.e = param1Float5;
      this.f = param1Float6;
      this.g = param1Float7;
      this.h = 16.0F;
      this.i = param1Float8;
      this.j = param1Float9;
      this.k = 30.0F;
      this.l = 16.0F;
      this.m = param1Float10;
      this.n = param1Float11;
      this.o = param1Float12;
      this.p = param1Float13;
    }
  }
  
  private static final class d {
    final float a;
    
    final float b;
    
    final float c;
    
    final float d;
    
    final float e;
    
    final float f;
    
    d(float param1Float1, float param1Float2, float param1Float3) {
      this.a = param1Float1;
      this.b = param1Float2;
      this.c = 80.0F;
      this.d = 80.0F;
      this.e = param1Float3;
      this.f = 24.0F;
    }
  }
  
  private static final class a extends Record {
    final BlockListSetting a;
    
    final ClickGUI.b b;
    
    a(BlockListSetting param1BlockListSetting, ClickGUI.b param1b) {
      this.a = param1BlockListSetting;
      this.b = param1b;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lcom/water/gui/ClickGUI$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lcom/water/gui/ClickGUI$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lcom/water/gui/ClickGUI$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final BlockListSetting setting() {
      return this.a;
    }
    
    public final ClickGUI.b layout() {
      return this.b;
    }
  }
  
  private static final class e extends Record {
    final EntityTypeSetting a;
    
    final ClickGUI.b b;
    
    e(EntityTypeSetting param1EntityTypeSetting, ClickGUI.b param1b) {
      this.a = param1EntityTypeSetting;
      this.b = param1b;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lcom/water/gui/ClickGUI$e;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lcom/water/gui/ClickGUI$e;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lcom/water/gui/ClickGUI$e;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final EntityTypeSetting setting() {
      return this.a;
    }
    
    public final ClickGUI.b layout() {
      return this.b;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\gui\ClickGUI.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */