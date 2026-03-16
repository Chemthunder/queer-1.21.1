package net.kindling.queer.impl.client.render.entity;

import net.kindling.queer.impl.entity.ThrownGlowstickEntity;
import net.kindling.queer.impl.index.QueerItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public class ThrownGlowstickEntityRenderer extends EntityRenderer<ThrownGlowstickEntity> {
    public ThrownGlowstickEntityRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    public Identifier getTexture(ThrownGlowstickEntity entity) {
        return null;
    }

    public void render(ThrownGlowstickEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        ItemStack renderedStack = new ItemStack(QueerItems.GLOWSTICK);

        matrices.push();
        matrices.multiply(this.dispatcher.getRotation());
        MinecraftClient.getInstance().getItemRenderer().renderItem(renderedStack,
                ModelTransformationMode.GROUND,
                light,
                OverlayTexture.DEFAULT_UV,
                matrices,
                vertexConsumers,
                entity.getWorld(),
                entity.getId()
        );
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }
}
