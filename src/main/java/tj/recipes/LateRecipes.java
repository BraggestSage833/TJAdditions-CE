package tj.recipes;

import gregicadditions.recipes.GARecipeMaps;
import gregtech.api.GregTechAPI;
import gregtech.api.metatileentity.MetaTileEntity;
import gregtech.api.metatileentity.multiblock.RecipeMapMultiblockController;
import gregtech.common.sound.GTSoundEvents;
import net.minecraft.util.ResourceLocation;
import tj.TJRecipeMaps;

import java.util.Optional;

import static tj.machines.TJMetaTileEntities.MEGA_COKE_OVEN;
import static gregtech.api.recipes.RecipeMaps.ASSEMBLER_RECIPES;

public class LateRecipes {

    public static void init() {
        TJRecipeMaps.registerLargeMachineRecipes(GARecipeMaps.STELLAR_FORGE_RECIPES, TJRecipeMaps.INTERSTELLAR_FORGE_RECIPES);
    }
}
