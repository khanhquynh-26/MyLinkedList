public class MyLinkedList {
    //khai báo node
public static class Node {
    int value;
    Node next;
    Node(int value) {
        this.value = value;
        this.next = null;
    }
}
// Thêm node vào đầu
public static Node addToHead(Node headNode, int value) {
    Node newNode = new Node(value);
    if (headNode != null) {
        newNode.next = headNode;
    }
    return newNode;
}
// Thêm node vào cuối
public static Node addToTail(Node headNode, int value) {
    Node newNode = new Node(value);
    if (headNode == null) {
        return newNode;
    } else {
        Node lastNode = headNode;
        while (lastNode.next != null) {
            lastNode = lastNode.next;
        }
        lastNode.next = newNode;
        return headNode;
    }
}
// Thêm node tại vị trí bất kỳ
public static Node addToIndex(Node headNode, int value, int index) {
    if (index == 0) {
        return addToHead(headNode, value);
    } else {
        Node newNode = new Node(value);
        Node curNode = headNode;
        int count = 0;
        while (curNode != null && count < index - 1) {
            curNode = curNode.next;
            count++;
        }
        if (curNode == null) {
            System.out.println("⚠ Index vượt quá kích thước list, thêm vào cuối");
            return addToTail(headNode, value);
        }
        newNode.next = curNode.next;
        curNode.next = newNode;
        return headNode;
    }
}
// Xóa node đầu
public static Node deleteHead(Node headNode) {
    if (headNode == null) {
        System.out.println("List is empty, không thể xóa đầu");
        return null;
    }
    return headNode.next;
}
// Xóa node cuối
public static Node deleteTail(Node headNode) {
    if (headNode == null) {
        System.out.println("List is empty, không thể xóa cuối");
        return null;
    }
    if (headNode.next == null) { // chỉ có 1 node
        return null;
    }
    Node curNode = headNode;
    while (curNode.next.next != null) {
        curNode = curNode.next;
    }
    curNode.next = null;
    return headNode;
}
// Xóa node tại index
public static Node deleteAtIndex(Node headNode, int index) {
    if (headNode == null) {
        System.out.println("List is empty, không thể xóa");
        return null;
    }
    if (index == 0) {
        return deleteHead(headNode);
    }
    Node curNode = headNode;
    int count = 0;

    while (curNode != null && count < index - 1) {
        curNode = curNode.next;
        count++;
    }
    if (curNode == null || curNode.next == null) {
        System.out.println("⚠ Index không hợp lệ, không thể xóa");
        return headNode;
    }
    curNode.next = curNode.next.next;
    return headNode;
}
// In danh sách
public static void printLinkedList(Node head) { 
    if (head == null) {
        System.out.println("List is empty");
    } else {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value);
            temp = temp.next;
            if (temp != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}
// Test hàm
public static void main(String[] args) {
    Node head = null;

    head = addToHead(head, 10);
    head = addToHead(head, 20);
    head = addToTail(head, 30);
    head = addToIndex(head, 25, 2);

    System.out.print("Danh sách ban đầu: ");
    printLinkedList(head);

    head = deleteHead(head);
    System.out.print("Sau khi xóa đầu: ");
    printLinkedList(head);

    head = deleteTail(head);
    System.out.print("Sau khi xóa cuối: ");
    printLinkedList(head);

    head = deleteAtIndex(head, 1);
    System.out.print("Sau khi xóa ở index = 1: ");
    printLinkedList(head);
}
}
