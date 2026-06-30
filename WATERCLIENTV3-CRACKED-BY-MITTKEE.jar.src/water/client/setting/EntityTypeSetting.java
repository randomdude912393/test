package water.client.setting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1299;
import net.minecraft.class_1311;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class EntityTypeSetting extends Setting<Set<class_1299<?>>> {
  private final List<class_1299<?>> a = class_7923.field_41177.method_10220().filter(EntityTypeSetting::a).sorted(Comparator.comparing(this::getDisplayName, String.CASE_INSENSITIVE_ORDER)).toList();
  
  private long b;
  
  private static final boolean c = b();
  
  public EntityTypeSetting(String paramString, class_1299<?>... paramVarArgs) {
    super(paramString, linkedHashSet);
  }
  
  private static boolean a(class_1299<?> paramclass_1299) {
    class_1311 class_1311;
    return ((class_1311 = paramclass_1299.method_5891()) == class_1311.field_6302 || class_1311 == class_1311.field_6294 || class_1311 == class_1311.field_6303 || class_1311 == class_1311.field_34447 || class_1311 == class_1311.field_30092 || class_1311 == class_1311.field_6300 || class_1311 == class_1311.field_24460);
  }
  
  public final void setValue(Set<class_1299<?>> paramSet) {
    LinkedHashSet<class_1299> linkedHashSet = new LinkedHashSet();
    if (paramSet != null) {
      Iterator<class_1299<?>> iterator = paramSet.iterator();
      while (iterator.hasNext()) {
        class_1299 class_1299;
        if ((class_1299 = iterator.next()) != null)
          linkedHashSet.add(class_1299); 
      } 
    } 
    super.setValue(linkedHashSet);
    this.b++;
  }
  
  public final boolean contains(class_1299<?> paramclass_1299) {
    return (paramclass_1299 != null && ((Set)getValue()).contains(paramclass_1299));
  }
  
  public final void toggle(class_1299<?> paramclass_1299) {
    if (paramclass_1299 == null)
      return; 
    LinkedHashSet<class_1299<?>> linkedHashSet;
    if (!(linkedHashSet = new LinkedHashSet<>((Collection)getValue())).add(paramclass_1299))
      linkedHashSet.remove(paramclass_1299); 
    setValue(linkedHashSet);
  }
  
  public final void clear() {
    if (((Set)getValue()).isEmpty())
      return; 
    setValue(Collections.emptySet());
  }
  
  public final int size() {
    return ((Set)getValue()).size();
  }
  
  public final long getVersion() {
    return this.b;
  }
  
  public final Set<class_1299<?>> getSelectedMobs() {
    return Collections.unmodifiableSet((Set<? extends class_1299<?>>)getValue());
  }
  
  public final List<class_1299<?>> getAvailableMobs() {
    return this.a;
  }
  
  public final List<class_1299<?>> filter(String paramString) {
    if ((paramString = (paramString == null) ? "" : paramString.trim().toLowerCase(Locale.ROOT)).isEmpty())
      return this.a; 
    ArrayList<class_1299<?>> arrayList = new ArrayList();
    for (class_1299<?> class_1299 : this.a) {
      String str1 = getDisplayName(class_1299).toLowerCase(Locale.ROOT);
      class_2960 class_2960;
      String str2 = ((class_2960 = class_7923.field_41177.method_10221(class_1299)) == null) ? "" : class_2960.toString().toLowerCase(Locale.ROOT);
      if (str1.contains(paramString) || str2.contains(paramString))
        arrayList.add(class_1299); 
    } 
    return arrayList;
  }
  
  public final String getDisplayName(class_1299<?> paramclass_1299) {
    try {
      return paramclass_1299.method_5897().getString();
    } catch (Exception exception) {
      class_2960 class_2960;
      return ((class_2960 = class_7923.field_41177.method_10221(paramclass_1299)) == null) ? "Mob" : class_2960.method_12832();
    } 
  }
  
  public final String getSummary() {
    if (((Set)getValue()).isEmpty())
      return "None"; 
    class_1299<?> class_1299 = ((Set<class_1299>)getValue()).iterator().next();
    String str = getDisplayName(class_1299);
    int i;
    return ((i = ((Set)getValue()).size() - 1) > 0) ? (str + " +" + str) : str;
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\setting\EntityTypeSetting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */