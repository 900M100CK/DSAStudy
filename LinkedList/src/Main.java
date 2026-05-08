import javax.management.StandardEmitterMBean;
import java.util.List;
import java.util.StringJoiner;

class Node<E>{
    //attributes
    private E element;
    public Node<E> next;

    //constructors
    public Node(E element){
        this.element= element;
        this.next = null;
    }
}
//
class LinkedList<E> {

    //attributes
    private int size;
    private Node<E> head;
    private Node<E> tail;

    //
    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    //helper
    public void addFirst(E element) {
        Node<E> newNode = new Node<>(element);

        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
            size++;
        } else {
            newNode.next = head;
            head = newNode;
            size++;
        }
    }

    public void addLast(E element) {
        Node<E> newNode = new Node<>(element);
        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
            size++;
        } else {
            tail.next = newNode;
            tail = newNode;
            size++;
        }
    }

    public E removeLast() {
        if (head == null && tail == null) {
            throw new IllegalStateException("Cannot remove last element from an empty list.");
        }
        Node<E> temp = head;
        E lastE;
        lastE= tail.getElement();
        if (size == 1) {
            head = null;
            tail = null;
        }
        else{
//            while (true) {
//                Node<E> temp1;
//                temp1 = temp.next;
//                temp = temp1;
//                if (temp1 == tail) {
//                    tail = temp;
//                    tail.next = null;
//                }
//                break;
//
//            }
            while(temp.next != tail){
                temp = temp.next;
            }
            tail = temp;
            tail.next = null;
        }
        size--;
        return lastE;
    }


    public boolean contain(E element){
        Node<E> tempNode = head;
        while (tempNode != null){
            boolean compare = (tempNode.getElement().equals(element));
            tempNode = tempNode.next;
            return compare;
        }
        return false;
    }

    public void remove(E element){
        if(head == null && tail == null){
            throw new IllegalStateException("Cannot remove the searching element from an empty list");
        }
        if(head == tail && head.getElement().equals(element)){
            head = null;
            tail = null;
            size--;
            return;
        }
        else if(head.getElement().equals(element) && head != tail){

            head = head.next;
            size--;
            return;
        }
        Node<E> tempA = head;
        Node<E> tempB = head.next;
        while(tempB != null && !tempB.getElement().equals(element)){
            tempA = tempA.next;
            tempB = tempB.next;
        }
        if(tempB == null){
            throw new IndexOutOfBoundsException("Cannot find the searching to remove");
        }
        if(tempB == tail){
            tail = tempA;
            tempA.next = null;
            size--;
            return;
        }
        tempA.next = tempB.next;
        tempB.next = null;
        size--;
    }

    
    @Override
    public String toString(){
        StringBuilder result = new StringBuilder("[");
        Node<E> tempNode = head;
        while(tempNode != null){
            result.append(tempNode.getElement());
            if(tempNode != tail) result.append(", ");
            tempNode = tempNode.next;
        }
        result.append("]");
        return result.toString();
    }
//    public String toString(){
//        StringBuilder result = new StringBuilder("[");
//        Node<E> tempNode = head;
//        while(tempNode != tail){
//            result.append(tempNode.getElement());
//            result.append(", ");
//            tempNode = tempNode.next;
//        }
//        result.append(tempNode.getElement());
//        result.append("]");
//        return result.toString();
//    }
    //node
    private class Node<E>{
        private E element;
        private Node<E> next;


        //constructors
        public Node(E element){
            this.element= element;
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
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public static int size(ListNode l){
        int count = 0;
        while(l != null){
            l = l.next;
            count++;
        }
        return count;
    }
    public static void fillZeroToPlaceValue(ListNode l, int n){
        ListNode tail = l;
        while (tail != null){
            l = tail;
            tail=tail.next;
        }
        while (n > 0){
            tail = new ListNode(0);
            l.next = tail;
            l = tail;
            tail = tail.next;
            n--;
        }
    }
    public static void differentSizeOfTwoListNode(ListNode l1, ListNode l2){
        int sizeL1 = size(l1);
        int sizeL2 = size(l2);
        if(sizeL1 > sizeL2){
            fillZeroToPlaceValue(l2, (sizeL1-sizeL2));
        }
        else{
            fillZeroToPlaceValue(l1, (sizeL2-sizeL1));
        }
    }
    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(3);
        l1.next.next = new ListNode(4);

        ListNode l2 = new ListNode(3);
        l2.next = new ListNode(4);
        l2.next.next = new ListNode(5);

        LinkedList<Integer> list = new LinkedList<>();

        list.addFirst(2);
        list.addFirst(1);
        list.addLast(3);
        list.addLast(4);

        list.remove(1);
        System.out.println(list.toString());
        System.out.println(list.contain(10));

//        differentSizeOfTwoListNode(l1, l2);
//        System.out.print(size(l2) + l2.next.next.val);
//        ListNode temp1 = l1;
//        ListNode temp2 = l2;
//        ListNode result = new ListNode(0);
//        ListNode head;
//        ListNode temp;
//        ListNode tail;
//        head = result;
//        tail = head;
//        temp = head;
//        int sizel1 =1;
//        int sizel2=1;
//        ListNode tail1 = l1;
//        ListNode tail2 = l2;
//        while((tail1.next != null)){
//            sizel1++;
//            tail1 = tail1.next;
//        }
//        while((tail2.next != null)){
//            sizel2++;
//            tail2 = tail2.next;
//
//        }
//        int biggerSize = 0;
//        int n = 0;
//        if(sizel1 > sizel2){
//            biggerSize = sizel1;
//            n += (sizel1-sizel2);
//            while(n > 0){
//                ListNode valueReplace = new ListNode(0);
//                tail2.next = valueReplace;
//                tail2 = tail2.next;
//                n--;
//            }
//        }
//        else{
//            biggerSize = sizel2;
//            n += sizel2 - sizel1;
//            while(n > 0){
//                ListNode valueReplace = new ListNode(0);
//                tail1.next = valueReplace;
//                tail1 = tail1.next;
//                n--;
//            }
//        }
//
//        while(biggerSize > 0){
//            int sum = temp1.val + temp2.val;
//            if(sum > 9){
//                temp.val += sum-10;
//                tail = new ListNode(1);
//                temp.next = tail;
//                temp = tail;
//            }
//            else{
//                temp.val += sum;
//                tail = new ListNode(0);
//                temp.next = tail;
//                temp = tail;
//            }
//            temp1 = temp1.next;
//            temp2 = temp2.next;
//            biggerSize--;
//        }
//        System.out.println(sizel1);
//        System.out.println(head.val);
//        System.out.println(head.next.val);
//        System.out.println(head.next.next.val);
    }
}