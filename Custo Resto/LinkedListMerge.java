// Node class for the linked list
class Node {
    int data;
    Node next;

    // Constructor
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// SinglyLinkedList class to manage the linked list
class SinglyLinkedList {
    private Node head;

    // Constructor
    public SinglyLinkedList() {
        this.head = null;
    }

    // Method to insert a node at the end of the list
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Method to display the linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    // Method to merge two linked lists
    public static SinglyLinkedList merge(SinglyLinkedList list1, SinglyLinkedList list2) {
        if (list1.head == null) {
            return list2; // If list1 is empty, return list2
        }
        if (list2.head == null) {
            return list1; // If list2 is empty, return list1
        }

        // Traverse to the end of list1
        Node current = list1.head;
        while (current.next != null) {
            current = current.next;
        }

        // Append list2 to the end of list1
        current.next = list2.head;

        return list1;
    }
}

// Main class to test the merge functionality
public class MergeUnsortedLinkedLists {
    public static void main(String[] args) {
        // Create the first linked list
        SinglyLinkedList list1 = new SinglyLinkedList();
        list1.insert(10);
        list1.insert(30);
        list1.insert(20);

        // Create the second linked list
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.insert(40);
        list2.insert(50);
        list2.insert(60);

        // Display the original lists
        System.out.println("List 1:");
        list1.display();
        System.out.println("List 2:");
        list2.display();

        // Merge the two lists
        SinglyLinkedList mergedList = SinglyLinkedList.merge(list1, list2);

        // Display the merged list
        System.out.println("Merged List:");
        mergedList.display();
    }
}