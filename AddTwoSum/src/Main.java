
void main() {

    ListNode temp1 = l1;
    ListNode temp2 = l2;
    ListNode dummy = new ListNode(0);
    ListNode head;
    ListNode temp;
    ListNode tail;

    head = dummy;
    tail = head;
    temp = head;
    int sizel1 =1;
    int sizel2=1;
    ListNode tail1 = l1;
    ListNode tail2 = l2;

    while((tail1.next != null)){
        sizel1++;
        tail1 = tail1.next;
    }
    while((tail2.next != null)){
        sizel2++;
        tail2 = tail2.next;
    }
    int biggerSize = 0;
    int n = 0;
    if(sizel1 ==  sizel2){
        biggerSize = sizel1;
    }
    if(sizel1 > sizel2){
        biggerSize = sizel1;
        n += (sizel1-sizel2);
        while(n > 0){
            ListNode valueReplace = new ListNode(0);
            tail2.next = valueReplace;
            tail2 = tail2.next;
            n--;
        }
    }
    else{
        biggerSize = sizel2;
        n += sizel2 - sizel1;
        while(n > 0){
            ListNode valueReplace = new ListNode(0);
            tail1.next = valueReplace;
            tail1 = tail1.next;
            n--;
        }
    }
    int carry = 0;
    while(biggerSize > 0){
        int sum = temp1.val + temp2.val + carry;
        int value = (sum)%10;
        if(sum / 10 > 0){
            carry = sum / 10;
        }
        else{
            carry = 0;
        }
        temp.val = value;
        if(temp1.next != null && temp2.next != null){
            tail = new ListNode(0);
            temp.next = tail;
            temp = tail;
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        if(biggerSize == 1 && carry > 0){
            tail = new ListNode(carry);
            temp.next = tail;
            temp = tail;
        }
        biggerSize--;
    }
    // if(carry>0) temp.next = new ListNode(carry);
    return head;
}
