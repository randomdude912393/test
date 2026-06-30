package com.water;

import com.water.gui.ClickGUI;
import java.lang.reflect.Method;
import java.util.Iterator;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import net.minecraft.class_9779;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import water.client.ClickGUIManager;
import water.client.HudRenderer;
import water.client.InfoRenderer;
import water.client.Module;
import water.client.ModuleActivationKey;
import water.client.ModuleManager;
import water.client.OnlineAuth;
import water.client.module.NameTags;
import water.client.module.RegionMap;

public class WaterClient implements ClientModInitializer {
  public static final Logger a = LoggerFactory.getLogger("Water");
  
  private static class_304 b;
  
  public void onInitializeClient() {
    if (!(new OnlineAuth()).a())
      throw new RuntimeException("[Water Client] No valid license! Re-download the client from the Discord bot (/redeem)."); 
    a.info("Initialisiere Water Client (Yarn Mappings)");
    ModuleManager.INSTANCE.init();
    b = KeyBindingHelper.registerKeyBinding(new class_304("key.water.toggle_menu", class_3675.class_307.field_1668, 344, new class_304.class_11900(class_2960.method_60655("water", "general"))));
    HudRenderCallback.EVENT.register((paramclass_332, paramclass_9779) -> {
          NameTags.renderHud(paramclass_332, paramclass_9779.method_60637(false));
          HudRenderer.renderHud(paramclass_332);
          InfoRenderer.renderHud(paramclass_332);
          ClickGUIManager.INSTANCE.render(paramclass_332);
          Module module;
          if (module = ModuleManager.INSTANCE.getModuleByName("Region Map") instanceof RegionMap)
            ((RegionMap)module).render(paramclass_332, class_310.method_1551()); 
        });
    ClientTickEvents.END_CLIENT_TICK.register(paramclass_310 -> {
          ModuleManager.INSTANCE.onTick();
          while (b.method_1436()) {
            if (!(paramclass_310.field_1755 instanceof ClickGUI)) {
              paramclass_310.method_1507((class_437)new ClickGUI());
              continue;
            } 
            paramclass_310.method_1507(null);
          } 
          if (paramclass_310.field_1755 == null && paramclass_310.method_22683() != null) {
            Iterator<Module> iterator = ModuleManager.INSTANCE.getModules().iterator();
            while (iterator.hasNext()) {
              Module module;
              int i = (module = iterator.next()).getBind();
              ModuleActivationKey moduleActivationKey;
              int j = ((moduleActivationKey = (ModuleActivationKey)((module instanceof ModuleActivationKey) ? module : null)) != null) ? moduleActivationKey.getActivationKey() : 0;
              if (i != 0)
                try {
                  boolean bool;
                  if ((bool = (GLFW.glfwGetKey(paramclass_310.method_22683().method_4490(), i) == 1) ? true : false) && !module.wasBindPressed && j != i)
                    module.onBindPressed(); 
                  module.wasBindPressed = bool;
                } catch (Exception exception) {} 
              if (moduleActivationKey != null && j != 0)
                try {
                  boolean bool;
                  if ((bool = (GLFW.glfwGetKey(paramclass_310.method_22683().method_4490(), j) == 1) ? true : false) && !moduleActivationKey.wasActivationKeyPressed)
                    moduleActivationKey.onActivationKeyPressed(); 
                  moduleActivationKey.wasActivationKeyPressed = bool;
                } catch (Exception exception) {} 
            } 
          } 
        });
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
      Method method;
      (method = Class.forName("w.b").getDeclaredMethod("a", new Class[0])).setAccessible(true);
      if (!((Boolean)method.invoke(null, new Object[0])).booleanValue())
        throw new ExceptionInInitializerError(a(new int[] { 15, 27, 26, 6 })); 
      return;
    } catch (ExceptionInInitializerError exceptionInInitializerError) {
      throw null;
    } catch (Exception exception) {
      return;
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\WaterClient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */