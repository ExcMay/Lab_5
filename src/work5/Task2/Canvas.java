package work5.Task2;

public class Canvas {

    private ToolState tool;

    public void setTool(ToolState t){ this.tool=t; }

    public void click(int x,int y){
        tool.onClick(x,y);
    }

    public void drag(int x,int y){
        tool.onDrag(x,y);
    }
}