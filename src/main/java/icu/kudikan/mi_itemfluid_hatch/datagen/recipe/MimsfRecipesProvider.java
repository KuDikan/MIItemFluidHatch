package icu.kudikan.mi_itemfluid_hatch.datagen.recipe;

import aztech.modern_industrialization.datagen.recipe.MIRecipesProvider;
import aztech.modern_industrialization.machines.init.MIMachineRecipeTypes;
import aztech.modern_industrialization.machines.recipe.MachineRecipeBuilder;
import aztech.modern_industrialization.recipe.json.ShapedRecipeJson;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;

public class MimsfRecipesProvider extends MIRecipesProvider {
    private static final String pathPrefix = "hatches/";

    public MimsfRecipesProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    public void buildRecipes(RecipeOutput consumer) {
        String[] casings = {"bronze", "steel", "advanced", "turbo", "highly_advanced"};
        String[] prefixes = {"bus_input", "bus_output"};

        for (int i = 0; i < casings.length; i++) {
            String itemInput = String.format("modern_industrialization:%s_item_input_hatch", casings[i]);
            String itemOutput = String.format("modern_industrialization:%s_item_output_hatch", casings[i]);
            String fluidInput = String.format("modern_industrialization:%s_fluid_input_hatch", casings[i]);
            String fluidOutput = String.format("modern_industrialization:%s_fluid_output_hatch", casings[i]);
            String busInput = String.format("modern_industrialization:%s_item_fluid_input_hatch", casings[i]);
            String busOutput = String.format("modern_industrialization:%s_item_fluid_output_hatch", casings[i]);
            String[][] AB = {{itemInput, fluidInput, busInput}, {itemOutput, fluidOutput, busOutput}};

            for (int k = 0; k <= 1; k++) {
                ShapedRecipeJson craft = new ShapedRecipeJson(AB[k][2], 1, "UV").addInput('U', AB[k][0]).addInput('V', AB[k][1]);
                MachineRecipeBuilder craftAsbl = craft.exportToMachine(MIMachineRecipeTypes.ASSEMBLER, 8, 200, 1);
                MachineRecipeBuilder unpacker = new MachineRecipeBuilder(MIMachineRecipeTypes.UNPACKER, 2, 200)
                        .addItemOutput(AB[k][0], 1)
                        .addItemOutput(AB[k][1], 1)
                        .addItemInput(AB[k][2], 1);
                ShapedRecipeJson craftFromOther = new ShapedRecipeJson(AB[k][2], 1, "U").addInput('U', AB[k ^ 1][2]);

                craft.offerTo(consumer, pathPrefix + casings[i] + "/" + prefixes[k] + "_hatch");
                craftFromOther.offerTo(consumer, pathPrefix + casings[i] + "/" + prefixes[k] + "_from_" + (k == 0 ? "output" : "input"));
                craftAsbl.offerTo(consumer, pathPrefix + casings[i] + "/assembler/" + prefixes[k] + "_hatch");
                unpacker.offerTo(consumer, pathPrefix + casings[i] + "/unpacker/" + prefixes[k] + "_hatch");
            }
        }

    }
}
