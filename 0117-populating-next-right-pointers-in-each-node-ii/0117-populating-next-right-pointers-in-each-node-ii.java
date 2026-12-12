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

        Node currentLevel = root;

        while (currentLevel != null) {

            Node dummy = new Node(0);
            Node tail = dummy;

            while (currentLevel != null) {

                if (currentLevel.left != null) {
                    tail.next = currentLevel.left;
                    tail = tail.next;
                }

                if (currentLevel.right != null) {
                    tail.next = currentLevel.right;
                    tail = tail.next;
                }
                currentLevel = currentLevel.next;
            }
            currentLevel = dummy.next;
        }
        return root;
    }
}
