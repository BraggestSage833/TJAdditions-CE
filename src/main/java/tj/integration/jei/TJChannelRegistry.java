package tj.integration.jei;




import gregtech.common.channels.ChannelRegistry;
import gregtech.common.metatileentities.MetaTileEntities;
import gregtech.integration.jei.multiblock.channel.Channel;
import gregtech.integration.jei.multiblock.channel.PlaceholderType;
import tj.machines.TJMetaTileEntities;


public class TJChannelRegistry {
    public static final PlaceholderType CRAFTER_HATCH = PlaceholderType.create("crafter hatch");

    public static void init() {

        CRAFTER_HATCH.registerResolver(context -> PlaceholderType.mteHolder(
                TJMetaTileEntities.CRAFTER_HATCHES[PlaceholderType.clampIndex(
                        context.getTier(Channel.VOLTAGE), 1,  TJMetaTileEntities.CRAFTER_HATCHES.length)],
                context.facing), Channel.VOLTAGE
        );
        ChannelRegistry.INPUT_BUS.registerResolver((context) -> PlaceholderType.mteHolder(MetaTileEntities.ITEM_IMPORT_BUS[context.getTier(Channel.VOLTAGE)], context.facing), Channel.VOLTAGE);
        ChannelRegistry.OUTPUT_BUS.registerResolver((context) -> PlaceholderType.mteHolder(MetaTileEntities.ITEM_EXPORT_BUS[context.getTier(Channel.VOLTAGE)], context.facing), Channel.VOLTAGE);


        ChannelRegistry.INPUT_HATCH.registerResolver((context) -> PlaceholderType.mteHolder(MetaTileEntities.FLUID_IMPORT_HATCH[context.getTier(Channel.VOLTAGE)], context.facing), Channel.VOLTAGE);
        ChannelRegistry.OUTPUT_HATCH.registerResolver((context) -> PlaceholderType.mteHolder(MetaTileEntities.FLUID_EXPORT_HATCH[context.getTier(Channel.VOLTAGE)], context.facing), Channel.VOLTAGE);

    }
}
