class MyLinkedList {

    ListNode head;
    public MyLinkedList() {
        head = null;
    }
    
    public int get(int index) {

        if(index < 0 || head == null) {
            return -1;
        }

        int count = 0;
        ListNode temp = head;

        while(temp != null && count < index) {
            temp = temp.next;
            count++;
        }

        if(temp == null) {
            return -1;
        }

        return temp.val;
    }
    
    public void addAtHead(int val) {
        ListNode newNode = new ListNode(val);
        if(head==null){
            head = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
    }
    
    public void addAtTail(int val) {
        ListNode newNode = new ListNode(val);
        ListNode temp = head;
        if(head == null){
            addAtHead(val);
            return ;
        }
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next = newNode;
        
    }
    
    public void addAtIndex(int index, int val) {
        if(index==0){
            addAtHead(val);
            return;
        }
        int count = 0;
        ListNode newNode = new ListNode(val);
        ListNode temp = head;
       
        while(count < index-1 && temp != null){
            temp = temp.next;
            count++;
        }
        if(temp == null){
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        
    }
        
    public void deleteAtIndex(int index) {

        if(index < 0 || head == null) return;

        if(index == 0) {
            head = head.next;
            return;
        }

        ListNode temp = head;
        int count = 0;

        while(count < index - 1 && temp != null) {
            temp = temp.next;
            count++;
        }

        if(temp == null || temp.next == null) {
            return;
        }

        temp.next = temp.next.next;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */