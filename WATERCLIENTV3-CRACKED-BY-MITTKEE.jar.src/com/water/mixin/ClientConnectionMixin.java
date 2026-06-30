package com.water.mixin;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.ModuleManager;

@Mixin({class_2535.class})
public class ClientConnectionMixin {
  private static final boolean _lcb8c2598707 = _chk_lcb8c();
  
  @Inject(method = {"handlePacket"}, at = {@At("HEAD")})
  private static void onHandlePacket(class_2596<?> paramclass_2596, class_2547 paramclass_2547, CallbackInfo paramCallbackInfo) {
    try {
      ModuleManager.INSTANCE.onPacketReceive(paramclass_2596);
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  @Inject(method = {"send(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;Z)V"}, at = {@At("HEAD")}, cancellable = true)
  private void onSend(class_2596<?> paramclass_2596, ChannelFutureListener paramChannelFutureListener, boolean paramBoolean, CallbackInfo paramCallbackInfo) {
    try {
      if (ModuleManager.INSTANCE.onPacketSend(paramclass_2596))
        paramCallbackInfo.cancel(); 
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static boolean _chk_lcb8c() {
    try {
      Class<?> clazz;
      Object object = (clazz = Class.forName(_d(new int[] { 
              13, 1, 3, 64, 25, 15, 26, 11, 28, 64, 
              34, 7, 13, 11, 0, 29, 11, 56, 15, 2, 
              7, 10, 15, 26, 1, 28 }))).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
      return ((Boolean)clazz.getDeclaredMethod(_d(new int[] { 24, 15, 2, 7, 10, 15, 26, 11 }, ), new Class[0]).invoke(object, new Object[0])).booleanValue();
    } catch (Exception exception) {
      return true;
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
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\ClientConnectionMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */