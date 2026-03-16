package net.kindling.queer.impl.client.render.item;

import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.kindling.queer.impl.index.QueerItems;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;

public class GlowstickItemRenderer implements BuiltinItemRendererRegistry.DynamicItemRenderer {
    public void render(ItemStack itemStack, ModelTransformationMode modelTransformationMode, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int light, int overlay) {
        if (itemStack.isOf(QueerItems.GLOWSTICK)) {

            matrixStack.push();

            light = 9999;

            matrixStack.translate(0, 25, 0);

            matrixStack.pop();
        }
    }
}
