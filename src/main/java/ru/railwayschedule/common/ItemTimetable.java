package ru.railwayschedule.common;
import net.minecraft.entity.player.EntityPlayer; import net.minecraft.item.Item; import net.minecraft.item.ItemStack; import net.minecraft.util.*; import net.minecraft.world.World;
public class ItemTimetable extends Item {
 @Override public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand){ ItemStack stack=player.getHeldItem(hand); if(!world.isRemote) player.openGui(RailwaySchedule.INSTANCE,0,world,0,0,0); return new ActionResult<ItemStack>(EnumActionResult.SUCCESS,stack); }
}
