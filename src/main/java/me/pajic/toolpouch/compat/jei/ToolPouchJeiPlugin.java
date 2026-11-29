package me.pajic.toolpouch.compat.jei;

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import me.pajic.toolpouch.ToolPouch;
import me.pajic.toolpouch.item.ModItems;
import me.pajic.toolpouch.recipe.AttachToolPouchRecipe;
import me.pajic.toolpouch.recipe.DetachToolPouchRecipe;
import me.pajic.toolpouch.util.GameplayUtil;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
@Entrypoint("jei_mod_plugin")
public class ToolPouchJeiPlugin implements IModPlugin {

    @Override
    public @NotNull Identifier getPluginUid() {
        return ToolPouch.id("jei");
    }

    @Override
    public void registerRecipes(@NotNull IRecipeRegistration registration) {
        Level level = Minecraft.getInstance().level;
        if (level == null) return;
        List<RecipeHolder<CraftingRecipe>> recipes = new ArrayList<>();
        BuiltInRegistries.ITEM.getTagOrEmpty(GameplayUtil.TOOL_POUCHES).forEach(holder -> {
            Item pouch = holder.value();
            ItemStack leggings = new ItemStack(pouch == ModItems.NETHERITE_TOOL_POUCH ? Items.NETHERITE_LEGGINGS : Items.IRON_LEGGINGS);
            String name = BuiltInRegistries.ITEM.getKey(pouch).getPath();
            AttachToolPouchRecipe attach = AttachToolPouchRecipe.example(List.of(leggings, new ItemStack(pouch)), level);
            if (attach == null) return;
            recipes.add(holder("attach_tool_pouch/" + name, attach));
            DetachToolPouchRecipe detach = DetachToolPouchRecipe.example(List.of(attach.exampleOutput()), level);
            if (detach != null) recipes.add(holder("detach_tool_pouch/" + name, detach));
        });
        registration.addRecipes(RecipeTypes.CRAFTING, recipes);
    }

    private static RecipeHolder<CraftingRecipe> holder(String path, CraftingRecipe recipe) {
        return new RecipeHolder<>(ResourceKey.create(Registries.RECIPE, ToolPouch.id("jei/" + path)), recipe);
    }
}
