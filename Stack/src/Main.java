class Stack<E>{

    //attributes
    private int size;
    private StackNode<E> top;

    //constructors
    public Stack(){
        this.size = 0;
        this.top = null;
    }

    //helpers
    public boolean push(E element){
        StackNode<E> newStack = new StackNode<>(element);
        if(top == null) {
            top = newStack;
            size++;
            return true;
        }
        else if(top != null){
            newStack.next = top;
            top = newStack;
            size++;
            return true;
        }
        return false;
    }
    public E pop(E element){
        if(top == null){
            throw new IllegalStateException("pop() from empty stack");
        }
        StackNode<E> tempNode = top;
        top = top.next;
        tempNode.next = null;
        size--;
        return element;
    }
    public E peek(){
        if(top == null) throw new IllegalStateException("peek() from empty stack");
        return top.getElement();
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size() == 0;
    }

    public boolean contain(E element){
        StackNode<E> tempNode = top;
        while (tempNode != null){
            boolean compare = (tempNode.getElement().equals(element));
            tempNode = tempNode.next;
            return compare;
        }
        return false;
    }
    @Override
    public String toString(){
        StringBuilder result = new StringBuilder("[");
        StackNode<E> tempNode = top;
        while(tempNode != null){
            result.append(tempNode.getElement());
            if(tempNode.next != null) result.append(", ");
            tempNode = tempNode.next;
        }
        result.append("]");
        return result.toString();
    }


    class StackNode<E>{
        private E element;
        StackNode<E> next;

        public StackNode(E element){
            this.element = element;
            this.next = null;
        }

        public E getElement() {
            return element;
        }
    }
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
    }
}