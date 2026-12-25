package me.damon.mixin;

import net.minecraft.client.option.GameOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Pseudo
@Mixin(GameOptions.class)
public class MixinGameOptions {
	@ModifyArgs(
		method = "<init>",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/option/SimpleOption$ValidatingIntSliderCallbacks;<init>(II)V"
		),
		require = 0
	)
	private void expandFovRange(Args args) {
		if (Integer.valueOf(30).equals(args.get(0)) && Integer.valueOf(110).equals(args.get(1))) {
			args.set(0, 1);
			args.set(1, 200);
		}
	}

}