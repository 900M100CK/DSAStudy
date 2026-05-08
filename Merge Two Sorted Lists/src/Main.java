
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class main {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public int getValue(ListNode l) {
        return l.val;
    }
    public int size(ListNode l1){
        int size = 0;
        while(l1 != null){
            size++;
            l1 = l1.next;
        }
        return size;
    }
    public void view(ListNode l1) {
        while(l1 != null){
            System.out.println(l1.val);
            l1 = l1.next;
        }
    }
    public ListNode mergeTwoLists(ListNode l1, ListNode l2)
    {
        if(l1 == null   && l2 == null) return null;
        ListNode l3 = new ListNode();
        if(l2 == null && l1 != null ){
            l3.val = l1.val;
            l3.next = mergeTwoLists(l1.next, l2);
        }
        else if(l1 == null && l2 != null ){
            l3.val = l2.val;
            l3.next = mergeTwoLists(l1, l2.next);
        }
        else if(l1.val > l2.val) {
            l3.val = l2.val;
            l3.next = mergeTwoLists(l1,l2.next);
        }
        else{
            l3.val = l1.val;
            l3.next = mergeTwoLists(l1.next, l2);
        }

        return l3;
    }

    void main () {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(1);
        l1.next.next = new ListNode(3);
        ListNode l2 = new ListNode(4);
        l2.next = new ListNode(5);
        l2.next.next = new ListNode(6);
        view(mergeTwoLists(l1,l2));

    }
}