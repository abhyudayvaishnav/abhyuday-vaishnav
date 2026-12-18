class Node {
    String url;
    Node prev;
    Node next;
}

class BrowserHistory {
    Node curr;

    public BrowserHistory(String homepage) {
        Node newNode = new Node();
        newNode.url = homepage;
        newNode.next = null;
        newNode.prev = null;
        curr = newNode;
    }
    
    public void visit(String url) {
        Node newNode = new Node();
        newNode.url = url;
        newNode.prev = curr;
        curr.next = newNode; // Overwriting curr.next automatically drops all forward history
        curr = newNode;
    }
    
    public String back(int steps) {
        while (steps > 0 && curr.prev != null) {
            curr = curr.prev;
            steps--;
        }
        return curr.url;
    }
    
    public String forward(int steps) {
        while (steps > 0 && curr.next != null) {
            curr = curr.next;
            steps--;
        }
        return curr.url;
    }
}
