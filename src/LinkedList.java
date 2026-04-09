import java.util.Scanner;

//ОБЩИЙ УЗЕЛ
class NodeLL {
    int data;
    NodeLL next;

    NodeLL(int data) {
        this.data = data;
        this.next = null;
    }
}

//ОСНОВНОЙ КЛАСС СПИСКА
class SinglyLinkedList {
    NodeLL head;

    public void addFirst(int val) {
        NodeLL newNode = new NodeLL(val);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int val) {
        NodeLL newNode = new NodeLL(val);
        if (head == null) { head = newNode; return; }
        NodeLL temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    public void removeLast() {
        if (head == null) return;
        if (head.next == null) { head = null; return; }
        NodeLL temp = head;
        while (temp.next.next != null) temp = temp.next;
        temp.next = null;
    }

    public void print() {
        NodeLL temp = head;
        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public boolean search(int val) {
        NodeLL temp = head;
        while (temp != null) {
            if (temp.data == val) return true;
            temp = temp.next;
        }
        return false;
    }

    public void insertAt(int pos, int val) {
        if (pos == 0) { addFirst(val); return; }
        NodeLL newNode = new NodeLL(val);
        NodeLL temp = head;
        for (int i = 0; i < pos - 1 && temp != null; i++) temp = temp.next;
        if (temp == null) return;
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void removeByValue(int val) {
        if (head == null) return;
        if (head.data == val) { head = head.next; return; }
        NodeLL temp = head;
        while (temp.next != null && temp.next.data != val) temp = temp.next;
        if (temp.next != null) temp.next = temp.next.next;
    }

    public void merge(SinglyLinkedList other) {
        if (head == null) { head = other.head; return; }
        NodeLL temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = other.head;
    }

    public void reverse() {
        NodeLL prev = null, current = head, next;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    public void insertionSort() {
        if (head == null) return;
        NodeLL sorted = null;
        NodeLL current = head;
        while (current != null) {
            NodeLL next = current.next;
            if (sorted == null || sorted.data >= current.data) {
                current.next = sorted;
                sorted = current;
            } else {
                NodeLL temp = sorted;
                while (temp.next != null && temp.next.data < current.data) temp = temp.next;
                current.next = temp.next;
                temp.next = current;
            }
            current = next;
        }
        head = sorted;
    }
}

//ЗАДАЧИ
class TaskLinked1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("=== Задача 1: Добавить в начало ===");
        while (true) {
            System.out.print("Введите число (999 — выход): ");
            int val = sc.nextInt();
            if (val == 999) break;
            list.addFirst(val);
            System.out.print("Список: "); list.print();
        }
        sc.close();
    }
}

class TaskLinked2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("=== Задача 2: Добавить в конец ===");
        while (true) {
            System.out.print("Введите число (999 — выход): ");
            int val = sc.nextInt();
            if (val == 999) break;
            list.addLast(val);
            System.out.print("Список: "); list.print();
        }
        sc.close();
    }
}

class TaskLinked3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("=== Задача 3: Удалить последний ===");
        for (int i = 1; i <= 5; i++) list.addLast(i * 10);
        System.out.print("Исходный: "); list.print();
        while (true) {
            System.out.print("1 — удалить последний, 0 — выход: ");
            if (sc.nextInt() == 0) break;
            list.removeLast();
            System.out.print("После удаления: "); list.print();
        }
        sc.close();
    }
}

class TaskLinked4 {
    static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("=== Задача 4: Вывод списка ===");
        for (int i = 1; i <= 6; i++) list.addLast(i * 10);
        System.out.println("Список:");
        list.print();
    }
}

class TaskLinked5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("=== Задача 5: Поиск элемента ===");
        for (int i = 1; i <= 5; i++) list.addLast(i * 10);
        System.out.print("Список: "); list.print();
        System.out.print("Ищем число: ");
        int val = sc.nextInt();
        System.out.println(list.search(val) ? "НАЙДЕНО" : "НЕ найдено");
        sc.close();
    }
}

class TaskLinked6 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(10); list.addLast(20); list.addLast(30);
        System.out.print("Исходный: "); list.print();
        System.out.print("Позиция (0-based): ");
        int pos = sc.nextInt();
        System.out.print("Число: ");
        int val = sc.nextInt();
        list.insertAt(pos, val);
        System.out.print("После вставки: "); list.print();
        sc.close();
    }
}

class TaskLinked7 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(10); list.addLast(20); list.addLast(30); list.addLast(20);
        System.out.print("Исходный: "); list.print();
        System.out.print("Удаляем число: ");
        int val = sc.nextInt();
        list.removeByValue(val);
        System.out.print("После удаления: "); list.print();
        sc.close();
    }
}

class TaskLinked8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list1 = new SinglyLinkedList();
        SinglyLinkedList list2 = new SinglyLinkedList();
        System.out.println("=== Задача 8: Объединить два списка ===");
        for (int i = 1; i <= 3; i++) list1.addLast(i * 10);
        for (int i = 1; i <= 3; i++) list2.addLast(100 + i * 10);
        System.out.print("Список 1: "); list1.print();
        System.out.print("Список 2: "); list2.print();
        list1.merge(list2);
        System.out.print("Объединённый: "); list1.print();
        sc.close();
    }
}

class TaskLinked9 {
    static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("=== Задача 9: Перевернуть список ===");
        for (int i = 1; i <= 5; i++) list.addLast(i * 10);
        System.out.print("Исходный: "); list.print();
        list.reverse();
        System.out.print("Перевёрнутый: "); list.print();
    }
}

class TaskLinked10 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("=== Задача 10: Сортировка вставками ===");
        System.out.print("Сколько элементов? ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Число " + (i+1) + ": ");
            list.addLast(sc.nextInt());
        }
        System.out.print("До сортировки: "); list.print();
        list.insertionSort();
        System.out.print("После сортировки: "); list.print();
        sc.close();
    }
}