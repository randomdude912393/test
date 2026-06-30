package water.client.module;

import water.client.setting.Setting;

final class null extends Setting<String> {
  null(String paramString1, String paramString2) {
    super(paramString1, paramString2);
  }
  
  public final boolean matchesName(String paramString) {
    return (super.matchesName(paramString) || "Webhook URL".equalsIgnoreCase(paramString));
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\water\client\module\SpawnerProtect$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */