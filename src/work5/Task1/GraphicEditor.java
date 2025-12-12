package work5.Task1;

import java.util.*;

/**
 * Композитний елемент редактора.
 * Зберігає всі графічні елементи.
 */
public class GraphicEditor {
    private List<GraphicElement> elements = new ArrayList<>();
    private Stack<List<GraphicElement.Memento>> history = new Stack<>();

    public void add(GraphicElement el) { elements.add(el); }

    /** Зберегти стан усіх елементів */
    public void saveAll() {
        System.out.println("Saving ALL elements...");
        List<GraphicElement.Memento> snapshot = new ArrayList<>();
        for (GraphicElement el : elements) snapshot.add(el.save());
        history.push(snapshot);
    }

    /** Відновити стан усіх */
    public void undo() {
        if(history.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        System.out.println("Restoring ALL elements...");
        List<GraphicElement.Memento> snapshot = history.pop();
        for(int i=0; i<elements.size(); i++)
            elements.get(i).restore(snapshot.get(i));
    }

    public void drawAll() {
        System.out.println("--- DRAW ALL ---");
        elements.forEach(GraphicElement::draw);
    }
}