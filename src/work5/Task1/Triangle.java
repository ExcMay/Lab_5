package work5.Task1;

/** Примітив: Трикутник */
public class Triangle implements GraphicElement {
    private String color;
    private int x,y,size;

    public Triangle(String color,int x,int y,int size){
        this.color=color; this.x=x; this.y=y; this.size=size;
    }

    @Override public void draw() {
        System.out.println("Draw Triangle ["+color+"] at ("+x+","+y+") size="+size);
    }

    @Override public Memento save() {
        System.out.println("Saving Triangle state...");
        return new Memento();
    }

    @Override public void restore(Memento m) {
        System.out.println("Restoring Triangle state... (stub)");
    }
}