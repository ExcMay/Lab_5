package work5.Task2;

public class Fill implements ToolState {
    @Override public void onClick(int x,int y){
        System.out.println("Fill area at "+x+","+y);
    }
    @Override public void onDrag(int x,int y){
        System.out.println("Fill drag ignored");
    }
}