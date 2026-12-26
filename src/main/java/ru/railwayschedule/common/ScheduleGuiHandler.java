package ru.railwayschedule.common;
import net.minecraft.entity.player.EntityPlayer; import net.minecraft.world.World; import net.minecraftforge.fml.common.network.IGuiHandler; import ru.railwayschedule.client.GuiSchedule;
public class ScheduleGuiHandler implements IGuiHandler {
 public Object getServerGuiElement(int id,EntityPlayer p,World w,int x,int y,int z){ return id==0?new EmptyContainer():null; }
 public Object getClientGuiElement(int id,EntityPlayer p,World w,int x,int y,int z){ return id==0?new GuiSchedule():null; }
}
