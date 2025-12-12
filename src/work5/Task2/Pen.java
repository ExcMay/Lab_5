package work5.Task2;

public class Pen implements ToolState {
    @Override public void onClick(int x,int y){
        System.out.println("Pen click at "+x+","+y);
    }
    @Override public void onDrag(int x,int y){
        System.out.println("Pen drag "+x+","+y);
    }
}