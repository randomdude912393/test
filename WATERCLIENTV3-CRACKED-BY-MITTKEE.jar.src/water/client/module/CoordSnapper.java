package water.client.module;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.water.WaterClient;
import com.water.module.Category;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_642;
import water.client.ClickGUIManager;
import water.client.ModuleActivationKey;
import water.client.setting.Setting;

public final class CoordSnapper extends ModuleActivationKey {
  private static final Duration d = Duration.ofSeconds(8L);
  
  private static final class_1799 e = new class_1799((class_1935)class_1802.field_38747);
  
  private static final DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z", Locale.ROOT);
  
  private static final HttpClient g = HttpClient.newBuilder().connectTimeout(d).followRedirects(HttpClient.Redirect.NORMAL).build();
  
  private final Setting<String> h = new Setting<String>("Webhook", "") {
      public final boolean matchesName(String param1String) {
        return (super.matchesName(param1String) || "Webhook URL".equalsIgnoreCase(param1String));
      }
    };
  
  private final Setting<Boolean> i = new Setting("Notification", Boolean.TRUE);
  
  private volatile long j;
  
  private static final boolean k = c();
  
  public CoordSnapper() {
    super("CoordSnapper", Category.MISC);
    addSetting(this.h);
    addSetting(this.i);
  }
  
  public final void onActivationKeyPressed() {
    if (!isEnabled() || mc.field_1724 == null)
      return; 
    long l;
    if ((l = System.currentTimeMillis()) - this.j < 250L)
      return; 
    this.j = l;
    String str2;
    if (!a(str2 = ((str2 = (String)this.h.getValue()) == null) ? "" : str2.trim())) {
      a("Webhook invalid", "Set a Discord webhook URL.", -1002662);
      return;
    } 
    String str3 = str2;
    int i = mc.field_1724.method_31477();
    int j = mc.field_1724.method_31478();
    int k = mc.field_1724.method_31479();
    String str4 = mc.field_1724.method_5477().getString();
    String str1;
    int m;
    if ((m = (str1 = ((str1 = class_642.field_3761) == null) ? "" : str1.trim().toLowerCase(Locale.ROOT)).indexOf('/')) >= 0)
      str1 = str1.substring(0, m); 
    if ((m = str1.indexOf(':')) >= 0)
      str1 = str1.substring(0, m); 
    class_642 class_642;
    str1 = ((class_642 = mc.method_1558()) == null || class_642.field_3761 == null || class_642.field_3761.isBlank()) ? "Singleplayer" : (str1.isEmpty() ? "Singleplayer" : str1);
    String str5 = f.format(ZonedDateTime.now());
    String str6 = "https://mc-heads.net/body/" + (((str6 = str4) == null || str6.isBlank()) ? "Steve" : str6.trim());
    a a = new a(str3, str4, i, j, k, str1, str5, str6);
    CompletableFuture.runAsync(() -> {
          HttpResponse<String> httpResponse;
          a a1 = parama;
          JsonObject jsonObject1;
          (jsonObject1 = new JsonObject()).addProperty("username", "CoordSnapper");
          JsonObject jsonObject2;
          (jsonObject2 = new JsonObject()).addProperty("title", "CoordSnapper");
          jsonObject2.addProperty("color", Integer.valueOf(5624994));
          JsonArray jsonArray2;
          (jsonArray2 = new JsonArray()).add((JsonElement)a("Name", a1.playerName(), false));
          jsonArray2.add((JsonElement)a("Coords", a1.a(), false));
          jsonArray2.add((JsonElement)a("IP", a1.serverIp(), true));
          jsonArray2.add((JsonElement)a("Time", a1.time(), true));
          jsonObject2.add("fields", (JsonElement)jsonArray2);
          JsonObject jsonObject3;
          (jsonObject3 = new JsonObject()).addProperty("url", a1.skinRenderUrl());
          jsonObject2.add("thumbnail", (JsonElement)jsonObject3);
          JsonArray jsonArray1;
          (jsonArray1 = new JsonArray()).add((JsonElement)jsonObject2);
          jsonObject1.add("embeds", (JsonElement)jsonArray1);
          String str2;
          URI uRI;
          String str3;
          HttpRequest httpRequest = HttpRequest.newBuilder(((str3 = (uRI = URI.create(str2 = a1.webhook())).getQuery()) == null || str3.isBlank()) ? URI.create(str2 + "?wait=true") : (str3.contains("wait=") ? uRI : URI.create(str2 + "&wait=true"))).timeout(d).header("Content-Type", "application/json").header("Accept", "application/json").header("User-Agent", "Water-CoordSnapper").POST(HttpRequest.BodyPublishers.ofString(jsonObject1.toString())).build();
          try {
            httpResponse = g.send(httpRequest, HttpResponse.BodyHandlers.ofString());
          } catch (Exception exception) {
            WaterClient.a.error("CoordSnapper webhook request failed", exception);
            throw new IllegalStateException("Webhook request failed", exception);
          } 
          int i;
          if ((i = httpResponse.statusCode()) >= 200 && i < 300) {
            WaterClient.a.info("CoordSnapper sent coords for {}", a1.playerName());
            return;
          } 
          String str1;
          if ((str1 = httpResponse.body()) != null && !str1.isBlank()) {
            WaterClient.a.warn("CoordSnapper webhook rejected with status {} and body {}", Integer.valueOf(i), a(str1, 240));
            throw new IllegalStateException("HTTP " + i + ": " + a(str1, 120));
          } 
          WaterClient.a.warn("CoordSnapper webhook rejected with status {}", Integer.valueOf(i));
          throw new IllegalStateException("HTTP " + i);
        }class_156.method_27958().method_64116("coordsnapper-send")).whenComplete((paramVoid, paramThrowable) -> mc.execute(()));
  }
  
  private static JsonObject a(String paramString1, String paramString2, boolean paramBoolean) {
    JsonObject jsonObject;
    (jsonObject = new JsonObject()).addProperty("name", paramString1);
    jsonObject.addProperty("value", (paramString2 == null || paramString2.isBlank()) ? "-" : paramString2);
    jsonObject.addProperty("inline", Boolean.valueOf(paramBoolean));
    return jsonObject;
  }
  
  private static boolean a(String paramString) {
    if (paramString.isEmpty())
      return false; 
    try {
      URI uRI;
      String str2 = (uRI = URI.create(paramString)).getScheme();
      String str3 = uRI.getHost();
      String str1 = uRI.getPath();
      return (("https".equalsIgnoreCase(str2) || "http".equalsIgnoreCase(str2)) && str3 != null && !str3.isBlank() && str1 != null && str1.contains("/api/webhooks/"));
    } catch (Exception exception) {
      return false;
    } 
  }
  
  private void a(String paramString1, String paramString2, int paramInt) {
    if (mc == null || !((Boolean)this.i.getValue()).booleanValue())
      return; 
    mc.execute(() -> ClickGUIManager.INSTANCE.push(paramString1, paramString2, e, paramInt));
  }
  
  private static String a(String paramString, int paramInt) {
    return (paramString == null) ? "" : (((paramString = paramString.replace('\n', ' ').replace('\r', ' ').trim()).length() <= paramInt) ? paramString : (paramString.substring(0, Math.max(0, paramInt - 3)) + "..."));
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
  
  private static final class a extends Record {
    private final String a;
    
    private final String b;
    
    private final int c;
    
    private final int d;
    
    private final int e;
    
    private final String f;
    
    private final String g;
    
    private final String h;
    
    a(String param1String1, String param1String2, int param1Int1, int param1Int2, int param1Int3, String param1String3, String param1String4, String param1String5) {
      this.a = param1String1;
      this.b = param1String2;
      this.c = param1Int1;
      this.d = param1Int2;
      this.e = param1Int3;
      this.f = param1String3;
      this.g = param1String4;
      this.h = param1String5;
    }
    
    final String a() {
      return "X: " + this.c + " Y: " + this.d + " Z: " + this.e;
    }
    
    final String b() {
      return "" + this.c + ", " + this.c + ", " + this.d;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/CoordSnapper$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/CoordSnapper$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/CoordSnapper$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final String webhook() {
      return this.a;
    }
    
    public final String playerName() {
      return this.b;
    }
    
    public final int x() {
      return this.c;
    }
    
    public final int y() {
      return this.d;
    }
    
    public final int z() {
      return this.e;
    }
    
    public final String serverIp() {
      return this.f;
    }
    
    public final String time() {
      return this.g;
    }
    
    public final String skinRenderUrl() {
      return this.h;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\CoordSnapper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */