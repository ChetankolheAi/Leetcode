/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    
    public Node connect(Node root) {
        
        if (root == null) return root;

        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(root);
        int size = 1;
        int count = 0;
        while (!queue.isEmpty()) {
            
            Node curr = queue.poll();
            if(queue.isEmpty()){
                curr.next = null;
            }
            else{
                curr.next = queue.peek();
            }

            if (curr.left != null) queue.offer(curr.left);
            if (curr.right != null) queue.offer(curr.right);
            count++;
            if(count==size){
                curr.next = null;
                size = queue.size();
                count = 0;
            }
        }
        return root;
    }
}