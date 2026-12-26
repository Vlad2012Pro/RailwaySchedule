package ru.railwayschedule.common;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.*;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;

@Mod(modid=RailwaySchedule.MODID, name=RailwaySchedule.NAME, version=RailwaySchedule.VERSION, acceptedMinecraftVersions="[1.12.2]")
@Mod.EventBusSubscriber
public class RailwaySchedule {
 public static final String MODID="railwayschedule", NAME="Railway Schedule", VERSION="1.0.0";
 @Mod.Instance(MODID) public static RailwaySchedule INSTANCE;
 @SidedProxy(clientSide="ru.railwayschedule.client.ClientProxy", serverSide="ru.railwayschedule.common.CommonProxy") public static CommonProxy proxy;
 @Mod.EventHandler public void preInit(FMLPreInitializationEvent e){ NetworkRegistry.INSTANCE.registerGuiHandler(this,new ScheduleGuiHandler()); proxy.preInit(); }
 @Mod.EventHandler public void init(FMLInitializationEvent e){ proxy.init(); }
 @SubscribeEvent public static void registerItems(RegistryEvent.Register<Item> e){ e.getRegistry().register(new ItemTimetable().setRegistryName(MODID,"timetable").setUnlocalizedName(MODID+".timetable").setCreativeTab(net.minecraft.creativetab.CreativeTabs.TRANSPORTATION).setMaxStackSize(1)); }
}
