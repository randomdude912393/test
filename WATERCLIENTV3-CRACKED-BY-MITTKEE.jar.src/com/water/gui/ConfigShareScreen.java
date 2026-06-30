package com.water.gui;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import water.client.InventoryManager;
import water.client.Module;
import water.client.ModuleManager;
import water.client.util.FontCache;
import water.client.util.TimeUtil;

public class ConfigShareScreen extends class_437 {
  private static final int W = 340;
  
  private static final int H = 380;
  
  private static final int PAD = 14;
  
  private static final int ROW_H = 42;
  
  private static final int ROWS = 4;
  
  private static final int MAX_CFG = 5;
  
  private static final float R = 16.0F;
  
  private static final float RR = 10.0F;
  
  private static final int BG = -15855080;
  
  private static final int SURFACE = -15459806;
  
  private static final int SURFACE2 = -15064528;
  
  private static final int BORDER = -14471362;
  
  private static final int ACCENT = -11886849;
  
  private static final int ACCENT2 = -14326805;
  
  private static final int TEXT = -1117441;
  
  private static final int TEXT2 = -7824982;
  
  private static final int TEXT3 = -12298906;
  
  private static final int GREEN = -14498466;
  
  private static final int GREEN_BG = -15914984;
  
  private static final int RED = -1096636;
  
  private static final int RED_BG = -13824498;
  
  private static final int AMBER = -680437;
  
  private static final int AMBER_BG = -13821184;
  
  private static final int SEL_BG = -14799547;
  
  private static final int SEL_BD = -12881964;
  
  private a tab = a.CONFIGS;
  
  private final List<String> configs = new ArrayList<>();
  
  private int sel = 0;
  
  private int scroll = 0;
  
  private boolean newOpen = false;
  
  private boolean importOpen = false;
  
  private String newName = "";
  
  private String importCode = "";
  
  private String status = "";
  
  private int statusCol = -7824982;
  
  private long statusAt = 0L;
  
  private int px;
  
  private int py;
  
  private void t(class_332 paramclass_332, String paramString, int paramInt1, int paramInt2, int paramInt3) {
    FontCache.INSTANCE.drawString(paramclass_332, paramString, paramInt1, paramInt2, paramInt3);
  }
  
  private void tc(class_332 paramclass_332, String paramString, int paramInt1, int paramInt2, int paramInt3) {
    int i = FontCache.INSTANCE.getWidth(paramString);
    FontCache.INSTANCE.drawString(paramclass_332, paramString, (paramInt1 - i / 2), paramInt2, paramInt3);
  }
  
  private int fw(String paramString) {
    return FontCache.INSTANCE.getWidth(paramString);
  }
  
  public ConfigShareScreen() {
    super((class_2561)class_2561.method_43470("Water Configs"));
  }
  
  protected void method_25426() {
    this.px = (this.field_22789 - 340) / 2;
    this.py = (this.field_22790 - 380) / 2;
    refreshConfigs();
  }
  
  public void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    FontCache.clearClip();
    TimeUtil.drawRoundedRect(paramclass_332, this.px, this.py, 340.0F, 380.0F, 16.0F, -15855080, false);
    TimeUtil.drawOutline(paramclass_332, this.px, this.py, 340.0F, 380.0F, 16.0F, 1.0F, -14471362, false);
    renderHeader(paramclass_332, paramInt1, paramInt2);
    renderTabs(paramclass_332, paramInt1, paramInt2);
    if (this.tab == a.CONFIGS) {
      renderConfigs(paramclass_332, paramInt1, paramInt2);
    } else {
      renderShare(paramclass_332, paramInt1, paramInt2);
    } 
    renderFooter(paramclass_332, paramInt1, paramInt2);
    if (!this.status.isEmpty() && System.currentTimeMillis() - this.statusAt < 3000L) {
      int i = fw(this.status) + 24;
      int j = this.px + 170 - i / 2;
      int k = this.py + 380 - 36;
      TimeUtil.drawRoundedRect(paramclass_332, j, k, i, 22.0F, 6.0F, -871756268, false);
      TimeUtil.drawOutline(paramclass_332, j, k, i, 22.0F, 6.0F, 1.0F, this.statusCol & 0x55FFFFFF, false);
      tc(paramclass_332, this.status, this.px + 170, k + 7, this.statusCol);
    } 
    if (this.newOpen)
      renderNewPopup(paramclass_332, paramInt1, paramInt2); 
    if (this.importOpen)
      renderImportPopup(paramclass_332, paramInt1, paramInt2); 
  }
  
  private void renderHeader(class_332 paramclass_332, int paramInt1, int paramInt2) {
    int i = this.py + 18;
    t(paramclass_332, "WATER CONFIGS", this.px + 14, i, -1117441);
    String str = "" + this.configs.size() + " / 5";
    int j = fw(str) + 16;
    TimeUtil.drawRoundedRect(paramclass_332, (this.px + 340 - 14 - j), (i - 4), j, 20.0F, 5.0F, -15064528, false);
    tc(paramclass_332, str, this.px + 340 - 14 - j / 2, i, -7824982);
    boolean bool = hov(paramInt1, paramInt2, this.px + 340 - 28, i - 4, 20, 20);
    t(paramclass_332, "x", this.px + 340 - 22, i, bool ? -1117441 : -7824982);
    paramclass_332.method_25294(this.px + 14, this.py + 46, this.px + 340 - 14, this.py + 47, -14471362);
  }
  
  private void renderTabs(class_332 paramclass_332, int paramInt1, int paramInt2) {
    paramInt1 = this.py + 56;
    String str1 = "MY CONFIGS";
    String str2 = "SHARE / IMPORT";
    boolean bool = (this.tab == a.CONFIGS) ? true : false;
    int j = this.px + 14;
    int k = this.px + 14 + 130;
    TimeUtil.drawRoundedRect(paramclass_332, (j - 6), (paramInt1 - 4), (fw(str1) + 12), 24.0F, 5.0F, bool ? -15064528 : 0, false);
    TimeUtil.drawRoundedRect(paramclass_332, (k - 6), (paramInt1 - 4), (fw(str2) + 12), 24.0F, 5.0F, !bool ? -15064528 : 0, false);
    t(paramclass_332, str1, j, paramInt1 + 3, bool ? -1117441 : -7824982);
    t(paramclass_332, str2, k, paramInt1 + 3, !bool ? -1117441 : -7824982);
    j = bool ? j : k;
    int i = bool ? fw(str1) : fw(str2);
    TimeUtil.drawRoundedRect(paramclass_332, j, (paramInt1 + 22), i, 3.0F, 2.0F, -11886849, false);
    paramclass_332.method_25294(this.px + 14, paramInt1 + 28, this.px + 340 - 14, paramInt1 + 29, -14471362);
  }
  
  private void renderConfigs(class_332 paramclass_332, int paramInt1, int paramInt2) {
    int i = this.py + 100;
    if (this.configs.isEmpty()) {
      tc(paramclass_332, "No configs yet — create one below", this.px + 170, i + 168 / 2 - 6, -12298906);
      return;
    } 
    for (byte b = 0; b < 4; b++) {
      int j;
      if ((j = b + this.scroll) >= this.configs.size()) {
        if (j == this.configs.size() && this.configs.size() < 5) {
          int k = i + b * 42 + 4;
          TimeUtil.drawRoundedRect(paramclass_332, (this.px + 14), k, 312.0F, 34.0F, 10.0F, 587202559, false);
          TimeUtil.drawOutline(paramclass_332, (this.px + 14), k, 312.0F, 34.0F, 10.0F, 1.0F, 587202559, false);
          tc(paramclass_332, "+ new config slot", this.px + 170, k + 17 - 5, -12298906);
        } 
      } else {
        int k = i + b * 42 + 4;
        int m = (j == this.sel) ? 1 : 0;
        boolean bool3 = hov(paramInt1, paramInt2, this.px + 14, k, 312, 34);
        int n = m ? -14799547 : (bool3 ? -15064528 : -15459806);
        int i1 = m ? -12881964 : -14471362;
        TimeUtil.drawRoundedRect(paramclass_332, (this.px + 14), k, 312.0F, 34.0F, 10.0F, n, false);
        TimeUtil.drawOutline(paramclass_332, (this.px + 14), k, 312.0F, 34.0F, 10.0F, 1.0F, i1, false);
        if (m)
          TimeUtil.drawRoundedRect(paramclass_332, (this.px + 14), (k + 8), 3.0F, 18.0F, 2.0F, -11886849, false); 
        t(paramclass_332, this.configs.get(j), this.px + 14 + (m ? 14 : 10), k + 17 - 5, m ? -1117441 : -7824982);
        j = k + 17 - 10;
        m = (k = this.px + 340 - 14 - 70) - 80;
        boolean bool2 = hov(paramInt1, paramInt2, m, j, 70, 20);
        TimeUtil.drawRoundedRect(paramclass_332, m, j, 70.0F, 20.0F, 5.0F, bool2 ? -15914984 : -15459806, false);
        TimeUtil.drawOutline(paramclass_332, m, j, 70.0F, 20.0F, 5.0F, 1.0F, bool2 ? -14498466 : 872415231, false);
        tc(paramclass_332, "Reload", m + 35, j + 5, -14498466);
        boolean bool1 = hov(paramInt1, paramInt2, k, j, 70, 20);
        TimeUtil.drawRoundedRect(paramclass_332, k, j, 70.0F, 20.0F, 5.0F, bool1 ? -13824498 : -15459806, false);
        TimeUtil.drawOutline(paramclass_332, k, j, 70.0F, 20.0F, 5.0F, 1.0F, bool1 ? -1096636 : 872415231, false);
        tc(paramclass_332, "Delete", k + 35, j + 5, -1096636);
      } 
    } 
  }
  
  private void renderShare(class_332 paramclass_332, int paramInt1, int paramInt2) {
    InventoryManager inventoryManager;
    int i = ((inventoryManager = InventoryManager.getInstance()) != null && (inventoryManager.uploading || inventoryManager.downloading)) ? 1 : 0;
    int j = this.px + 14;
    int k = this.py + 105;
    k += 8;
    boolean bool = (!i && hov(paramInt1, paramInt2, j, k, 312, 36)) ? true : false;
    TimeUtil.drawRoundedRect(paramclass_332, j, k, 312.0F, 36.0F, 10.0F, bool ? -14326805 : -15064528, false);
    TimeUtil.drawOutline(paramclass_332, j, k, 312.0F, 36.0F, 10.0F, 1.0F, bool ? -11886849 : -14471362, false);
    String str2 = (inventoryManager != null && inventoryManager.uploading) ? "Uploading..." : "Share Config";
    tc(paramclass_332, str2, this.px + 170, k + 11, -1117441);
    k += 44;
    paramInt1 = (!i && hov(paramInt1, paramInt2, j, k, 312, 36)) ? 1 : 0;
    TimeUtil.drawRoundedRect(paramclass_332, j, k, 312.0F, 36.0F, 10.0F, (paramInt1 != 0) ? -15064528 : -15459806, false);
    TimeUtil.drawOutline(paramclass_332, j, k, 312.0F, 36.0F, 10.0F, 1.0F, (paramInt1 != 0) ? -11886849 : -14471362, false);
    String str1 = (inventoryManager != null && inventoryManager.downloading) ? "Importing..." : "Import Config";
    tc(paramclass_332, str1, this.px + 170, k + 11, (paramInt1 != 0) ? -1117441 : -7824982);
    k += 48;
    if (inventoryManager != null && !inventoryManager.lastCode.isEmpty()) {
      String str = "Code: " + inventoryManager.lastCode + "  (copied)";
      int m = fw(str) + 24;
      i = this.px + 170 - m / 2;
      TimeUtil.drawRoundedRect(paramclass_332, i, k, m, 26.0F, 6.0F, -15064528, false);
      TimeUtil.drawOutline(paramclass_332, i, k, m, 26.0F, 6.0F, 1.0F, -11886849, false);
      tc(paramclass_332, str, this.px + 170, k + 8, -11886849);
    } 
    if (inventoryManager != null && !inventoryManager.lastError.isEmpty())
      tc(paramclass_332, inventoryManager.lastError, this.px + 170, this.py + 380 - 70, -1096636); 
  }
  
  private void renderFooter(class_332 paramclass_332, int paramInt1, int paramInt2) {
    int i = this.py + 380 - 54;
    paramclass_332.method_25294(this.px + 14, i, this.px + 340 - 14, i + 1, -14471362);
    i += 14;
    if (this.tab == a.CONFIGS) {
      int j;
      boolean bool1 = (!(j = (this.configs.size() >= 5) ? 1 : 0) && hov(paramInt1, paramInt2, this.px + 14, i, 110, 18)) ? true : false;
      t(paramclass_332, "+ New config", this.px + 14, i + 2, bool1 ? -11886849 : (j ? -12298906 : -7824982));
      j = this.px + 340 - 14 - 90;
      boolean bool = hov(paramInt1, paramInt2, j, i - 4, 90, 26);
      TimeUtil.drawRoundedRect(paramclass_332, j, (i - 4), 90.0F, 26.0F, 6.0F, bool ? -13821184 : -15459806, false);
      TimeUtil.drawOutline(paramclass_332, j, (i - 4), 90.0F, 26.0F, 6.0F, 1.0F, bool ? -680437 : -14471362, false);
      tc(paramclass_332, "Reset all", j + 90 / 2, i + 2, -680437);
    } 
  }
  
  private void renderNewPopup(class_332 paramclass_332, int paramInt1, int paramInt2) {
    int i = this.px + 170 - 340 / 2;
    int j = this.py + 190 - 130 / 2;
    TimeUtil.drawRoundedRect(paramclass_332, i, j, 340.0F, 130.0F, 12.0F, -15855080, false);
    TimeUtil.drawOutline(paramclass_332, i, j, 340.0F, 130.0F, 12.0F, 1.0F, -14471362, false);
    tc(paramclass_332, "New Config Name", i + 340 / 2, j + 14, -1117441);
    TimeUtil.drawRoundedRect(paramclass_332, (i + 16), (j + 40), 308.0F, 30.0F, 6.0F, -15064528, false);
    TimeUtil.drawOutline(paramclass_332, (i + 16), (j + 40), 308.0F, 30.0F, 6.0F, 1.0F, this.newName.isEmpty() ? -14471362 : -11886849, false);
    String str = this.newName.isEmpty() ? "Enter name..." : this.newName;
    t(paramclass_332, str, i + 26, j + 50, this.newName.isEmpty() ? -12298906 : -1117441);
    i = i + 340 / 2 - 55;
    boolean bool = hov(paramInt1, paramInt2, i, j + 88, 110, 28);
    TimeUtil.drawRoundedRect(paramclass_332, i, (j + 88), 110.0F, 28.0F, 7.0F, bool ? -14326805 : -15064528, false);
    TimeUtil.drawOutline(paramclass_332, i, (j + 88), 110.0F, 28.0F, 7.0F, 1.0F, bool ? -11886849 : -14471362, false);
    tc(paramclass_332, "Create", i + 110 / 2, j + 97, -1117441);
  }
  
  private void renderImportPopup(class_332 paramclass_332, int paramInt1, int paramInt2) {
    int i = this.px + 170 - 380 / 2;
    int j = this.py + 190 - 130 / 2;
    TimeUtil.drawRoundedRect(paramclass_332, i, j, 380.0F, 130.0F, 12.0F, -15855080, false);
    TimeUtil.drawOutline(paramclass_332, i, j, 380.0F, 130.0F, 12.0F, 1.0F, -14471362, false);
    tc(paramclass_332, "Enter Config Code", i + 380 / 2, j + 14, -1117441);
    TimeUtil.drawRoundedRect(paramclass_332, (i + 16), (j + 40), 348.0F, 30.0F, 6.0F, -15064528, false);
    TimeUtil.drawOutline(paramclass_332, (i + 16), (j + 40), 348.0F, 30.0F, 6.0F, 1.0F, this.importCode.isEmpty() ? -14471362 : -11886849, false);
    String str = this.importCode.isEmpty() ? "Paste code here (Ctrl+V)..." : this.importCode;
    t(paramclass_332, str, i + 26, j + 50, this.importCode.isEmpty() ? -12298906 : -1117441);
    i = i + 380 / 2 - 55;
    boolean bool = hov(paramInt1, paramInt2, i, j + 88, 110, 28);
    TimeUtil.drawRoundedRect(paramclass_332, i, (j + 88), 110.0F, 28.0F, 7.0F, bool ? -14326805 : -15064528, false);
    TimeUtil.drawOutline(paramclass_332, i, (j + 88), 110.0F, 28.0F, 7.0F, 1.0F, bool ? -11886849 : -14471362, false);
    tc(paramclass_332, "Import", i + 110 / 2, j + 97, -1117441);
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    int i = (int)paramclass_11909.comp_4798();
    int j = (int)paramclass_11909.comp_4799();
    int k = this.px;
    int m = this.py;
    if (this.newOpen) {
      int n = k + 170 - 340 / 2;
      int i1 = m + 190 - 130 / 2;
      int i2 = n + 340 / 2 - 55;
      if (hov(i, j, i2, i1 + 88, 110, 28)) {
        doCreate();
        return true;
      } 
      if (!hov(i, j, n, i1, 340, 130)) {
        this.newOpen = false;
        return true;
      } 
      return true;
    } 
    if (this.importOpen) {
      int n = k + 170 - 380 / 2;
      int i1 = m + 190 - 130 / 2;
      int i2 = n + 380 / 2 - 55;
      if (hov(i, j, i2, i1 + 88, 110, 28)) {
        doImport();
        return true;
      } 
      if (!hov(i, j, n, i1, 380, 130)) {
        this.importOpen = false;
        return true;
      } 
      return true;
    } 
    if (hov(i, j, k + 340 - 28, m + 14, 20, 20)) {
      method_25419();
      return true;
    } 
    if (hov(i, j, k + 14 - 6, m + 52, fw("MY CONFIGS") + 12, 28)) {
      this.tab = a.CONFIGS;
      return true;
    } 
    if (hov(i, j, k + 14 + 124, m + 52, fw("SHARE / IMPORT") + 12, 28)) {
      this.tab = a.SHARE;
      return true;
    } 
    if (this.tab == a.CONFIGS) {
      int n = m + 100;
      int i1;
      int i2;
      for (i1 = 0; i1 < 4 && (i2 = i1 + this.scroll) < this.configs.size(); i1++) {
        int i4;
        int i5 = (i4 = n + i1 * 42 + 4) + 17 - 10;
        int i6;
        int i7 = (i6 = k + 340 - 14 - 70) - 80;
        if (hov(i, j, i7, i5, 70, 20)) {
          this.sel = i2;
          doReload();
          return true;
        } 
        if (hov(i, j, i6, i5, 70, 20)) {
          this.sel = i2;
          doDelete();
          return true;
        } 
        if (hov(i, j, k + 14, i4, 312, 34)) {
          this.sel = i2;
          return true;
        } 
      } 
      i1 = m + 380 - 54 + 14;
      if ((i2 = (this.configs.size() >= 5) ? 1 : 0) == 0 && hov(i, j, k + 14, i1, 110, 18)) {
        this.newOpen = true;
        this.newName = "";
        return true;
      } 
      if (i2 != 0 && hov(i, j, k + 14, i1, 110, 18)) {
        setStatus("Max 5 configs!", -1096636);
        return true;
      } 
      int i3 = k + 340 - 14 - 90;
      if (hov(i, j, i3, i1 - 4, 90, 26)) {
        doReset();
        return true;
      } 
    } else {
      InventoryManager inventoryManager;
      boolean bool = ((inventoryManager = InventoryManager.getInstance()) != null && (inventoryManager.uploading || inventoryManager.downloading)) ? true : false;
      int n = k + 14;
      int i1 = m + 127;
      if (!bool && hov(i, j, n, i1, 312, 36)) {
        doShare();
        return true;
      } 
      if (!bool && hov(i, j, n, i1 + 36 + 8, 312, 36)) {
        this.importOpen = true;
        this.importCode = "";
        return true;
      } 
    } 
    return super.method_25402(paramclass_11909, paramBoolean);
  }
  
  public boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    int i = Math.max(0, this.configs.size() - 4);
    this.scroll = (int)Math.max(0.0D, Math.min(i, this.scroll - paramDouble4));
    return true;
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    String str;
    int i = paramclass_11908.method_74228();
    if (this.newOpen) {
      if (i == 256) {
        this.newOpen = false;
        return true;
      } 
      if (i == 257) {
        doCreate();
        return true;
      } 
      if (i == 259 && !this.newName.isEmpty()) {
        this.newName = this.newName.substring(0, this.newName.length() - 1);
        return true;
      } 
      return true;
    } 
    if (this.importOpen) {
      if (i == 256) {
        this.importOpen = false;
        return true;
      } 
      if (i == 257) {
        doImport();
        return true;
      } 
      if (i == 259 && !this.importCode.isEmpty()) {
        this.importCode = this.importCode.substring(0, this.importCode.length() - 1);
        return true;
      } 
      if (paramclass_11908.method_74243()) {
        if ((str = (class_310.method_1551()).field_1774.method_1460()) != null)
          this.importCode = str.trim(); 
        return true;
      } 
      return true;
    } 
    if (i == 256) {
      method_25419();
      return true;
    } 
    return super.method_25404((class_11908)str);
  }
  
  public boolean method_25400(class_11905 paramclass_11905) {
    String str = paramclass_11905.method_74226();
    if (this.newOpen && this.newName.length() < 24) {
      this.newName += this.newName;
      return true;
    } 
    if (this.importOpen && this.importCode.length() < 64) {
      this.importCode += this.importCode;
      return true;
    } 
    return super.method_25400(paramclass_11905);
  }
  
  private void doReload() {
    ModuleManager.INSTANCE.loadConfig();
    setStatus("Config reloaded!", -14498466);
  }
  
  private void doDelete() {
    if (this.configs.isEmpty())
      return; 
    try {
      class_310 class_310;
      File file;
      if ((class_310 = class_310.method_1551()) != null && (file = new File(class_310.field_1697, "water_config_" + (String)this.configs.get(this.sel) + ".txt")).exists())
        file.delete(); 
    } catch (Exception exception) {}
    this.configs.remove(this.sel);
    if (this.sel >= this.configs.size())
      this.sel = Math.max(0, this.configs.size() - 1); 
    setStatus("Config deleted.", -1096636);
  }
  
  private void doReset() {
    ModuleManager.INSTANCE.getModules().forEach(paramModule -> {
          if (paramModule.isEnabled())
            paramModule.toggle(); 
        });
    setStatus("All modules disabled!", -680437);
  }
  
  private void doShare() {
    InventoryManager inventoryManager;
    if ((inventoryManager = InventoryManager.getInstance()) == null)
      return; 
    setStatus("Uploading...", -680437);
    inventoryManager.uploadConfig(() -> {
          if (paramInventoryManager.lastError.isEmpty()) {
            setStatus("Code copied: " + paramInventoryManager.lastCode, -14498466);
            return;
          } 
          setStatus(paramInventoryManager.lastError, -1096636);
        });
  }
  
  private void doImport() {
    if (this.importCode.trim().isEmpty()) {
      setStatus("Paste a code first!", -1096636);
      return;
    } 
    InventoryManager inventoryManager;
    if ((inventoryManager = InventoryManager.getInstance()) == null)
      return; 
    setStatus("Loading...", -680437);
    inventoryManager.downloadConfig(this.importCode.trim(), () -> {
          this.importOpen = false;
          if (paramInventoryManager.lastError.isEmpty()) {
            setStatus("Config imported!", -14498466);
            return;
          } 
          setStatus(paramInventoryManager.lastError, -1096636);
        });
  }
  
  private void doCreate() {
    if (this.configs.size() >= 5) {
      setStatus("Max 5 configs!", -1096636);
      return;
    } 
    if (this.newName.trim().isEmpty()) {
      setStatus("Enter a name first!", -1096636);
      return;
    } 
    String str = this.newName.trim();
    try {
      class_310 class_310;
      File file;
      if ((class_310 = class_310.method_1551()) != null && !(file = new File(class_310.field_1697, "water_config_" + str + ".txt")).exists())
        file.createNewFile(); 
    } catch (Exception exception) {}
    if (!this.configs.contains(str))
      this.configs.add(str); 
    this.newOpen = false;
    this.sel = this.configs.indexOf(str);
    setStatus("\"" + str + "\" created!", -14498466);
  }
  
  private void refreshConfigs() {
    this.configs.clear();
    try {
      class_310 class_310;
      File[] arrayOfFile;
      if ((class_310 = class_310.method_1551()) != null && (arrayOfFile = class_310.field_1697.listFiles(paramFile -> (paramFile.isFile() && paramFile.getName().startsWith("water_config_") && paramFile.getName().endsWith(".txt")))) != null) {
        int i = arrayOfFile.length;
        for (byte b = 0; b < i; b++) {
          File file = arrayOfFile[b];
          this.configs.add(file.getName().replace("water_config_", "").replace(".txt", ""));
        } 
      } 
    } catch (Exception exception) {}
    this.sel = 0;
  }
  
  private void setStatus(String paramString, int paramInt) {
    this.status = paramString;
    this.statusCol = paramInt;
    this.statusAt = System.currentTimeMillis();
  }
  
  private boolean hov(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6) {
    return (paramInt1 >= paramInt3 && paramInt1 <= paramInt3 + paramInt5 && paramInt2 >= paramInt4 && paramInt2 <= paramInt4 + paramInt6);
  }
  
  public boolean method_25421() {
    return false;
  }
  
  public void method_25420(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {}
  
  private static void _lc1d8fd44a3b() {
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
    _lc1d8fd44a3b();
  }
  
  private enum a {
    CONFIGS, SHARE;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\gui\ConfigShareScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */