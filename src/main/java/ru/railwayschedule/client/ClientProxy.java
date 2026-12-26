package ru.railwayschedule.client;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import ru.railwayschedule.common.CommonProxy;
@Mod.EventBusSubscriber
public class ClientProxy extends CommonProxy {
 @SubscribeEvent public static void models(ModelRegistryEvent e){ ModelLoader.setCustomModelResourceLocation(Item.getByNameOrId("railwayschedule:timetable"),0,new ModelResourceLocation("railwayschedule:timetable","inventory")); }
}
