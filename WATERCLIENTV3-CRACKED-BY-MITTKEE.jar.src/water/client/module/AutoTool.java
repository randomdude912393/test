package water.client.module;

import com.water.module.Category;
import java.util.Iterator;
import java.util.function.Predicate;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3965;
import net.minecraft.class_7923;
import net.minecraft.class_9285;
import net.minecraft.class_9334;
import water.client.Module;

public final class AutoTool extends Module {
  public AutoTool() {
    super("Auto Tool", Category.MISC);
  }
  
  public final void onTick() {
    byte b;
    if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1761 == null)
      return; 
    if (!mc.field_1690.field_1886.method_1434() || mc.field_1765 == null)
      return; 
    class_239 class_239;
    if ((class_239 = mc.field_1765).method_17783() == class_239.class_240.field_1331 && class_239 instanceof net.minecraft.class_3966) {
      b = -1;
      double d = Double.NEGATIVE_INFINITY;
      for (byte b1 = 0; b1 < 9; b1++) {
        class_1799 class_1799;
        if (!(class_1799 = mc.field_1724.method_31548().method_5438(b1)).method_7960()) {
          class_1799 class_17991;
          class_9285 class_9285 = (class_9285)(class_17991 = class_1799).method_58694(class_9334.field_49636);
          double d2 = 0.0D;
          if (class_9285 != null) {
            Iterator<class_9285.class_9287> iterator = class_9285.comp_2393().iterator();
            while (iterator.hasNext()) {
              class_9285.class_9287 class_9287;
              if ((class_9287 = iterator.next()).comp_2395().toString().contains("attack_damage"))
                d2 += class_9287.comp_2396().comp_2449(); 
            } 
          } 
          String str;
          double d1;
          if ((d1 = (d2 > 0.0D) ? d2 : ((str = class_7923.field_41178.method_10221(class_17991.method_7909()).method_12832()).endsWith("_sword") ? (10.0D + a(str)) : (str.endsWith("_axe") ? (5.0D + a(str)) : 0.0D))) > d) {
            d = d1;
            b = b1;
          } 
        } 
      } 
      if (b != -1)
        a(b); 
      return;
    } 
    if (b.method_17783() == class_239.class_240.field_1332 && b instanceof class_3965) {
      class_2338 class_2338 = ((class_3965)b).method_17777();
      class_2680 class_2680 = mc.field_1687.method_8320(class_2338);
      class_1799 class_1799 = mc.field_1724.method_6047();
      byte b1 = -1;
      double d = -1.0D;
      for (byte b2 = 0; b2 < 9; b2++) {
        double d1;
        if ((d1 = calculateToolEfficiency(mc.field_1724.method_31548().method_5438(b2), class_2680, paramclass_1799 -> true)) > d) {
          d = d1;
          b1 = b2;
        } 
      } 
      if (b1 != -1) {
        double d1 = calculateToolEfficiency(class_1799, class_2680, paramclass_1799 -> true);
        if (d > d1 || !isToolItemStack(class_1799))
          a(b1); 
      } 
    } 
  }
  
  private static void a(int paramInt) {
    if (paramInt < 0 || paramInt > 8)
      return; 
    if (mc.field_1724.method_31548().method_67532() != paramInt)
      mc.field_1724.method_31548().method_61496(paramInt); 
  }
  
  public static double calculateToolEfficiency(class_1799 paramclass_1799, class_2680 paramclass_2680, Predicate<class_1799> paramPredicate) {
    if (!paramPredicate.test(paramclass_1799) || !isToolItemStack(paramclass_1799))
      return -1.0D; 
    boolean bool = class_7923.field_41178.method_10221(paramclass_1799.method_7909()).method_12832().endsWith("_sword");
    return (!paramclass_1799.method_7951(paramclass_2680) && (!bool || (!(paramclass_2680.method_26204() instanceof net.minecraft.class_2211) && !(paramclass_2680.method_26204() instanceof net.minecraft.class_2202))) && (!(paramclass_1799.method_7909() instanceof net.minecraft.class_1820) || !(paramclass_2680.method_26204() instanceof net.minecraft.class_2397)) && !paramclass_2680.method_26164(class_3481.field_15481)) ? -1.0D : (paramclass_1799.method_7924(paramclass_2680) * 1000.0F);
  }
  
  public static boolean isToolItemStack(class_1799 paramclass_1799) {
    return isToolItem(paramclass_1799.method_7909());
  }
  
  public static boolean isToolItem(class_1792 paramclass_1792) {
    String str;
    return (paramclass_1792 instanceof net.minecraft.class_1820) ? true : (((str = class_7923.field_41178.method_10221(paramclass_1792).method_12832()).endsWith("_pickaxe") || str.endsWith("_axe") || str.endsWith("_shovel") || str.endsWith("_hoe") || str.endsWith("_sword")));
  }
  
  private static double a(String paramString) {
    return paramString.startsWith("netherite_") ? 6.0D : (paramString.startsWith("diamond_") ? 5.0D : (paramString.startsWith("iron_") ? 4.0D : (paramString.startsWith("golden_") ? 3.0D : (paramString.startsWith("stone_") ? 2.0D : (paramString.startsWith("wooden_") ? 1.0D : 0.0D)))));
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\AutoTool.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */