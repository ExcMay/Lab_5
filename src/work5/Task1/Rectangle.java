package work5.Task1;

/** Примітив: Прямокутник */
public class Rectangle implements GraphicElement {
    private String color;
    private int x,y,width,height;

    public Rectangle(String color, int x, int y, int width, int height) {
        this.color=color; this.x=x; this.y=y;
        this.width=width; this.height=height;
    }

    @Override public void draw() {
        System.out.println("Draw Rectangle ["+color+"] at ("+x+","+y+") "
                +width+"x"+height);
    }

    @Override public Memento save() {
        System.out.println("Saving Rectangle state...");
        return new Memento(); // заглушка
    }

    @Override public void restore(Memento m) {
        System.out.println("Restoring Rectangle state... (stub)");
    }
}