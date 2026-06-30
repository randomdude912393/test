package water.client.module;

import com.water.module.Category;
import java.awt.Color;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1923;
import net.minecraft.class_1935;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import water.client.ClickGUIManager;
import water.client.Module;
import water.client.setting.Setting;
import water.client.util.ShaderUtil;

public final class ActivityDebug extends Module {
  private final Setting<Float> a = new Setting("y-level", Float.valueOf(16.0F), Float.valueOf(-64.0F), Float.valueOf(320.0F));
  
  private final Setting<Boolean> d = new Setting("Notification", Boolean.FALSE);
  
  private final Set<class_1923> e = Collections.newSetFromMap(new ConcurrentHashMap<>());
  
  private final Map<Long, Long> f = new ConcurrentHashMap<>();
  
  private static final Color g = new Color(255, 220, 0, 180);
  
  private static final Color h = new Color(255, 220, 0, 255);
  
  private final Map<Class<?>, List<Field>> i = new ConcurrentHashMap<>();
  
  private final Map<Class<?>, List<Field>> j = new ConcurrentHashMap<>();
  
  private final Map<Class<?>, List<Field>> k = new ConcurrentHashMap<>();
  
  private final Map<Class<?>, List<Field>> l = new ConcurrentHashMap<>();
  
  private final ThreadLocal<Set<Integer>> m = ThreadLocal.withInitial(() -> Collections.newSetFromMap(new ConcurrentHashMap<>()));
  
  private static final boolean n = a();
  
  public ActivityDebug() {
    super("ActivityDebug", Category.DONUT);
    addSetting(this.a);
    addSetting(this.d);
  }
  
  public final void onDisable() {
    this.e.clear();
    this.f.clear();
    this.i.clear();
    this.j.clear();
    this.k.clear();
    this.l.clear();
  }
  
  public final void onPacketReceive(class_2596<?> paramclass_2596) {
    class_2338 class_2338;
    if (paramclass_2596 instanceof class_2637) {
      ((class_2637)paramclass_2596).method_30621((paramclass_2338, paramclass_2680) -> a(paramclass_2338.method_10263(), paramclass_2338.method_10264(), paramclass_2338.method_10260()));
      return;
    } 
    if (paramclass_2596 instanceof class_2626) {
      class_2338 = ((class_2626)paramclass_2596).method_11309();
      a(class_2338.method_10263(), class_2338.method_10264(), class_2338.method_10260());
      return;
    } 
    ((Set)this.m.get()).clear();
    a(class_2338, 0);
  }
  
  private void a(Object paramObject, int paramInt) {
    if (paramObject == null || paramInt > 3)
      return; 
    int i = System.identityHashCode(paramObject);
    if (!((Set<Integer>)this.m.get()).add(Integer.valueOf(i)))
      return; 
    Class<?> clazz = paramObject.getClass();
    this.k.computeIfAbsent(clazz, paramClass -> a(paramClass, class_2338.class));
    this.l.computeIfAbsent(clazz, paramClass -> a(paramClass, class_243.class));
    this.i.computeIfAbsent(clazz, paramClass -> a(paramClass, double.class));
    this.j.computeIfAbsent(clazz, paramClass -> {
          ArrayList<Field> arrayList = new ArrayList();
          while (paramClass != null && paramClass != Object.class) {
            Field[] arrayOfField;
            int i = (arrayOfField = paramClass.getDeclaredFields()).length;
            for (byte b = 0; b < i; b++) {
              Field field;
              if (!Modifier.isStatic((field = arrayOfField[b]).getModifiers()) && !field.getType().isPrimitive() && !field.getType().getName().startsWith("java.") && !field.getType().isEnum()) {
                field.setAccessible(true);
                arrayList.add(field);
              } 
            } 
            paramClass = (Class)paramClass.getSuperclass();
          } 
          return arrayList;
        });
    for (Field field : this.k.get(clazz)) {
      try {
        class_2338 class_2338;
        if ((class_2338 = (class_2338)field.get(paramObject)) != null)
          a(class_2338.method_10263(), class_2338.method_10264(), class_2338.method_10260()); 
      } catch (Exception exception) {}
    } 
    for (Field field : this.l.get(clazz)) {
      try {
        class_243 class_243;
        if ((class_243 = (class_243)field.get(paramObject)) != null)
          a(class_243.field_1352, class_243.field_1351, class_243.field_1350); 
      } catch (Exception exception) {}
    } 
    List<Field> list;
    if ((list = this.i.get(clazz)).size() >= 3)
      try {
        double d1 = ((Field)list.get(0)).getDouble(paramObject);
        double d2 = ((Field)list.get(1)).getDouble(paramObject);
        double d3 = ((Field)list.get(2)).getDouble(paramObject);
        if (Math.abs(d1) < 3.0E7D && Math.abs(d3) < 3.0E7D && d2 > -2048.0D && d2 < 2048.0D)
          a(d1, d2, d3); 
      } catch (Exception exception) {} 
    for (Field field : this.j.get(clazz)) {
      try {
        Object object;
        if ((object = field.get(paramObject)) != null)
          a(object, paramInt + 1); 
      } catch (Exception exception) {}
    } 
  }
  
  private static List<Field> a(Class<?> paramClass1, Class<?> paramClass2) {
    ArrayList<Field> arrayList = new ArrayList();
    while (paramClass1 != null && paramClass1 != Object.class) {
      Field[] arrayOfField;
      int i = (arrayOfField = paramClass1.getDeclaredFields()).length;
      for (byte b = 0; b < i; b++) {
        Field field;
        if (!Modifier.isStatic((field = arrayOfField[b]).getModifiers()) && field.getType() == paramClass2) {
          field.setAccessible(true);
          arrayList.add(field);
        } 
      } 
      paramClass1 = paramClass1.getSuperclass();
    } 
    return arrayList;
  }
  
  private void a(double paramDouble1, double paramDouble2, double paramDouble3) {
    if (mc.field_1724 != null && mc.field_1724.method_23318() < 0.0D)
      return; 
    if (paramDouble2 <= ((Float)this.a.getValue()).floatValue()) {
      class_1923 class_1923 = new class_1923((int)Math.floor(paramDouble1) >> 4, (int)Math.floor(paramDouble3) >> 4);
      if (this.e.add(class_1923))
        a(class_1923, paramDouble2); 
    } 
  }
  
  private void a(class_1923 paramclass_1923, double paramDouble) {
    if (!((Boolean)this.d.getValue()).booleanValue() || mc.field_1724 == null || mc.field_1687 == null)
      return; 
    long l1 = paramclass_1923.method_8324();
    long l2 = System.currentTimeMillis();
    long l3 = ((Long)this.f.getOrDefault(Long.valueOf(l1), Long.valueOf(0L))).longValue();
    if (l2 - l3 < 1250L)
      return; 
    this.f.put(Long.valueOf(l1), Long.valueOf(l2));
    ClickGUIManager.INSTANCE.push("Activity detected", "Chunk " + paramclass_1923.field_9181 + ", " + paramclass_1923.field_9180 + "  Y " + (int)Math.floor(paramDouble), new class_1799((class_1935)class_1802.field_8251), h.getRGB());
    mc.field_1687.method_43128((class_1297)mc.field_1724, mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321(), class_3417.field_14627, class_3419.field_15250, 0.6F, 1.05F);
  }
  
  public final void onRender(class_4587 paramclass_4587, float paramFloat) {
    if (mc.field_1687 == null)
      return; 
    class_4184 class_4184;
    if ((class_4184 = ShaderUtil.getCamera()) == null)
      return; 
    class_243 class_243 = ShaderUtil.getCameraPos(class_4184);
    double d = Math.max(mc.field_1687.method_31607(), Math.min(57.0D, mc.field_1687.method_31600()));
    ShaderUtil.b b = ShaderUtil.beginWorldBatch(paramclass_4587);
    Iterator<class_1923> iterator = this.e.iterator();
    while (iterator.hasNext()) {
      class_1923 class_1923;
      if (ShaderUtil.isWorldBoxVisible((class_1923 = iterator.next()).method_8326(), 57.0D, class_1923.method_8328(), class_1923.method_8327(), 57.05D, class_1923.method_8329())) {
        double d1 = class_1923.method_8326() - class_243.field_1352;
        double d2 = class_1923.method_8328() - class_243.field_1350;
        double d3 = d - class_243.field_1351;
        double d4 = d1 + 16.0D;
        double d5 = d3 + 0.05D;
        double d6 = d2 + 16.0D;
        b.renderFilledBox(d1, d3, d2, d4, d5, d6, g);
      } 
    } 
    b.flush();
  }
  
  private static boolean a() {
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\ActivityDebug.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */