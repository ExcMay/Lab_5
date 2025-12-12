package work5.Task2;

public class Eraser implements ToolState {
    @Override public void onClick(int x,int y){
        System.out.println("Erase at "+x+","+y);
    }
    @Override public void onDrag(int x,int y){
        System.out.println("Erasing "+x+","+y);
    }
}