package work5.Task1;

/**
 * Базовий інтерфейс для всіх графічних елементів.
 */
public interface GraphicElement {
    void draw(); // заглушка
    Memento save(); // створити знімок
    void restore(Memento memento); // відновити стан

    /** Порожній клас-знімок (Memento) */
    class Memento {}
}