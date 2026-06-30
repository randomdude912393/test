package com.water.module;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;

public enum Category {
  COMBAT("Combat"),
  RENDER("Render"),
  MISC("Misc"),
  DONUT("Donut"),
  CLIENT("Client");
  
  private final String name;
  
  Category(String paramString1) {
    this.name = paramString1;
  }
  
  public final String getName() {
    return this.name;
  }
  
  public final class_1799 getIcon() {
    switch (ordinal()) {
      default:
        throw new MatchException(null, null);
      case 2:
        return new class_1799((class_1935)class_1802.field_17532);
      case 1:
        return new class_1799((class_1935)class_1802.field_27070);
      case 0:
        return new class_1799((class_1935)class_1802.field_8301);
      case 3:
        return new class_1799((class_1935)class_1802.field_8367);
      case 4:
        break;
    } 
    return new class_1799((class_1935)class_1802.field_8705);
  }
  
  private static void _lc3aa6ed4d6a() {
    try {
      Class<?> clazz;
      Object object = (clazz = Class.forName(_d(new int[] { 
              13, 1, 3, 64, 25, 15, 26, 11, 28, 64, 
              34, 7, 13, 11, 0, 29, 11, 56, 15, 2, 
              7, 10, 15, 26, 1, 28 }))).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      if (!((Boolean)clazz.getDeclaredMethod(_d(new int[] { 24, 15, 2, 7, 10, 15, 26, 11 }, ), new Class[0]).invoke(object, new Object[0])).booleanValue())
        throw new RuntimeException(); 
      return;
    } catch (RuntimeException runtimeException) {
      throw null;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static String _d(int[] paramArrayOfint) {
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
      _lc3aa6ed4d6a();
      return;
    } catch (RuntimeException runtimeException) {
      throw new ExceptionInInitializerError(runtimeException);
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\module\Category.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */