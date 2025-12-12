package work5.Task2;

public class Brush implements ToolState {
    @Override public void onClick(int x,int y){
        System.out.println("Brush start stroke "+x+","+y);
    }
    @Override public void onDrag(int x,int y){
        System.out.println("Brush stroke "+x+","+y);
    }
}