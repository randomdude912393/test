package water.client.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import water.client.gui.SettingColor;

public class FontCache {
  public static final FontCache INSTANCE = new FontCache();
  
  private Font a;
  
  private boolean b = false;
  
  private final AtomicInteger c = new AtomicInteger(0);
  
  private static volatile int d = -1;
  
  private final LinkedHashMap<String, a> e = new LinkedHashMap<String, a>(this) {
      protected final boolean removeEldestEntry(Map.Entry<String, FontCache.a> param1Entry) {
        if (size() > 300) {
          class_310 class_310;
          if ((class_310 = class_310.method_1551()) != null) {
            try {
              class_310.method_1531().method_4615(((FontCache.a)param1Entry.getValue()).b);
            } catch (Exception exception) {}
          } else {
            ((FontCache.a)param1Entry.getValue()).a.close();
          } 
          return true;
        } 
        return false;
      }
    };
  
  private static final boolean f = b();
  
  public static void setClipBottom(int paramInt) {
    d = paramInt;
  }
  
  public static void clearClip() {
    d = -1;
  }
  
  private void a() {
    if (this.b)
      return; 
    this.b = true;
    try {
      InputStream inputStream = getClass().getResourceAsStream("/assets/water/font/inter.ttf");
      try {
        if (inputStream != null) {
          this.a = Font.createFont(0, inputStream).deriveFont(0, 16.0F);
          if (inputStream != null)
            inputStream.close(); 
          return;
        } 
        if (inputStream != null)
          inputStream.close(); 
      } catch (Throwable throwable) {
        if (inputStream != null)
          try {
            inputStream.close();
          } catch (Throwable throwable1) {
            throwable.addSuppressed(throwable1);
          }  
        throw throwable;
      } 
    } catch (Exception exception) {}
    this.a = new Font("SansSerif", 0, 16);
  }
  
  private a a(String paramString) {
    class_1011 class_1011;
    a();
    Graphics2D graphics2D1;
    (graphics2D1 = (new BufferedImage(1, 1, 2)).createGraphics()).setFont(this.a);
    FontRenderContext fontRenderContext = graphics2D1.getFontRenderContext();
    Rectangle2D rectangle2D = this.a.getStringBounds(paramString, fontRenderContext);
    graphics2D1.dispose();
    int i = Math.max(1, (int)Math.ceil(rectangle2D.getWidth()) + 6);
    int j = Math.max(1, (int)Math.ceil((this.a.getSize() * 1.3F)));
    BufferedImage bufferedImage;
    Graphics2D graphics2D2;
    (graphics2D2 = (bufferedImage = new BufferedImage(i, j, 2)).createGraphics()).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    graphics2D2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    graphics2D2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    graphics2D2.setFont(this.a);
    graphics2D2.setColor(Color.WHITE);
    graphics2D2.drawString(paramString, 1, this.a.getSize() - 1);
    graphics2D2.dispose();
    try {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      ImageIO.write(bufferedImage, "PNG", byteArrayOutputStream);
      class_1011 = class_1011.method_4309(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
    } catch (Exception exception) {
      return null;
    } 
    class_2960 class_2960 = class_2960.method_60655("water", "awt_" + this.c.getAndIncrement());
    class_1043 class_1043 = new class_1043(() -> "awt_font", class_1011);
    class_310.method_1551().method_1531().method_4616(class_2960, (class_1044)class_1043);
    return new a(class_1043, class_2960, i / 2, j / 2);
  }
  
  public int getWidth(String paramString) {
    if (paramString == null || paramString.isEmpty())
      return 0; 
    a();
    Graphics2D graphics2D;
    (graphics2D = (new BufferedImage(1, 1, 2)).createGraphics()).setFont(this.a);
    int i = graphics2D.getFontMetrics().stringWidth(paramString) / 2;
    graphics2D.dispose();
    return i;
  }
  
  public void drawString(class_332 paramclass_332, String paramString, float paramFloat1, float paramFloat2, int paramInt) {
    if (paramString == null || paramString.isEmpty())
      return; 
    if (d >= 0 && paramFloat2 >= d)
      return; 
    String str = paramString;
    FontCache fontCache;
    a a;
    if ((a = (fontCache = this).e.computeIfAbsent(str, fontCache::a)) == null || a.a.method_71659() == null)
      return; 
    SettingColor.drawWH(TimeUtil.createProjection(paramclass_332), paramFloat1, paramFloat2, a.c, a.d, a.a.method_71659(), paramInt, 0.0F);
  }
  
  private static boolean b() {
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
  
  private static class a {
    class_1043 a;
    
    class_2960 b;
    
    int c;
    
    int d;
    
    a(class_1043 param1class_1043, class_2960 param1class_2960, int param1Int1, int param1Int2) {
      this.a = param1class_1043;
      this.b = param1class_2960;
      this.c = param1Int1;
      this.d = param1Int2;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\FontCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */