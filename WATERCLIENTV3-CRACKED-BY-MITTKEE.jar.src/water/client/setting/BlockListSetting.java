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
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class BlockListSetting extends Setting<Set<class_2248>> {
  private final List<class_2248> a;
  
  private long b;
  
  public BlockListSetting(String paramString, class_2248... paramVarArgs) {
    super(paramString, linkedHashSet);
    this.a = class_7923.field_41175.method_10220().filter(paramclass_2248 -> (paramclass_2248 != class_2246.field_10124)).sorted(Comparator.comparing(this::getDisplayName, String.CASE_INSENSITIVE_ORDER)).toList();
  }
  
  public final void setValue(Set<class_2248> paramSet) {
    LinkedHashSet<class_2248> linkedHashSet = new LinkedHashSet();
    if (paramSet != null) {
      Iterator<class_2248> iterator = paramSet.iterator();
      while (iterator.hasNext()) {
        class_2248 class_2248;
        if ((class_2248 = iterator.next()) != null && class_2248 != class_2246.field_10124)
          linkedHashSet.add(class_2248); 
      } 
    } 
    super.setValue(linkedHashSet);
    this.b++;
  }
  
  public final boolean contains(class_2248 paramclass_2248) {
    return (paramclass_2248 != null && ((Set)getValue()).contains(paramclass_2248));
  }
  
  public final void toggle(class_2248 paramclass_2248) {
    if (paramclass_2248 == null || paramclass_2248 == class_2246.field_10124)
      return; 
    LinkedHashSet<class_2248> linkedHashSet;
    if (!(linkedHashSet = new LinkedHashSet<>((Collection)getValue())).add(paramclass_2248))
      linkedHashSet.remove(paramclass_2248); 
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
  
  public final Set<class_2248> getSelectedBlocks() {
    return Collections.unmodifiableSet((Set<? extends class_2248>)getValue());
  }
  
  public final List<class_2248> getAvailableBlocks() {
    return this.a;
  }
  
  public final List<class_2248> filter(String paramString) {
    if ((paramString = (paramString == null) ? "" : paramString.trim().toLowerCase(Locale.ROOT)).isEmpty())
      return this.a; 
    ArrayList<class_2248> arrayList = new ArrayList();
    for (class_2248 class_2248 : this.a) {
      String str1 = getDisplayName(class_2248).toLowerCase(Locale.ROOT);
      class_2960 class_2960;
      String str2 = ((class_2960 = class_7923.field_41175.method_10221(class_2248)) == null) ? "" : class_2960.toString().toLowerCase(Locale.ROOT);
      if (str1.contains(paramString) || str2.contains(paramString))
        arrayList.add(class_2248); 
    } 
    return arrayList;
  }
  
  public final String getDisplayName(class_2248 paramclass_2248) {
    try {
      return paramclass_2248.method_9518().getString();
    } catch (Exception exception) {
      class_2960 class_2960;
      return ((class_2960 = class_7923.field_41175.method_10221(paramclass_2248)) == null) ? "Block" : class_2960.method_12832();
    } 
  }
  
  public final String getSummary() {
    if (((Set)getValue()).isEmpty())
      return "None"; 
    class_2248 class_2248 = ((Set<class_2248>)getValue()).iterator().next();
    String str = getDisplayName(class_2248);
    int i;
    return ((i = ((Set)getValue()).size() - 1) > 0) ? (str + " +" + str) : str;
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


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\setting\BlockListSetting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */