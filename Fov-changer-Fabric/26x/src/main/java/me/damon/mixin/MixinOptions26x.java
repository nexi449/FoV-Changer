package me.damon.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(targets = "net.minecraft.client.Options", remap = false)
public class MixinOptions26x {
	@ModifyArgs(
		method = "<init>",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/OptionInstance$IntRange;<init>(II)V",
			remap = false
		),
		require = 1
	)
	private void expandFovRange(Args args) {
		if (Integer.valueOf(30).equals(args.get(0)) && Integer.valueOf(110).equals(args.get(1))) {
			args.set(0, 1);
			args.set(1, 200);
		}
	}
}
