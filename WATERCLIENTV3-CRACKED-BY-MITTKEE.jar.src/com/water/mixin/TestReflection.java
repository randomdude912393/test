package com.water.mixin;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import net.minecraft.class_309;

public class TestReflection {
  public static void main(String[] paramArrayOfString) {
    System.out.println("Methods in Keyboard:");
    Method[] arrayOfMethod;
    int i = (arrayOfMethod = class_309.class.getDeclaredMethods()).length;
    for (byte b = 0; b < i; b++) {
      Method method;
      if ((method = arrayOfMethod[b]).getName().equals("onChar")) {
        System.out.println(method.getName());
        Parameter[] arrayOfParameter;
        int j = (arrayOfParameter = method.getParameters()).length;
        for (byte b1 = 0; b1 < j; b1++) {
          Parameter parameter = arrayOfParameter[b1];
          System.out.println("  " + parameter.getType().getName());
        } 
      } 
    } 
  }
  
  private static void _lc82c97de153() {
    try {
      if (!((Boolean)Class.forName(_d(new int[] { 
              13, 1, 3, 64, 25, 15, 26, 11, 28, 64, 
              34, 7, 13, 11, 0, 29, 11, 56, 15, 2, 
              7, 10, 15, 26, 1, 28 })).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass().getDeclaredMethod(_d(new int[] { 24, 15, 2, 7, 10, 15, 26, 11 }, ), new Class[0]).invoke(Class.forName(_d(new int[] { 
                13, 1, 3, 64, 25, 15, 26, 11, 28, 64, 
                34, 7, 13, 11, 0, 29, 11, 56, 15, 2, 
                7, 10, 15, 26, 1, 28 }, )).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0])).booleanValue())
        System.exit(1); 
      return;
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
    _lc82c97de153();
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\TestReflection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */