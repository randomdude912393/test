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
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_156;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3965;
import net.minecraft.class_642;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import water.client.Module;
import water.client.PlayerUtility;
import water.client.setting.Setting;

public final class SpawnerProtect extends Module {
  private static final Duration a = Duration.ofSeconds(8L);
  
  private static final DateTimeFormatter d = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ROOT);
  
  private static final HttpClient e = HttpClient.newBuilder().connectTimeout(a).followRedirects(HttpClient.Redirect.NORMAL).build();
  
  private final Setting<Integer> f = new Setting("Critical Distance", Integer.valueOf(5), Integer.valueOf(1), Integer.valueOf(20));
  
  private final Setting<String> g = new Setting<String>("Webhook", "") {
      public final boolean matchesName(String param1String) {
        return (super.matchesName(param1String) || "Webhook URL".equalsIgnoreCase(param1String));
      }
    };
  
  private class_2338 h;
  
  private boolean i;
  
  private int j;
  
  public SpawnerProtect() {
    super("SpawnerProtect", Category.DONUT);
    addSetting(this.f);
    addSetting(this.g);
  }
  
  public final void onEnable() {
    SpawnerProtect spawnerProtect;
    (spawnerProtect = this).h = null;
    spawnerProtect.i = false;
    spawnerProtect.j = 0;
    if (!a())
      e("Need a Silk Touch pickaxe in hotbar"); 
  }
  
  public final void onDisable() {
    d();
  }
  
  public final void onTick() {
    if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1761 == null)
      return; 
    if (this.i)
      return; 
    if (!a()) {
      e("Need a Silk Touch pickaxe in hotbar");
      return;
    } 
    int k;
    double d1 = (k = ((Integer)this.f.getValue()).intValue()) * k;
    boolean bool = false;
    byte b = 0;
    class_1657 class_1657 = null;
    double d3 = -1.0D;
    Iterator<class_1657> iterator = mc.field_1687.method_18456().iterator();
    while (iterator.hasNext()) {
      bool = true;
      class_1657 class_16571;
      double d;
      if ((class_16571 = iterator.next()) != mc.field_1724 && !class_16571.method_7325() && !class_16571.method_5722((class_1297)mc.field_1724) && (!PlayerUtility.isSpawnerProtect() || !PlayerUtility.isFriend(class_16571.method_5477().getString())) && (d = mc.field_1724.method_5858((class_1297)class_16571)) <= d1) {
        b = 1;
        double d7 = Math.sqrt(d);
        class_1657 = class_16571;
        d3 = d7;
        break;
      } 
    } 
    a a;
    if ((a = new a(bool, b, class_1657, d3)).hasCriticalThreat()) {
      double d = a.distance();
      class_1657 class_16571 = a.threat();
      String str1 = b((String)this.g.getValue());
      String str2 = (class_16571 != null) ? class_16571.method_5477().getString() : "Unknown";
      a(new b(str1, "[SpawnerProtect]", str2 + " came too close.", 14838378, mc.field_1724.method_5477().getString(), str2, String.format(Locale.ROOT, "%.1f", new Object[] { Double.valueOf(d) }), f(), false, e(), d.format(LocalTime.now()), "https://mc-heads.net/body/" + c(str2), "Enemy within critical distance"));
      return;
    } 
    if (!a.hasAnyEnemy()) {
      d();
      return;
    } 
    int i;
    if ((i = c()) == -1) {
      e("Need a Silk Touch pickaxe in hotbar");
      return;
    } 
    int j;
    if ((j = i) >= 0 && j < 9 && mc.field_1724.method_31548().method_67532() != j)
      mc.field_1724.method_31548().method_61496(j); 
    mc.field_1690.field_1832.method_23481(true);
    mc.field_1724.method_5660(true);
    if (this.h == null || !a(this.h) || !mc.field_1724.method_56093(this.h, 5.0D)) {
      ArrayList<class_2338> arrayList = new ArrayList();
      class_2338 class_23382 = mc.field_1724.method_24515();
      for (b = -32; b <= 32; b++) {
        for (byte b1 = -32; b1 <= 32; b1++) {
          for (byte b2 = -32; b2 <= 32; b2++) {
            class_2338 class_23383;
            if (b * b + b1 * b1 + b2 * b2 <= 1024 && a(class_23383 = class_23382.method_10069(b, b1, b2)) && mc.field_1724.method_56093(class_23383, 5.0D))
              arrayList.add(class_23383.method_10062()); 
          } 
        } 
      } 
      SpawnerProtect spawnerProtect;
      (spawnerProtect = this).h = arrayList.stream().min(Comparator.comparingDouble(spawnerProtect::b)).orElse(null);
      if (this.h == null) {
        String str = b((String)this.g.getValue());
        a(new b(str, "[SpawnerProtect]", "All your spawners have been collected.", 5624994, mc.field_1724.method_5477().getString(), "", "", f(), true, e(), d.format(LocalTime.now()), "https://mc-heads.net/body/" + c(mc.field_1724.method_5477().getString()), "SpawnerProtect finished"));
        return;
      } 
    } 
    class_2338 class_23381 = this.h;
    class_243 class_2432;
    class_2350 class_23501 = class_2350.method_10142((class_2432 = mc.field_1724.method_33571().method_1020(class_243.method_24953((class_2382)class_23381))).field_1352, class_2432.field_1351, class_2432.field_1350);
    class_2350 class_23502 = class_23501;
    class_23381 = this.h;
    class_243 class_2433 = mc.field_1724.method_33571();
    class_243 class_2431;
    double d2 = (class_2431 = class_243.method_24953((class_2382)class_23381)).field_1352 - class_2433.field_1352;
    double d4 = class_2431.field_1351 - class_2433.field_1351;
    double d5 = class_2431.field_1350 - class_2433.field_1350;
    double d6 = Math.sqrt(d2 * d2 + d5 * d5);
    float f2 = (float)(Math.toDegrees(Math.atan2(d5, d2)) - 90.0D);
    float f1 = (float)-Math.toDegrees(Math.atan2(d4, d6));
    mc.field_1724.method_36456(f2);
    mc.field_1724.method_36457(f1);
    mc.field_1765 = (class_239)new class_3965(class_2431, class_23502, class_23381, false);
    mc.field_1761.method_2902(this.h, class_23501);
    mc.field_1687.method_74254(this.h, class_23501);
    mc.field_1724.method_6104(class_1268.field_5808);
    if (!a(this.h)) {
      this.j++;
      this.h = null;
    } 
  }
  
  private static boolean a() {
    return (c() != -1);
  }
  
  private static int c() {
    for (byte b = 0; b < 9; b++) {
      if (a(mc.field_1724.method_31548().method_5438(b)))
        return b; 
    } 
    return -1;
  }
  
  private static boolean a(class_1799 paramclass_1799) {
    class_6880 class_6880;
    return (paramclass_1799 == null || paramclass_1799.method_7960()) ? false : (!class_7923.field_41178.method_10221(paramclass_1799.method_7909()).method_12832().endsWith("_pickaxe") ? false : (((class_6880 = mc.field_1687.method_30349().method_30530(class_7924.field_41265).method_47983(mc.field_1687.method_30349().method_30530(class_7924.field_41265).method_29107(class_1893.field_9099))) != null && class_1890.method_8225(class_6880, paramclass_1799) > 0)));
  }
  
  private static boolean a(class_2338 paramclass_2338) {
    return (mc.field_1687 != null && mc.field_1687.method_8320(paramclass_2338).method_27852(class_2246.field_10260));
  }
  
  private void d() {
    this.h = null;
    if (mc.field_1761 != null && mc.field_1761.method_2923())
      mc.field_1761.method_2925(); 
    if (mc.field_1724 != null) {
      mc.field_1690.field_1832.method_23481(false);
      mc.field_1724.method_5660(false);
    } 
  }
  
  private void a(b paramb) {
    d();
    if (!d(b((String)this.g.getValue()))) {
      this.i = false;
      e(paramb.disconnectReason());
      return;
    } 
    this.i = true;
    CompletableFuture.runAsync(() -> {
          HttpResponse<String> httpResponse;
          b b1 = paramb;
          JsonObject jsonObject1;
          (jsonObject1 = new JsonObject()).addProperty("username", "SpawnerProtect");
          JsonObject jsonObject2;
          (jsonObject2 = new JsonObject()).addProperty("title", b1.title());
          jsonObject2.addProperty("description", b1.description());
          jsonObject2.addProperty("color", Integer.valueOf(b1.color()));
          JsonArray jsonArray2;
          (jsonArray2 = new JsonArray()).add((JsonElement)a("Player", b1.playerName(), false));
          jsonArray2.add((JsonElement)a("Time", b1.time(), true));
          jsonArray2.add((JsonElement)a("Server", b1.serverIp(), true));
          jsonArray2.add((JsonElement)a("All spawners mined", b1.allMined() ? "✅ Yes" : "❌ No", false));
          jsonArray2.add((JsonElement)a("Spawners in bag", "" + b1.spawnersInInventory() + " spawners", false));
          if (!b1.threatName().isBlank())
            jsonArray2.add((JsonElement)a("Threat", b1.threatName() + " (" + b1.threatName() + " blocks)", false)); 
          jsonObject2.add("fields", (JsonElement)jsonArray2);
          JsonObject jsonObject3;
          (jsonObject3 = new JsonObject()).addProperty("url", b1.skinRenderUrl());
          jsonObject2.add("thumbnail", (JsonElement)jsonObject3);
          JsonArray jsonArray1;
          (jsonArray1 = new JsonArray()).add((JsonElement)jsonObject2);
          jsonObject1.add("embeds", (JsonElement)jsonArray1);
          String str2;
          URI uRI;
          String str3;
          HttpRequest httpRequest = HttpRequest.newBuilder(((str3 = (uRI = URI.create(str2 = b1.webhook())).getQuery()) == null || str3.isBlank()) ? URI.create(str2 + "?wait=true") : (str3.contains("wait=") ? uRI : URI.create(str2 + "&wait=true"))).timeout(a).header("Content-Type", "application/json").header("Accept", "application/json").header("User-Agent", "Water-CoordSnapper").POST(HttpRequest.BodyPublishers.ofString(jsonObject1.toString())).build();
          try {
            httpResponse = e.send(httpRequest, HttpResponse.BodyHandlers.ofString());
          } catch (Exception exception) {
            WaterClient.a.error("SpawnerProtect webhook request failed", exception);
            throw new IllegalStateException("Webhook request failed", exception);
          } 
          int i;
          if ((i = httpResponse.statusCode()) >= 200 && i < 300) {
            WaterClient.a.info("SpawnerProtect webhook sent");
            return;
          } 
          String str1;
          if ((str1 = httpResponse.body()) != null && !str1.isBlank()) {
            WaterClient.a.warn("SpawnerProtect webhook rejected with status {} and body {}", Integer.valueOf(i), a(str1, 240));
            throw new IllegalStateException("HTTP " + i + ": " + a(str1, 120));
          } 
          WaterClient.a.warn("SpawnerProtect webhook rejected with status {}", Integer.valueOf(i));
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
  
  private static String e() {
    String str;
    class_642 class_642;
    return ((class_642 = mc.method_1558()) == null || class_642.field_3761 == null || class_642.field_3761.isBlank()) ? "Singleplayer" : ((str = a(class_642.field_3761)).isEmpty() ? "Singleplayer" : str);
  }
  
  private static String a(String paramString) {
    int i;
    if ((i = (paramString = (paramString == null) ? "" : paramString.trim().toLowerCase(Locale.ROOT)).indexOf('/')) >= 0)
      paramString = paramString.substring(0, i); 
    if ((i = paramString.indexOf(':')) >= 0)
      paramString = paramString.substring(0, i); 
    return paramString;
  }
  
  private static String b(String paramString) {
    return (paramString == null) ? "" : paramString.trim();
  }
  
  private static String c(String paramString) {
    return (paramString == null || paramString.isBlank()) ? "Steve" : paramString.trim();
  }
  
  private static boolean d(String paramString) {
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
  
  private static String a(String paramString, int paramInt) {
    return (paramString == null) ? "" : (((paramString = paramString.replace('\n', ' ').replace('\r', ' ').trim()).length() <= paramInt) ? paramString : (paramString.substring(0, Math.max(0, paramInt - 3)) + "..."));
  }
  
  private static int f() {
    int i = 0;
    for (byte b = 0; b < mc.field_1724.method_31548().method_5439(); b++) {
      class_1799 class_1799;
      if (!(class_1799 = mc.field_1724.method_31548().method_5438(b)).method_7960() && class_1799.method_31574(class_2246.field_10260.method_8389()))
        i += class_1799.method_7947(); 
    } 
    return i;
  }
  
  private void e(String paramString) {
    if (mc.method_1562() != null && mc.method_1562().method_48296() != null)
      mc.method_1562().method_48296().method_10747((class_2561)class_2561.method_43470(paramString)); 
    setEnabled(false);
  }
  
  private double b(class_2338 paramclass_2338) {
    return mc.field_1724.method_5707(class_243.method_24953((class_2382)paramclass_2338));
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
  
  private static final class a extends Record {
    private final boolean a;
    
    private final boolean b;
    
    private final class_1657 c;
    
    private final double d;
    
    a(boolean param1Boolean1, boolean param1Boolean2, class_1657 param1class_1657, double param1Double) {
      this.a = param1Boolean1;
      this.b = param1Boolean2;
      this.c = param1class_1657;
      this.d = param1Double;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/SpawnerProtect$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/SpawnerProtect$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/SpawnerProtect$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final boolean hasAnyEnemy() {
      return this.a;
    }
    
    public final boolean hasCriticalThreat() {
      return this.b;
    }
    
    public final class_1657 threat() {
      return this.c;
    }
    
    public final double distance() {
      return this.d;
    }
  }
  
  private static final class b extends Record {
    private final String a;
    
    private final String b;
    
    private final String c;
    
    private final int d;
    
    private final String e;
    
    private final String f;
    
    private final String g;
    
    private final int h;
    
    private final boolean i;
    
    private final String j;
    
    private final String k;
    
    private final String l;
    
    private final String m;
    
    b(String param1String1, String param1String2, String param1String3, int param1Int1, String param1String4, String param1String5, String param1String6, int param1Int2, boolean param1Boolean, String param1String7, String param1String8, String param1String9, String param1String10) {
      this.a = param1String1;
      this.b = param1String2;
      this.c = param1String3;
      this.d = param1Int1;
      this.e = param1String4;
      this.f = param1String5;
      this.g = param1String6;
      this.h = param1Int2;
      this.i = param1Boolean;
      this.j = param1String7;
      this.k = param1String8;
      this.l = param1String9;
      this.m = param1String10;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/SpawnerProtect$b;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/SpawnerProtect$b;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/SpawnerProtect$b;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final String webhook() {
      return this.a;
    }
    
    public final String title() {
      return this.b;
    }
    
    public final String description() {
      return this.c;
    }
    
    public final int color() {
      return this.d;
    }
    
    public final String playerName() {
      return this.e;
    }
    
    public final String threatName() {
      return this.f;
    }
    
    public final String distance() {
      return this.g;
    }
    
    public final int spawnersInInventory() {
      return this.h;
    }
    
    public final boolean allMined() {
      return this.i;
    }
    
    public final String serverIp() {
      return this.j;
    }
    
    public final String time() {
      return this.k;
    }
    
    public final String skinRenderUrl() {
      return this.l;
    }
    
    public final String disconnectReason() {
      return this.m;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SpawnerProtect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */