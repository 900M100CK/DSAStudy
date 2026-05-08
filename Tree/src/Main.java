
class Tree<E>{

}
class main {
    public void view(Node l1) {
        while(l1 != null){
            System.out.println(l1.element);
            l1 = l1.next;
        }
    }
    class Node{
        //attributes
        private int element;
        public Node next;

        //constructors
        public Node(int element){
            this.element= element;
            this.next = null;
        }
    }
    void main() {
        Node n1;
        Node n2 = new Node(10);
        Node root;

        int edge = 0;
        root.next = n1;
        root.next.next = n2;
        while(edge > 2){
            if(edge == 0) System.out.println("root :" + root);
            else if (edge == 1) System.out.println("left" + root);
            else System.out.println("right" + root);
            root = root.next;
            edge++;
        }

    }
}
