package water.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class OnlineAuth {
  private static final String a = "https://uninflammable-tenisha-tripodic.ngrok-free.dev";
  
  private static final String b = "/verify";
  
  private static final String c = "/activate";
  
  private static final String d = "xK9#mP2$nQ7@wR4&vL6!jT8*yU3^hF5";
  
  private final String e = HWIDGenerator.a();
  
  private final String f = d();
  
  private Path b() {
    String str = (this.f != null) ? this.f.replace("-", "") : "default";
    return Path.of(System.getProperty("user.home"), new String[] { ".waterclient", str + ".cache" });
  }
  
  private Path c() {
    String str = (this.f != null) ? this.f.replace("-", "") : "default";
    return Path.of(System.getProperty("user.home"), new String[] { ".waterclient", str + ".ttl" });
  }
  
  public final boolean a() {
    return true;
  }
  
  private static long a(String paramString) {
    try {
      String str = "\"cacheTtlSeconds\":";
      int i;
      if ((i = paramString.indexOf(str)) == -1)
        return 2592000000L; 
      int j;
      if ((j = paramString.indexOf(",", i + str.length())) == -1)
        j = paramString.indexOf("}", i + str.length()); 
      return (j == -1) ? 2592000000L : (Long.parseLong(paramString.substring(i + str.length(), j).trim()) * 1000L);
    } catch (Exception exception) {
      return 2592000000L;
    } 
  }
  
  private String d() {
    try {
      InputStream inputStream;
      if ((inputStream = getClass().getResourceAsStream("/license.key")) == null) {
        if (inputStream != null)
          inputStream.close(); 
        return null;
      } 
      try {
        String[] arrayOfString;
        int i = (arrayOfString = (new String(inputStream.readAllBytes(), StandardCharsets.UTF_8)).strip().split("\n")).length;
        for (byte b = 0; b < i; b++) {
          String str;
          if (!(str = arrayOfString[b].strip()).isEmpty() && !str.startsWith("#")) {
            String str1 = str;
            if (inputStream != null)
              inputStream.close(); 
            return str1;
          } 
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
    } catch (IOException iOException) {
      d("Init error: " + null.getMessage());
    } 
    return null;
  }
  
  private boolean e() {
    try {
      Path path1 = b();
      Path path2 = c();
      if (!Files.exists(path1, new java.nio.file.LinkOption[0]))
        return false; 
      long l1 = 2592000000L;
      if (Files.exists(path2, new java.nio.file.LinkOption[0]))
        try {
          l1 = Long.parseLong(Files.readString(path2).strip());
        } catch (Exception exception) {} 
      long l2 = Files.getLastModifiedTime(path1, new java.nio.file.LinkOption[0]).toMillis();
      if (System.currentTimeMillis() - l2 > l1)
        return false; 
      String str = Files.readString(path1).strip();
      return b(str);
    } catch (IOException iOException) {
      return false;
    } 
  }
  
  private void a(String paramString, long paramLong) {
    try {
      Path path1 = b();
      Path path2 = c();
      Files.createDirectories(path1.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
      Files.writeString(path1, paramString, new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING });
      Files.writeString(path2, String.valueOf(paramLong), new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING });
      return;
    } catch (IOException iOException) {
      d("Cache error: " + null.getMessage());
      return;
    } 
  }
  
  private static String a(String paramString1, String paramString2) {
    try {
      HttpURLConnection httpURLConnection;
      (httpURLConnection = (HttpURLConnection)(new URL(paramString1)).openConnection()).setRequestMethod("POST");
      httpURLConnection.setDoOutput(true);
      httpURLConnection.setConnectTimeout(6000);
      httpURLConnection.setReadTimeout(6000);
      httpURLConnection.setRequestProperty("Content-Type", "application/json");
      httpURLConnection.setRequestProperty("ngrok-skip-browser-warning", "true");
      httpURLConnection.getOutputStream().write(paramString2.getBytes(StandardCharsets.UTF_8));
      InputStream inputStream;
      if ((inputStream = (InputStream)((httpURLConnection.getResponseCode() >= 400) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream())) == null)
        return null; 
      BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
      try {
        StringBuilder stringBuilder = new StringBuilder();
        String str2;
        while ((str2 = bufferedReader.readLine()) != null)
          stringBuilder.append(str2); 
        String str1 = stringBuilder.toString();
        bufferedReader.close();
        return str1;
      } catch (Throwable throwable) {
        try {
          bufferedReader.close();
        } catch (Throwable throwable1) {
          throwable.addSuppressed(throwable1);
        } 
        throw throwable;
      } 
    } catch (Exception exception) {
      d("Conn err: " + null.getMessage());
      return null;
    } 
  }
  
  private static String b(String paramString1, String paramString2) {
    paramString2 = "\"" + paramString2 + "\":\"";
    int i;
    int j;
    return ((i = paramString1.indexOf(paramString2)) == -1) ? null : (((j = paramString1.indexOf("\"", i + paramString2.length())) == -1) ? null : paramString1.substring(i + paramString2.length(), j));
  }
  
  private boolean b(String paramString) {
    String[] arrayOfString;
    if ((arrayOfString = paramString.split(":")).length != 4)
      return false; 
    String str2 = arrayOfString[0];
    String str3 = arrayOfString[1];
    String str4 = arrayOfString[2];
    String str1 = arrayOfString[3];
    if (!str3.equals(this.e))
      return false; 
    long l = Long.parseLong(str4);
    if (System.currentTimeMillis() / 1000L > l) {
      d("License expired.");
      return false;
    } 
    return c(str2 + ":" + str2 + ":" + str3).equals(str1);
  }
  
  private static String c(String paramString) {
    try {
      Mac mac;
      (mac = Mac.getInstance("HmacSHA256")).init(new SecretKeySpec(d.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      return HexFormat.of().formatHex(mac.doFinal(paramString.getBytes(StandardCharsets.UTF_8)));
    } catch (Exception exception) {
      throw new RuntimeException("HMAC failed", exception);
    } 
  }
  
  private static void d(String paramString) {
    System.out.println("[WaterClient License] " + "[WaterClient License] ");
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\OnlineAuth.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */