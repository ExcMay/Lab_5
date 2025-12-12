package work5.Task1;

public class Task1Main {
    public static void main(String[] args) {
        GraphicEditor editor = new GraphicEditor();

        Circle c = new Circle("Red",10,10,5);
        Triangle t = new Triangle("Blue",5,20,10);
        Rectangle r = new Rectangle("Green",0,0,30,10);

        editor.add(c);
        editor.add(t);
        editor.add(r);

        editor.drawAll();
        editor.saveAll(); // 1-й стан

        System.out.println("Changing shapes... (stub)");
        editor.saveAll(); // 2-й стан

        editor.undo(); // повернення до стану 1
        editor.undo(); // повернення до стану 0
    }
}