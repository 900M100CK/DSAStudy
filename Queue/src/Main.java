class LinkQueue<E>{

    //attributes
    private int size;
    private Node<E> front;
    private Node<E> rear;

    //constructors
    public LinkQueue(){
        this.size = 0;
        this.front = null;
        this.rear = null;
    }

    //helpers
    public void offer(E element) {
        Node<E> newNode = new Node<>(element);
        if (front == null && rear == null) {
            front = newNode;
             rear = newNode;
            size++;
        } else {
            rear.next = newNode;
            rear = newNode;
            size++;
        }
    }
    public E poll(){
        E frontE = front.getElement();
        if(front == null){
            throw new IllegalStateException("the queue is empty, cannot poll ");
        }
        if(front == null) rear = null;
        front = front.next;
        size--;
        return frontE;
    }

    public peek(){
        
    }

    class Node<E>{
        private E element;
        Node<E> next;

        public Node(E element){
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
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }
}
