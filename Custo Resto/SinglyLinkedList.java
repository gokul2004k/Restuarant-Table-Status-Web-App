public class SinglyLinkedList {
    private Node head; // Head of the list

    // Constructor to initialize an empty list
    public SinglyLinkedList() {
        this.head = null;
    }

    // Method to insert a node at the beginning of the list
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Method to insert a node at the end of the list
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
    }

    // Method to delete a node by key
    public void deleteByKey(int key) {
        Node temp = head;
        Node prev = null;

        // If the key is in the head node
        if (temp != null && temp.data == key) {
            head = temp.next;
            return;
        }

        // Search for the key to be deleted
        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }

        // If the key was not present in the list
        if (temp == null) {
            System.out.println("Key not found in the list.");
            return;
        }

        // Unlink the node from the list
        prev.next = temp.next;
    }

    // Method to display the list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    // Main method to test the SinglyLinkedList class
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        // Insert elements
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtBeginning(5);
        list.insertAtEnd(30);

        // Display the list
        System.out.println("Linked List:");
        list.display();

        // Delete an element
        System.out.println("Deleting 20...");
        list.deleteByKey(20);
        list.display();

        System.out.println("Deleting 5...");
        list.deleteByKey(5);
        list.display();

        System.out.println("Deleting 30...");
        list.deleteByKey(30);
        list.display();
    }
}
