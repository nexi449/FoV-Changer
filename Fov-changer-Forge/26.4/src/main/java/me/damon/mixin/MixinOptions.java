package me.damon.mixin;

import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Options.class)
public class MixinOptions {
	@ModifyConstant(method = "<init>", constant = @Constant(intValue = 30), require = 0)
	private int minFovValueHook(int constant) {
		return 1;
	}

	@ModifyConstant(method = "<init>", constant = @Constant(intValue = 110), require = 0)
	private int maxFovValueHook(int constant) {
		return 200;
	}
}
