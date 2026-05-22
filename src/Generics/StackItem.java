package Generics;

public class StackItem<T> {
    private T item;

    StackItem next;

    public StackItem(T item) {
        this.item = item;
    }

    public T getItem(){
        return item;
    }

    public void setItem(T item){
        this.item = item;
    }

    public StackItem getNext(){
        return next;
    }

    public void setNext(StackItem next){
        this.next = next;
    }
}