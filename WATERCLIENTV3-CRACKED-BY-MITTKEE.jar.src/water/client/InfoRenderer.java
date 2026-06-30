package water.client;

import com.water.module.Category;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import water.client.setting.Setting;
import water.client.util.TimeUtil;

public final class InfoRenderer extends Module {
  private static InfoRenderer a;
  
  private final Setting<Float> d = new Setting("Scale", Float.valueOf(1.0F), Float.valueOf(0.6F), Float.valueOf(2.0F));
  
  private volatile String e = "";
  
  private volatile String f = "";
  
  private volatile boolean g = false;
  
  private volatile boolean h = false;
  
  private volatile long i = 0L;
  
  private volatile long j = 0L;
  
  private volatile long k = 0L;
  
  private ScheduledExecutorService l;
  
  private ExecutorService m;
  
  private File n;
  
  private File o;
  
  private File p;
  
  private static final class_2960 q = class_2960.method_60655("water", "spotify_art");
  
  private class_1043 r = null;
  
  private volatile long s = 0L;
  
  private volatile boolean t = false;
  
  private float u = 0.0F;
  
  private long v = 0L;
  
  private float w = 0.0F;
  
  private long x = 0L;
  
  private volatile boolean y = false;
  
  private final AtomicBoolean z = new AtomicBoolean(false);
  
  private final AtomicInteger A = new AtomicInteger(0);
  
  public InfoRenderer() {
    super("Spotify HUD", Category.CLIENT);
    addSetting(this.d);
    a = this;
  }
  
  public static boolean isActive() {
    return (a != null && a.isEnabled());
  }
  
  public static float getScale() {
    return (a == null) ? 1.0F : ((Float)a.d.getValue()).floatValue();
  }
  
  public static void setScale(float paramFloat) {
    if (a == null)
      return; 
    Object object;
    float f1 = (object = a.d.getMin() instanceof Float) ? ((Float)object).floatValue() : 0.6F;
    float f2 = (object = a.d.getMax() instanceof Float) ? ((Float)object).floatValue() : 2.0F;
    a.d.setValue(Float.valueOf(Math.max(f1, Math.min(f2, paramFloat))));
  }
  
  public static int getCardW() {
    return Math.round(260.0F * getScale());
  }
  
  public static int getCardH() {
    return Math.round(76.0F * getScale());
  }
  
  private static int a(int paramInt) {
    return Math.round(paramInt * getScale());
  }
  
  private static int c() {
    int i = HudRenderer.getElementPos(HudRenderer.a.SPOTIFY_HUD)[0];
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.method_22683() == null)
      return i; 
    int j = Math.max(0, class_310.method_22683().method_4486() - getCardW());
    return Math.max(0, Math.min(i, j));
  }
  
  private static int d() {
    int i = HudRenderer.getElementPos(HudRenderer.a.SPOTIFY_HUD)[1];
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.method_22683() == null)
      return i; 
    int j = Math.max(0, class_310.method_22683().method_4502() - getCardH());
    return Math.max(0, Math.min(i, j));
  }
  
  public final void onEnable() {
    e();
  }
  
  public final void onTick() {
    if (this.l == null || this.l.isShutdown())
      e(); 
  }
  
  private void e() {
    this.u = 0.0F;
    this.w = 0.0F;
    this.v = 0L;
    this.x = 0L;
    this.y = false;
    this.A.set(0);
    f();
    this.p = new File(System.getenv("TEMP"), "water_spotify_art.png");
    Thread thread;
    (thread = new Thread(this::g, "water-spotify-initial-poll")).setDaemon(true);
    thread.start();
    this.l = Executors.newSingleThreadScheduledExecutor(paramRunnable -> {
          (paramRunnable = new Thread(paramRunnable, "water-spotify")).setDaemon(true);
          return (Thread)paramRunnable;
        });
    this.m = Executors.newSingleThreadExecutor(paramRunnable -> {
          (paramRunnable = new Thread(paramRunnable, "water-spotify-ctrl")).setDaemon(true);
          return (Thread)paramRunnable;
        });
    this.l.scheduleAtFixedRate(() -> {
          if (this.A.getAndIncrement() >= 10)
            return; 
          g();
          if (!this.e.isEmpty())
            this.A.set(2147483647); 
        }1000L, 800L, TimeUnit.MILLISECONDS);
    this.l.scheduleAtFixedRate(this::g, 2L, 2L, TimeUnit.SECONDS);
  }
  
  public final void onDisable() {
    if (this.l != null)
      this.l.shutdownNow(); 
    if (this.m != null)
      this.m.shutdownNow(); 
    this.e = "";
    this.f = "";
    this.g = false;
    this.i = 0L;
    this.j = 0L;
    this.k = 0L;
    this.u = 0.0F;
    this.w = 0.0F;
    this.t = false;
    if (this.r != null) {
      try {
        class_310.method_1551().method_1531().method_4615(q);
      } catch (Exception exception) {}
      this.r = null;
    } 
  }
  
  private void f() {
    try {
      this.n = File.createTempFile("water_smtc_poll_", ".ps1");
      this.n.deleteOnExit();
      FileWriter fileWriter = new FileWriter(this.n, StandardCharsets.UTF_8);
      try {
        fileWriter.write("[void][System.Reflection.Assembly]::LoadFile('C:\\Windows\\Microsoft.NET\\Framework64\\v4.0.30319\\System.Runtime.WindowsRuntime.dll')\r\n$null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager,Windows.Media.Control,ContentType=WindowsRuntime]\r\n$g = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -like 'IAsyncOperation*' })[0]\r\nfunction Aw($op,$t){$m=$g.MakeGenericMethod($t);$task=$m.Invoke($null,@($op));$task.GetAwaiter().GetResult()}\r\n$asStreamForRead = [System.IO.WindowsRuntimeStreamExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsStreamForRead' -and $_.GetParameters().Count -eq 1 } | Select-Object -First 1\r\ntry {\r\n  $mgr = Aw([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])\r\n  $s = $mgr.GetCurrentSession()\r\n  if ($s) {\r\n    $p = Aw($s.TryGetMediaPropertiesAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties])\r\n    $tl = $s.GetTimelineProperties()\r\n    $pb = $s.GetPlaybackInfo()\r\n    if ($p.Title) {\r\n      if ($p.Thumbnail -and $asStreamForRead) {\r\n        try {\r\n          $stream = Aw($p.Thumbnail.OpenReadAsync()) ([Windows.Storage.Streams.IRandomAccessStreamWithContentType])\r\n          $netStream = $asStreamForRead.Invoke($null, @($stream))\r\n          $outPath = Join-Path $env:TEMP 'water_spotify_art.png'\r\n          $fs = [System.IO.File]::Create($outPath)\r\n          $netStream.CopyTo($fs)\r\n          $fs.Close()\r\n          $netStream.Close()\r\n        } catch {}\r\n      }\r\n      Write-Output ($p.Artist + '|||' + $p.Title + '|||' + [long]$tl.Position.TotalMilliseconds + '|||' + [long]$tl.EndTime.TotalMilliseconds + '|||' + ($pb.PlaybackStatus.ToString() -eq 'Playing'))\r\n    }\r\n  }\r\n} catch {}\r\n");
        fileWriter.close();
      } catch (Throwable throwable) {
        try {
          fileWriter.close();
        } catch (Throwable throwable1) {
          throwable.addSuppressed(throwable1);
        } 
        throw throwable;
      } 
      this.o = File.createTempFile("water_smtc_ctrl_", ".ps1");
      this.o.deleteOnExit();
      fileWriter = new FileWriter(this.o, StandardCharsets.UTF_8);
      try {
        fileWriter.write("param([string]$action)\r\n[void][System.Reflection.Assembly]::LoadFile('C:\\Windows\\Microsoft.NET\\Framework64\\v4.0.30319\\System.Runtime.WindowsRuntime.dll')\r\n$null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager,Windows.Media.Control,ContentType=WindowsRuntime]\r\n$g = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -like 'IAsyncOperation*' })[0]\r\nfunction Aw($op,$t){$m=$g.MakeGenericMethod($t);$task=$m.Invoke($null,@($op));$task.GetAwaiter().GetResult()}\r\ntry {\r\n  $mgr = Aw([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])\r\n  $s = $mgr.GetCurrentSession()\r\n  if ($s) {\r\n    switch ($action) {\r\n      'next'   { Aw($s.TrySkipNextAsync()) ([bool]) | Out-Null }\r\n      'prev'   { Aw($s.TrySkipPreviousAsync()) ([bool]) | Out-Null }\r\n      'toggle' { Aw($s.TryTogglePlayPauseAsync()) ([bool]) | Out-Null }\r\n      'shuffle' { try { $pb2 = $s.GetPlaybackInfo(); $cur = $pb2.IsShuffleActive; if($cur -ne $null){ Aw($s.TryChangeShuffleActiveAsync(-not $cur)) ([bool]) | Out-Null } } catch {} }\r\n      'repeat' { try { $pb2 = $s.GetPlaybackInfo(); $cur = $pb2.AutoRepeatMode; $next = if($cur -eq [Windows.Media.MediaPlaybackAutoRepeatMode]::None){'Track'} elseif($cur -eq [Windows.Media.MediaPlaybackAutoRepeatMode]::Track){'List'} else{'None'}; Aw($s.TryChangeAutoRepeatModeAsync([Windows.Media.MediaPlaybackAutoRepeatMode]::$next)) ([bool]) | Out-Null } catch {} }\r\n    }\r\n  }\r\n} catch {}\r\n");
        fileWriter.close();
        return;
      } catch (Throwable throwable) {
        try {
          fileWriter.close();
        } catch (Throwable throwable1) {
          throwable.addSuppressed(throwable1);
        } 
        throw throwable;
      } 
    } catch (Exception exception) {
      this.n = null;
      this.o = null;
      return;
    } 
  }
  
  private void g() {
    if (this.n == null || !this.n.exists())
      f(); 
    if (this.n == null) {
      this.y = true;
      return;
    } 
    if (!this.z.compareAndSet(false, true))
      return; 
    try {
      long l1 = System.currentTimeMillis();
      Process process = (new ProcessBuilder(new String[] { "powershell", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-File", this.n.getAbsolutePath() })).redirectErrorStream(true).start();
      String str = null;
      BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));
      try {
        String str1;
        while ((str1 = bufferedReader.readLine()) != null) {
          if ((str1 = str1.trim()).contains("|||")) {
            str = str1;
            break;
          } 
        } 
        bufferedReader.close();
      } catch (Throwable throwable) {
        try {
          bufferedReader.close();
        } catch (Throwable throwable1) {
          throwable.addSuppressed(throwable1);
        } 
        throw throwable;
      } 
      process.waitFor(8L, TimeUnit.SECONDS);
      long l2 = System.currentTimeMillis();
      long l3 = (l1 + l2) / 2L;
      String[] arrayOfString;
      if (str != null && (arrayOfString = str.split("\\|\\|\\|", -1)).length >= 2 && !arrayOfString[1].trim().isEmpty()) {
        String str1 = arrayOfString[1].trim();
        String str2 = arrayOfString[0].trim();
        long l4 = (arrayOfString.length > 2) ? a(arrayOfString[2]) : 0L;
        long l5 = (arrayOfString.length > 3) ? a(arrayOfString[3]) : 0L;
        boolean bool = (arrayOfString.length > 4 && arrayOfString[4].trim().equalsIgnoreCase("True"));
        boolean bool1 = !str1.equals(this.e) ? true : false;
        boolean bool2 = (bool != this.g) ? true : false;
        long l6 = this.g ? (this.i + Math.max(0L, l3 - this.j)) : this.i;
        boolean bool3 = (Math.abs(l4 - l6) > 4000L) ? true : false;
        if (bool1)
          this.w = 0.0F; 
        this.e = str1;
        this.f = str2;
        this.k = l5;
        this.g = bool;
        if (bool1 || bool2 || bool3 || this.j == 0L) {
          this.i = l4;
          this.j = l3;
        } 
        return;
      } 
      return;
    } catch (Exception exception) {
      return;
    } finally {
      this.y = true;
      this.z.set(false);
    } 
  }
  
  private static long a(String paramString) {
    try {
      return Long.parseLong(paramString.trim());
    } catch (Exception exception) {
      return 0L;
    } 
  }
  
  public static void runAction(String paramString) {
    if (a == null || a.m == null || a.o == null)
      return; 
    long l = System.currentTimeMillis();
    if ("repeat".equals(paramString))
      a.h = !a.h; 
    if ("toggle".equals(paramString))
      if (a.g) {
        long l1 = (a.j > 0L) ? Math.max(0L, l - a.j) : 0L;
        a.i += l1;
        a.j = l;
        a.g = false;
      } else {
        a.j = l;
        a.g = true;
      }  
    a.m.submit(() -> {
          try {
            (new ProcessBuilder(new String[] { "powershell", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-File", a.o.getAbsolutePath(), "-action", paramString })).redirectErrorStream(true).start().waitFor(5L, TimeUnit.SECONDS);
            if (a.l != null && !a.l.isShutdown()) {
              Objects.requireNonNull(a);
              a.l.submit(a::g);
            } 
            return;
          } catch (Exception exception) {
            return;
          } 
        });
  }
  
  private static int[] a(int paramInt1, int paramInt2) {
    int i = Math.max(2, a(2));
    int j = 8 + a(3) + 8 + a(5) + i + a(4) + 8 + a(5) + 8;
    int k = (i = (j = (paramInt2 = (paramInt1 += (paramInt2 - j) / 2) + 8 + a(3)) + 8 + a(5)) + i + a(4)) + 8 + a(5);
    return new int[] { paramInt1, paramInt2, j, i, k };
  }
  
  public static boolean handleClick(double paramDouble1, double paramDouble2) {
    if (a == null || !a.isEnabled())
      return false; 
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.field_1772 == null)
      return false; 
    int j = c();
    int k = d();
    int m = getCardW();
    int n = getCardH();
    int i = a(k, n)[4];
    j += m / 2;
    k = a(20);
    m = j - k - a(10);
    n = j + k;
    int i1 = a(5);
    int i2 = a(3);
    k = n + k;
    int[][] arrayOfInt = { { m - i1 - 2, i - i2, a(10) + 2 * i1 + 4, 8 + 2 * i2 }, { j - a(9), i - 4 - i2, a(18) + 2 * i1, 18 + 2 * i2 }, { n - i1 - 2, i - i2, a(10) + 2 * i1 + 4, 8 + 2 * i2 }, { k - i1 - 2, i - 4 - i2, a(20) + 2 * i1, 18 + 2 * i2 } };
    String[] arrayOfString = { "prev", "toggle", "next", "repeat" };
    for (k = 0; k < arrayOfInt.length; k++) {
      int[] arrayOfInt1 = arrayOfInt[k];
      if (paramDouble1 >= arrayOfInt1[0] && paramDouble1 <= (arrayOfInt1[0] + arrayOfInt1[2]) && paramDouble2 >= arrayOfInt1[1] && paramDouble2 <= (arrayOfInt1[1] + arrayOfInt1[3])) {
        runAction(arrayOfString[k]);
        return true;
      } 
    } 
    return false;
  }
  
  public static void renderHud(class_332 paramclass_332) {
    long l3;
    if (a == null || !a.isEnabled())
      return; 
    class_310 class_310;
    if ((class_310 = class_310.method_1551()) == null || class_310.field_1724 == null)
      return; 
    if (class_310.field_1755 instanceof com.water.gui.ClickGUI)
      return; 
    if (class_310.method_53526().method_53536())
      return; 
    long l1 = System.nanoTime();
    float f2 = (a.v == 0L) ? 0.016F : Math.min(0.1F, (float)(l1 - a.v) / 1.0E9F);
    a.v = l1;
    a.u += (1.0F - a.u) * (1.0F - (float)Math.exp((-12.0F * f2)));
    float f1;
    if ((f1 = a.u) < 0.01F)
      return; 
    InfoRenderer infoRenderer;
    if ((infoRenderer = a).p != null && infoRenderer.p.exists()) {
      long l = infoRenderer.p.lastModified();
      if (infoRenderer.p.length() >= 200L && (l != infoRenderer.s || infoRenderer.r == null))
        try {
          byte[] arrayOfByte = Files.readAllBytes(infoRenderer.p.toPath());
          ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(arrayOfByte);
          try {
            class_1011 class_1011 = class_1011.method_4309(byteArrayInputStream);
            if (infoRenderer.r != null)
              try {
                class_310.method_1551().method_1531().method_4615(q);
              } catch (Exception exception) {} 
            infoRenderer.r = new class_1043(() -> "spotify_art", class_1011);
            class_310.method_1551().method_1531().method_4616(q, (class_1044)infoRenderer.r);
            infoRenderer.s = l;
            infoRenderer.t = true;
            byteArrayInputStream.close();
          } catch (Throwable throwable) {
            try {
              byteArrayInputStream.close();
            } catch (Throwable throwable1) {
              throwable.addSuppressed(throwable1);
            } 
            throw throwable;
          } 
        } catch (Exception exception) {} 
    } 
    int j = getCardW();
    int m = getCardH();
    int i1 = a(52);
    int i3 = a(8);
    int i4 = c() + Math.round((1.0F - f1) * -(j + a(20)));
    int i5 = d();
    class_327 class_327 = class_310.field_1772;
    int i6 = ConfigSerializer.getAccentARGB();
    int i7 = b(ConfigSerializer.getBackgroundColor().getRGB() & 0xFFFFFF, (int)(60.0F * f1));
    int i8 = b(i6 & 0xFFFFFF, (int)(80.0F * f1));
    int i9 = b(1448998, (int)(80.0F * f1));
    int i10 = b(16777215, (int)(255.0F * f1));
    int i11 = b(9083818, (int)(200.0F * f1));
    int i12 = b(16777215, (int)(40.0F * f1));
    int i13 = b(13421772, (int)(180.0F * f1));
    b(13421772, (int)(220.0F * f1));
    int i14 = b(i6 & 0xFFFFFF, (int)(160.0F * f1));
    float f3 = 8.0F * getScale();
    TimeUtil.drawRoundedRect(paramclass_332, i4, i5, j, m, f3, i7, false);
    TimeUtil.drawOutline(paramclass_332, i4, i5, j, m, f3, 1.0F, i8, false);
    i7 = i4 + i3;
    i8 = i5 + (m - i1) / 2;
    if (a.t) {
      i9 = Math.max(0, Math.min(255, (int)(255.0F * f1))) << 24 | 0xFFFFFF;
      TimeUtil.drawTexture(paramclass_332, i7, i8, i1, q, i9, 2.0F * getScale(), false);
    } else {
      TimeUtil.drawRoundedRect(paramclass_332, i7, i8, i1, i1, 2.0F * getScale(), i9, false);
      String str = "♫";
      int i16 = class_327.method_1727(str);
      paramclass_332.method_51433(class_327, str, i7 + (i1 - i16) / 2, i8 + (i1 - 9) / 2, i14, false);
    } 
    i9 = i7 + i1 + i3;
    int i15 = Math.max(20, i4 + j - i3 - i9);
    int[] arrayOfInt;
    i1 = (arrayOfInt = a(i5, m))[0];
    i3 = arrayOfInt[1];
    i5 = arrayOfInt[2];
    i7 = arrayOfInt[3];
    int k = arrayOfInt[4];
    i8 = Math.max(2, a(2));
    String str3;
    if (!(str3 = !a.y ? "" : (a.e.isEmpty() ? "No track" : a.e)).isEmpty()) {
      int i16;
      if ((i16 = class_327.method_1727(str3)) > i15) {
        long l = System.nanoTime();
        float f = (a.x == 0L) ? 0.0F : Math.min(0.1F, (float)(l - a.x) / 1.0E9F);
        a.x = l;
        a.w += 28.0F * f;
        if (a.w > (i16 + 18))
          a.w = 0.0F; 
        int i17 = (int)a.w;
        paramclass_332.method_44379(i9, i1 - 1, i9 + i15, i1 + 10);
        paramclass_332.method_51433(class_327, str3, i9 - i17, i1, i10, false);
        paramclass_332.method_51433(class_327, str3, i9 - i17 + i16 + 18, i1, i10, false);
        paramclass_332.method_44380();
      } else {
        a.w = 0.0F;
        paramclass_332.method_51433(class_327, str3, i9, i1, i10, false);
      } 
    } 
    if (!a.f.isEmpty())
      paramclass_332.method_51433(class_327, class_327.method_27523(a.f, i15), i9, i3, i11, false); 
    TimeUtil.drawRoundedRect(paramclass_332, i9, i5, i15, i8, i8 / 2.0F, i12, false);
    long l2 = System.currentTimeMillis();
    if (a.g && a.j > 0L) {
      long l = Math.max(0L, l2 - a.j);
      l3 = a.i + l;
      if (a.k > 0L)
        l3 = Math.min(a.k, l3); 
    } else {
      l3 = a.i;
    } 
    if (a.k > 0L && l3 > 0L) {
      float f = Math.min(1.0F, (float)l3 / (float)a.k);
      int i16 = Math.max(i8, Math.round(i15 * f));
      int i17 = Math.max(0, Math.min(255, (int)(200.0F * f1))) << 24 | i6 & 0xFFFFFF;
      TimeUtil.drawRoundedRect(paramclass_332, i9, i5, i16, i8, i8 / 2.0F, i17, false);
    } 
    long l4 = l3 / 1000L;
    long l5 = a.k / 1000L;
    String str1 = a(l4);
    String str2 = (l5 > 0L) ? a(l5) : "--:--";
    paramclass_332.method_51433(class_327, str1, i9, i7, i13, false);
    paramclass_332.method_51433(class_327, str2, i9 + i15 - class_327.method_1727(str2), i7, i13, false);
    j = i4 + j / 2;
    int n = a(20);
    int i2 = j - n - a(10);
    i4 = j + n;
    i5 = Math.max(0, Math.min(255, (int)(255.0F * f1))) << 24 | i6 & 0xFFFFFF;
    i7 = Math.max(0, Math.min(255, (int)(160.0F * f1))) << 24 | 0xAAAAAA;
    int i = Math.max(0, Math.min(255, (int)(220.0F * f1))) << 24 | i6 & 0xFFFFFF;
    n = i4 + n;
    i8 = k;
    i = a.h ? i : i7;
    paramclass_332.method_25294(i2, i8, i2 + 2, i8 + 9, i7);
    for (i9 = 0; i9 < 5; i9++)
      paramclass_332.method_25294(i2 + 2 + 4 - i9, i8 + i9, i2 + 2 + 4 - i9 + 2, i8 + 9 - i9, i7); 
    for (i9 = 0; i9 < 5; i9++)
      paramclass_332.method_25294(i4 + i9, i8 + i9, i4 + i9 + 2, i8 + 9 - i9, i7); 
    paramclass_332.method_25294(i4 + 8, i8, i4 + 10, i8 + 9, i7);
    i9 = 0x3C000000 | i6 & 0xFFFFFF;
    TimeUtil.drawRoundedRect(paramclass_332, (j - 10), (k - 5), 20.0F, 20.0F, 10.0F, i9, false);
    if (a.g) {
      paramclass_332.method_25294(j - 4, k - 1, j - 1, k + 9, i5);
      paramclass_332.method_25294(j + 1, k - 1, j + 4, k + 9, i5);
    } else {
      for (i2 = 0; i2 < 5; i2++)
        paramclass_332.method_25294(j - 3 + i2, k + i2, j - 1 + i2, k + 9 - i2, i5); 
    } 
    class_5250 class_5250 = class_2561.method_43470("REP");
    paramclass_332.method_51439(class_327, (class_2561)class_5250, n - 2, i8 + 1, i, false);
    if (a.h)
      paramclass_332.method_25294(n + 4, i8 + 10, n + 6, i8 + 12, i); 
  }
  
  private static String a(long paramLong) {
    return String.format("%d:%02d", new Object[] { Long.valueOf(paramLong / 60L), Long.valueOf(paramLong % 60L) });
  }
  
  private static int b(int paramInt1, int paramInt2) {
    return Math.max(0, Math.min(255, paramInt2)) << 24 | paramInt1 & 0xFFFFFF;
  }
  
  public static String a() {
    return "T";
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\InfoRenderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */