package ru.railwayschedule.client;
import net.minecraft.client.gui.*; import net.minecraft.client.renderer.GlStateManager; import java.io.IOException; import ru.railwayschedule.common.TimetableData;
public class GuiSchedule extends GuiScreen {
 private int selected=0, scroll=0; private final int panelW=330, panelH=245;
 public void initGui(){buttonList.clear(); int x=(width-panelW)/2+12; for(int i=0;i<TimetableData.ROUTES.size();i++){ final int n=i; buttonList.add(new GuiButton(10+i,x,45+i*25,panelW-24,20,TimetableData.ROUTES.get(i).name){ public void mouseReleased(int mx,int my){ super.mouseReleased(mx,my); selected=n; scroll=0; } });}}
 public void drawScreen(int mx,int my,float pt){ drawDefaultBackground(); int x=(width-panelW)/2,y=(height-panelH)/2; drawRect(x,y,x+panelW,y+panelH,0xEE29232B); drawRect(x+2,y+2,x+panelW-2,y+30,0xFFD49BB8); drawCenteredString(fontRenderer,"РАСПИСАНИЕ ПОЕЗДОВ",width/2,y+11,0xFFFFFFFF); drawCenteredString(fontRenderer,"Выберите направление",width/2,y+34,0xFFEEDBE5); super.drawScreen(mx,my,pt);
  TimetableData.Route r=TimetableData.ROUTES.get(selected); int top=y+151; drawRect(x+10,top-7,x+panelW-10,y+panelH-10,0xFF3A3039); fontRenderer.drawString("Станция",x+17,top,0xFFFFDCEB); fontRenderer.drawString("Прибытие",x+165,top,0xFFFFDCEB); fontRenderer.drawString("Отправление",x+235,top,0xFFFFDCEB);
  int max=(panelH-52)/12; for(int i=0;i<max && i+scroll<r.stops.size();i++){ TimetableData.Stop s=r.stops.get(i+scroll); int yy=top+15+i*12; if(i%2==0)drawRect(x+12,yy-2,x+panelW-12,yy+10,0x665C4654); fontRenderer.drawString(s.station,x+17,yy,0xFFFFFFFF); fontRenderer.drawString(s.arrival,x+169,yy,0xFFFFFFFF); fontRenderer.drawString(s.departure,x+247,yy,0xFFFFFFFF); }
  drawCenteredString(fontRenderer,"Колесо мыши — прокрутка списка",width/2,y+panelH-20,0xFFCFBFC9); }
 public void handleMouseInput() throws IOException { super.handleMouseInput(); int wheel=org.lwjgl.input.Mouse.getEventDWheel(); if(wheel!=0){ TimetableData.Route r=TimetableData.ROUTES.get(selected); int max=Math.max(0,r.stops.size()-((panelH-52)/12)); scroll=Math.max(0,Math.min(max,scroll+(wheel>0?-2:2))); } }
 public boolean doesGuiPauseGame(){return false;}
}
