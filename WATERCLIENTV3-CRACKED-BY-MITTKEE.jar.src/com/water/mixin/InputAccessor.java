package com.water.mixin;

import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_744.class})
public interface InputAccessor {
  @Accessor("playerInput")
  void water$setPlayerInput(class_10185 paramclass_10185);
  
  @Accessor("movementVector")
  void water$setMovementVector(class_241 paramclass_241);
}


/* Location:              C:\Users\neonr\Downloads\WATERCLIENTV3-CRACKED-BY-MITTKEE.jar!\com\water\mixin\InputAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */