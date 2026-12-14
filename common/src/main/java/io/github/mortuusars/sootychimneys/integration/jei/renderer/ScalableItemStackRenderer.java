package io.github.mortuusars.sootychimneys.integration.jei.renderer;

import com.mojang.logging.LogUtils;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.rendering.IIngredientRenderContext;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class ScalableItemStackRenderer implements IIngredientRenderer<ItemStack> {
    private final float xScale;
    private final float yScale;
    private final float zScale;

    public ScalableItemStackRenderer(float scale) {
        this.xScale = scale;
        this.yScale = scale;
        this.zScale = scale;
    }

    @SuppressWarnings("removal")
    @Override
    public void render(@NonNull GuiGraphicsExtractor graphics, ItemStack ingredient) {
        // marked for removal but forced to implement it
    }

    @Override
    public void render(@NonNull GuiGraphicsExtractor graphics, ItemStack ingredient, int posX, int posY, @NonNull IIngredientRenderContext context) {
        if (ingredient != null) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(posX, posY);
            graphics.pose().scale(xScale, yScale);
            graphics.item(ingredient, 0, 0);
            graphics.pose().popMatrix();
        }
    }

    @Override
    public int getWidth() {
        return ((int) (xScale * 16));
    }

    @Override
    public int getHeight() {
        return ((int) (yScale * 16));
    }

    @Override
    public @NonNull List<Component> getTooltip(ItemStack ingredient, Item.@NonNull TooltipContext tooltipContext,
                                               @Nullable Player player, @NonNull TooltipFlag tooltipFlag) {
        try {
            return ingredient.getTooltipLines(Item.TooltipContext.of(Objects.requireNonNull(player).level()), player, tooltipFlag);
        } catch (Exception e) {
            LogUtils.getLogger().error("Failed to get tooltip: {}", ingredient, e);
            return Collections.emptyList();
        }
    }
}
