package ru.railwayschedule.common;
import net.minecraft.entity.player.*; import net.minecraft.inventory.Container;
public class EmptyContainer extends Container { public boolean canInteractWith(EntityPlayer p){ return true; } }
