package water.client.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.water.module.Category;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_10538;
import net.minecraft.class_12079;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import water.client.Module;
import water.client.setting.Setting;

public final class SkinChanger extends Module {
  private static final Duration a = Duration.ofSeconds(10L);
  
  private static final HttpClient d = HttpClient.newBuilder().connectTimeout(a).followRedirects(HttpClient.Redirect.NORMAL).build();
  
  private static volatile class_8685 e;
  
  private static volatile class_12079.class_12081 f;
  
  private final Setting<String> g = new Setting("Player Name", "");
  
  private final AtomicInteger h = new AtomicInteger();
  
  private class_10538 i;
  
  private String j = "";
  
  private String k = "";
  
  private long l;
  
  public SkinChanger() {
    super("SkinChanger", Category.MISC);
    addSetting(this.g);
  }
  
  public final void onEnable() {
    super.onEnable();
    this.j = e((String)this.g.getValue());
    this.k = "";
    this.l = System.currentTimeMillis();
    if (this.j.isEmpty()) {
      a();
      return;
    } 
    a(this.j);
  }
  
  public final void onDisable() {
    super.onDisable();
    this.h.incrementAndGet();
    this.k = "";
    a();
  }
  
  public final void onTick() {
    String str;
    if (!Objects.equals(str = e((String)this.g.getValue()), this.j)) {
      this.j = str;
      this.l = System.currentTimeMillis();
      return;
    } 
    if (str.isEmpty()) {
      if (e != null || f != null) {
        this.k = "";
        a();
      } 
      return;
    } 
    if (!Objects.equals(str, this.k) && System.currentTimeMillis() - this.l >= 600L)
      a(str); 
  }
  
  public static class_8685 getOverrideSkin(UUID paramUUID) {
    // Byte code:
    //   0: getstatic water/client/module/SkinChanger.e : Lnet/minecraft/class_8685;
    //   3: ifnull -> 10
    //   6: aload_0
    //   7: ifnonnull -> 12
    //   10: aconst_null
    //   11: areturn
    //   12: getstatic water/client/module/SkinChanger.mc : Lnet/minecraft/class_310;
    //   15: ifnull -> 60
    //   18: getstatic water/client/module/SkinChanger.mc : Lnet/minecraft/class_310;
    //   21: getfield field_1724 : Lnet/minecraft/class_746;
    //   24: ifnull -> 39
    //   27: getstatic water/client/module/SkinChanger.mc : Lnet/minecraft/class_310;
    //   30: getfield field_1724 : Lnet/minecraft/class_746;
    //   33: invokevirtual method_5667 : ()Ljava/util/UUID;
    //   36: goto -> 61
    //   39: getstatic water/client/module/SkinChanger.mc : Lnet/minecraft/class_310;
    //   42: invokevirtual method_1548 : ()Lnet/minecraft/class_320;
    //   45: ifnull -> 60
    //   48: getstatic water/client/module/SkinChanger.mc : Lnet/minecraft/class_310;
    //   51: invokevirtual method_1548 : ()Lnet/minecraft/class_320;
    //   54: invokevirtual method_44717 : ()Ljava/util/UUID;
    //   57: goto -> 61
    //   60: aconst_null
    //   61: dup
    //   62: astore_1
    //   63: ifnull -> 78
    //   66: aload_1
    //   67: aload_0
    //   68: invokevirtual equals : (Ljava/lang/Object;)Z
    //   71: ifeq -> 78
    //   74: getstatic water/client/module/SkinChanger.e : Lnet/minecraft/class_8685;
    //   77: areturn
    //   78: aconst_null
    //   79: areturn
  }
  
  private void a(String paramString) {
    this.k = paramString;
    int i = this.h.incrementAndGet();
    CompletableFuture.supplyAsync(() -> b(paramString), class_156.method_27958().method_64116("skinchanger-lookup")).thenCompose(paramb -> {
          SkinChanger skinChanger;
          if ((skinChanger = this).i == null) {
            Objects.requireNonNull(mc);
            skinChanger.i = new class_10538(mc.method_1487(), mc.method_1531(), mc::execute);
          } 
          b b1;
          String str;
          if ((str = (b1 = paramb).playerName().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_]", "")).isEmpty())
            str = "player"; 
          UUID uUID = paramb.uuid();
          return skinChanger.i.method_65861(class_2960.method_60655("water", "skins/" + str + "_" + b1.uuid().toString().replace("-", "")), mc.field_1697.toPath().resolve("water-cache").resolve("skins").resolve(uUID.toString().replace("-", "") + ".png"), paramb.textureUrl(), true).thenApply(());
        }).whenComplete((parama, paramThrowable) -> mc.execute(()));
  }
  
  private static b b(String paramString) {
    try {
      JsonObject jsonObject;
      String str;
      if ((jsonObject = c("https://api.mojang.com/users/profiles/minecraft/" + URLEncoder.encode(str = paramString, StandardCharsets.UTF_8))) == null)
        jsonObject = c("https://api.minecraftservices.com/minecraft/profile/lookup/name/" + URLEncoder.encode(str, StandardCharsets.UTF_8)); 
      if (jsonObject == null || !jsonObject.has("id"))
        throw new IOException("Player not found"); 
      UUID uUID;
      if ((jsonObject = c("https://sessionserver.mojang.com/session/minecraft/profile/" + (uUID = UUID.fromString(jsonObject.get("id").getAsString().replace("-", "").replaceFirst("(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)", "$1-$2-$3-$4-$5"))).toString().replace("-", ""))) == null || !jsonObject.has("properties"))
        throw new IOException("Skin profile not found"); 
      Iterator<JsonElement> iterator = jsonObject.getAsJsonArray("properties").iterator();
      while (iterator.hasNext()) {
        JsonObject jsonObject1 = jsonElement.getAsJsonObject();
        String str1 = "name";
        JsonElement jsonElement;
        JsonObject jsonObject2;
        if ((jsonElement = iterator.next()).isJsonObject() && "textures".equalsIgnoreCase((jsonObject2 = jsonObject1).has(str1) ? jsonObject2.get(str1).getAsString() : "") && jsonObject1.has("value")) {
          JsonObject jsonObject3;
          if ((jsonObject3 = (JsonObject)(((jsonObject3 = JsonParser.parseString(new String(Base64.getDecoder().decode(jsonObject1.get("value").getAsString()), StandardCharsets.UTF_8)).getAsJsonObject().getAsJsonObject("textures")) != null) ? jsonObject3.getAsJsonObject("SKIN") : null)) != null && jsonObject3.has("url")) {
            String str2;
            jsonObject1 = null;
            if ((jsonObject2 = jsonObject3.getAsJsonObject("metadata")) != null && jsonObject2.has("model"))
              str2 = jsonObject2.get("model").getAsString(); 
            class_7920 class_7920 = "slim".equalsIgnoreCase(str2) ? class_7920.field_41122 : class_7920.field_41123;
            c c = new c(jsonObject3.get("url").getAsString(), class_7920);
            return new b(paramString, uUID, c.textureUrl(), c.skinType());
          } 
          break;
        } 
      } 
      throw new IOException("No usable skin texture found");
    } catch (InterruptedException interruptedException) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("Request interrupted", interruptedException);
    } catch (IOException iOException) {
      throw new IllegalStateException(iOException.getMessage(), iOException);
    } 
  }
  
  private static JsonObject c(String paramString) {
    HttpRequest httpRequest = HttpRequest.newBuilder(URI.create(paramString)).timeout(a).header("Accept", "application/json").header("User-Agent", "Water-SkinChanger").GET().build();
    HttpResponse<String> httpResponse;
    int i;
    if ((i = (httpResponse = d.send(httpRequest, HttpResponse.BodyHandlers.ofString())).statusCode()) == 404 || i == 204)
      return null; 
    if (i < 200 || i >= 300)
      throw new IOException("HTTP " + i); 
    String str;
    return ((str = httpResponse.body()) == null || str.isBlank()) ? null : JsonParser.parseString(str).getAsJsonObject();
  }
  
  private static synchronized void a(class_12079.class_12081 paramclass_12081, class_7920 paramclass_7920) {
    a(f);
    f = paramclass_12081;
    e = class_8685.method_74884(paramclass_12081, null, null, paramclass_7920);
  }
  
  private static synchronized void a() {
    a(f);
    f = null;
    e = null;
  }
  
  private static void a(class_12079.class_12081 paramclass_12081) {
    if (paramclass_12081 == null || mc == null)
      return; 
    try {
      mc.method_1531().method_4615(paramclass_12081.comp_3627());
    } catch (Throwable throwable) {}
    try {
      if (!paramclass_12081.comp_3626().equals(paramclass_12081.comp_3627()))
        mc.method_1531().method_4615(paramclass_12081.comp_3626()); 
      return;
    } catch (Throwable throwable) {
      return;
    } 
  }
  
  private static void d(String paramString) {
    if (mc == null || mc.field_1705 == null)
      return; 
    try {
      mc.field_1705.method_1743().method_1812((class_2561)class_2561.method_43470("[SkinChanger] " + paramString));
      return;
    } catch (Throwable throwable) {
      return;
    } 
  }
  
  private static String e(String paramString) {
    return (paramString == null) ? "" : paramString.trim();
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
  
  private static final class c extends Record {
    private final String a;
    
    private final class_7920 b;
    
    c(String param1String, class_7920 param1class_7920) {
      this.a = param1String;
      this.b = param1class_7920;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/SkinChanger$c;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/SkinChanger$c;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/SkinChanger$c;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final String textureUrl() {
      return this.a;
    }
    
    public final class_7920 skinType() {
      return this.b;
    }
  }
  
  private static final class b extends Record {
    private final String a;
    
    private final UUID b;
    
    private final String c;
    
    private final class_7920 d;
    
    b(String param1String1, UUID param1UUID, String param1String2, class_7920 param1class_7920) {
      this.a = param1String1;
      this.b = param1UUID;
      this.c = param1String2;
      this.d = param1class_7920;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/SkinChanger$b;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/SkinChanger$b;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/SkinChanger$b;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final String playerName() {
      return this.a;
    }
    
    public final UUID uuid() {
      return this.b;
    }
    
    public final String textureUrl() {
      return this.c;
    }
    
    public final class_7920 skinType() {
      return this.d;
    }
  }
  
  private static final class a extends Record {
    private final SkinChanger.b a;
    
    private final class_12079.class_12081 b;
    
    a(SkinChanger.b param1b, class_12079.class_12081 param1class_12081) {
      this.a = param1b;
      this.b = param1class_12081;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lwater/client/module/SkinChanger$a;)Ljava/lang/String;
      //   6: areturn
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lwater/client/module/SkinChanger$a;)I
      //   6: ireturn
    }
    
    public final boolean equals(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lwater/client/module/SkinChanger$a;Ljava/lang/Object;)Z
      //   7: ireturn
    }
    
    public final SkinChanger.b lookup() {
      return this.a;
    }
    
    public final class_12079.class_12081 textureAsset() {
      return this.b;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SkinChanger.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */