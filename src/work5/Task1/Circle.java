package work5.Task1;

/** Примітив: Коло */
public class Circle implements GraphicElement {
    private String color;
    private int x, y, radius;

    public Circle(String color, int x, int y, int radius) {
        this.color = color; this.x = x; this.y = y; this.radius = radius;
    }

    @Override public void draw() {
        System.out.println("Draw Circle ["+color+"] at ("+x+","+y+") R="+radius);
    }

    @Override public Memento save() {
        System.out.println("Saving Circle state...");
        return new Memento(); // заглушка, стан не зберігаємо
    }

    @Override public void restore(Memento m) {
        System.out.println("Restoring Circle state... (stub)");
    }
}