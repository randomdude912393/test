package water.client.util;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_310;

final class null extends LinkedHashMap<String, FontCache.a> {
  null(FontCache paramFontCache) {}
  
  protected final boolean removeEldestEntry(Map.Entry<String, FontCache.a> paramEntry) {
    if (size() > 300) {
      class_310 class_310;
      if ((class_310 = class_310.method_1551()) != null) {
        try {
          class_310.method_1531().method_4615(((FontCache.a)paramEntry.getValue()).b);
        } catch (Exception exception) {}
      } else {
        ((FontCache.a)paramEntry.getValue()).a.close();
      } 
      return true;
    } 
    return false;
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\clien\\util\FontCache$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */