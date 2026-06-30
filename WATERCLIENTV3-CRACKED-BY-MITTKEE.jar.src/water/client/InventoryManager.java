package water.client;

import com.water.gui.ConfigShareScreen;
import com.water.module.Category;
import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.minecraft.class_310;
import net.minecraft.class_437;
import water.client.setting.Setting;

public final class InventoryManager extends Module {
  private static InventoryManager a;
  
  public volatile String lastCode = "";
  
  public volatile String lastError = "";
  
  public volatile boolean uploading = false;
  
  public volatile boolean downloading = false;
  
  public InventoryManager() {
    super("Config Share", Category.CLIENT);
    a = this;
  }
  
  public final void onEnable() {
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) != null)
      class_310.execute(() -> {
            paramclass_310.method_1507((class_437)new ConfigShareScreen());
            setEnabled(false);
          }); 
  }
  
  public static InventoryManager getInstance() {
    return a;
  }
  
  public final void uploadConfig(Runnable paramRunnable) {
    this.uploading = true;
    this.lastCode = "";
    this.lastError = "";
    (new Thread(() -> {
          try {
            StringBuilder stringBuilder = new StringBuilder();
            Iterator<Module> iterator = ModuleManager.INSTANCE.getModules().iterator();
            while (iterator.hasNext()) {
              Module module;
              if ((module = iterator.next()).getCategory() != Category.CLIENT) {
                stringBuilder.append(module.getName()).append(":").append(module.isEnabled() ? "1" : "0").append(":").append(module.getBind()).append(":");
                Iterator<Setting<?>> iterator1 = module.getSettings().iterator();
                while (iterator1.hasNext()) {
                  Object object = object;
                  object = (object = ((Setting)iterator1.next()).getValue() instanceof Boolean) ? (((Boolean)object).booleanValue() ? "1" : "0") : ((object instanceof Float) ? String.valueOf(object) : ((object instanceof Double) ? String.valueOf(object) : ((object instanceof Integer) ? String.valueOf(object) : ((object instanceof String) ? ((String)object).replace(",", "").replace("\n", "") : ((object instanceof Color) ? String.format("%02x%02x%02x%02x", new Object[] { Integer.valueOf(object.getRed()), Integer.valueOf(object.getGreen()), Integer.valueOf(object.getBlue()), Integer.valueOf(object.getAlpha()) }) : "")))));
                  stringBuilder.append((object != null) ? (String)object : "").append(",");
                } 
                stringBuilder.append("\n");
              } 
            } 
            String str2 = stringBuilder.toString();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
              gZIPOutputStream.write(str2.getBytes(StandardCharsets.UTF_8));
              gZIPOutputStream.close();
            } catch (Throwable null) {
              try {
                gZIPOutputStream.close();
              } catch (Throwable throwable2) {
                throwable1.addSuppressed(throwable2);
              } 
              throw throwable1;
            } 
            String str5 = Base64.getUrlEncoder().withoutPadding().encodeToString(throwable2.toByteArray());
            HttpURLConnection httpURLConnection;
            (httpURLConnection = (HttpURLConnection)(new URI("https://dpaste.com/api/v2/")).toURL().openConnection()).setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(6000);
            httpURLConnection.setReadTimeout(6000);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            String str3 = "content=" + URLEncoder.encode(str5, StandardCharsets.UTF_8) + "&syntax=text&expiry_days=365";
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
              outputStream.write(str3.getBytes(StandardCharsets.UTF_8));
              if (outputStream != null)
                outputStream.close(); 
            } catch (Throwable throwable1) {
              if (outputStream != null)
                try {
                  outputStream.close();
                } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
                }  
              throw throwable1;
            } 
            String str4 = (new String(throwable1.getInputStream().readAllBytes(), StandardCharsets.UTF_8)).trim();
            throwable1.disconnect();
            String str1 = str4.replaceAll("https?://dpaste\\.com/", "").replace("/", "").trim();
            this.lastCode = str1;
            class_310 class_3102;
            if ((class_3102 = class_310.method_1551()) != null)
              class_3102.execute(()); 
            return;
          } catch (Exception exception) {
            this.lastError = "Upload failed: " + exception.getMessage();
            return;
          } finally {
            this.uploading = false;
            class_310 class_310 = class_310.method_1551();
            if (paramRunnable != null && class_310 != null)
              class_310.execute(paramRunnable); 
          } 
        }"water-config-export")).start();
  }
  
  public final void downloadConfig(String paramString, Runnable paramRunnable) {
    this.downloading = true;
    this.lastError = "";
    (new Thread(() -> {
          try {
            class_310 class_3103;
            class_310 class_3102;
            if ((paramString = paramString.trim().replaceAll("\\s+", "")).isEmpty()) {
              this.lastError = "Enter a code first!";
              return;
            } 
            HttpURLConnection httpURLConnection;
            (httpURLConnection = (HttpURLConnection)(new URI("https://dpaste.com/" + class_3103 + ".txt")).toURL().openConnection()).setConnectTimeout(6000);
            httpURLConnection.setReadTimeout(6000);
            String str = (new String(httpURLConnection.getInputStream().readAllBytes(), StandardCharsets.UTF_8)).trim();
            httpURLConnection.disconnect();
            try {
              byte[] arrayOfByte = Base64.getUrlDecoder().decode(str);
            } catch (Exception exception) {
              try {
                byte[] arrayOfByte = Base64.getDecoder().decode(str);
              } catch (Exception exception1) {
                this.lastError = "Invalid code!";
                return;
              } 
            } 
            try {
              GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream((byte[])class_3102));
              try {
                String str1 = new String(gZIPInputStream.readAllBytes(), StandardCharsets.UTF_8);
                gZIPInputStream.close();
              } catch (Throwable throwable) {
                try {
                  gZIPInputStream.close();
                } catch (Throwable throwable1) {
                  throwable.addSuppressed(throwable1);
                } 
                throw throwable;
              } 
            } catch (Exception exception) {
              this.lastError = "Invalid code!";
              return;
            } 
            String[] arrayOfString;
            int i = (arrayOfString = class_3102.split("\n")).length;
            for (byte b = 0; b < i; b++) {
              String[] arrayOfString1;
              Module module;
              if ((arrayOfString1 = arrayOfString[b].split(":", 4)).length >= 4 && (module = ModuleManager.INSTANCE.getModuleByName(arrayOfString1[0])) != null) {
                if (arrayOfString1[1].equals("1") != module.isEnabled())
                  module.toggle(); 
                try {
                  module.setBind(Integer.parseInt(arrayOfString1[2]));
                } catch (Exception exception) {}
                arrayOfString1 = arrayOfString1[3].split(",", -1);
                byte b1 = 0;
                for (Setting<?> setting : module.getSettings()) {
                  if (b1 < arrayOfString1.length) {
                    if (!arrayOfString1[b1].isEmpty()) {
                      String str1 = arrayOfString1[b1];
                      setting = setting;
                      try {
                        Object object;
                        if (object = setting.getValue() instanceof Boolean) {
                          setting.setValue(Boolean.valueOf(str1.equals("1")));
                        } else if (object instanceof Float) {
                          setting.setValue(Float.valueOf(Float.parseFloat(str1)));
                        } else if (object instanceof Double) {
                          setting.setValue(Double.valueOf(Double.parseDouble(str1)));
                        } else if (object instanceof Integer) {
                          setting.setValue(Integer.valueOf(Integer.parseInt(str1)));
                        } else if (object instanceof String) {
                          setting.setValue(str1);
                        } else if (object instanceof Color && str1.length() == 8) {
                          setting.setValue(new Color(Integer.parseInt(str1.substring(0, 2), 16), Integer.parseInt(str1.substring(2, 4), 16), Integer.parseInt(str1.substring(4, 6), 16), Integer.parseInt(str1.substring(6, 8), 16)));
                        } 
                      } catch (Exception exception) {}
                    } 
                    b1++;
                  } 
                } 
              } 
            } 
            ModuleManager.INSTANCE.saveConfig();
            return;
          } catch (Exception exception) {
            this.lastError = "Load error: " + exception.getMessage();
            return;
          } finally {
            this.downloading = false;
            class_310 class_310 = class_310.method_1551();
            if (paramRunnable != null && class_310 != null)
              class_310.execute(paramRunnable); 
          } 
        }"water-config-import")).start();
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\InventoryManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */