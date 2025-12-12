package work5.Task2;

public class Task2Main {
    public static void main(String[] args){

        Canvas c = new Canvas();

        c.setTool(new Pen());
        c.click(10,10);
        c.drag(15,15);

        c.setTool(new Brush());
        c.drag(20,20);

        c.setTool(new Eraser());
        c.click(5,5);

        c.setTool(new Fill());
        c.click(3,3);
    }
}
