//ОБЩИЕ КЛАССЫ
class Node {
    double data;
    Node next;
    Node(double data) {
        this.data = data;
        this.next = null;
    }
}

class DynamicStack {
    private Node top;

    public DynamicStack() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(double value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    public double pop() {
        if (isEmpty()) {
            System.out.println("Стек пуст!");
            return 0;
        }
        double value = top.data;
        top = top.next;
        return value;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Стек пуст");
            return;
        }
        Node temp = top;
        System.out.print("Стек (сверху → вниз): ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void clear() {
        top = null;
        System.out.println("Стек очищен");
    }
}

class NodeQ {
    double data;
    NodeQ next;
    NodeQ(double data) {
        this.data = data;
        this.next = null;
    }
}

class DynamicQueue {
    private NodeQ front, rear;

    public DynamicQueue() {
        front = rear = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(double value) {
        NodeQ newNode = new NodeQ(value);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public double dequeue() {
        if (isEmpty()) {
            System.out.println("Очередь пуста!");
            return 0;
        }
        double value = front.data;
        front = front.next;
        if (front == null) rear = null;
        return value;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Очередь пуста");
            return;
        }
        NodeQ temp = front;
        System.out.print("Очередь (начало → конец): ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void clear() {
        front = rear = null;
        System.out.println("Очередь очищена");
    }
}

//ЗАДАЧА 1
class Task1 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        DynamicStack stack = new DynamicStack();

        System.out.println("=== Задача 1: Динамический стек ===");
        while (true) {
            System.out.println("\n1. push   2. pop   3. display   4. clear   5. isEmpty   0. Выход");
            int choice = sc.nextInt();
            if (choice == 0) break;

            if (choice == 1) {
                System.out.print("Введите число: ");
                stack.push(sc.nextDouble());
            } else if (choice == 2) {
                double val = stack.pop();
                if (!stack.isEmpty() || val != 0) System.out.println("Удалено: " + val);
            } else if (choice == 3) {
                stack.display();
            } else if (choice == 4) {
                stack.clear();
            } else if (choice == 5) {
                System.out.println(stack.isEmpty() ? "Стек пуст" : "Стек НЕ пуст");
            }
        }
        sc.close();
    }
}

//ЗАДАЧА 2
class Task2 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        DynamicStack stack = new DynamicStack();

        System.out.print("Сколько чисел добавить в стек? ");
        int n = sc.nextInt();
        double sum = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Число " + (i + 1) + ": ");
            double val = sc.nextDouble();
            stack.push(val);
            sum += val;
        }

        double mean = sum / n;
        System.out.println("Среднее арифметическое = " + mean);

        DynamicStack temp = new DynamicStack();

        while (!stack.isEmpty()) {
            double val = stack.pop();
            if (val >= mean) temp.push(val);
        }

        while (!temp.isEmpty()) stack.push(temp.pop());

        System.out.println("Стек после удаления чисел < среднего:");
        stack.display();
        sc.close();
    }
}

//ЗАДАЧА 3
class Task3 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        DynamicQueue queue = new DynamicQueue();

        System.out.println("=== Задача 3: Динамическая очередь ===");
        while (true) {
            System.out.println("\n1. enqueue   2. dequeue   3. display   4. clear   5. isEmpty   0. Выход");
            int choice = sc.nextInt();
            if (choice == 0) break;

            if (choice == 1) {
                System.out.print("Введите число: ");
                queue.enqueue(sc.nextDouble());
            } else if (choice == 2) {
                double val = queue.dequeue();
                if (!queue.isEmpty() || val != 0) System.out.println("Удалено: " + val);
            } else if (choice == 3) {
                queue.display();
            } else if (choice == 4) {
                queue.clear();
            } else if (choice == 5) {
                System.out.println(queue.isEmpty() ? "Очередь пуста" : "Очередь НЕ пуста");
            }
        }
        sc.close();
    }
}

//ЗАДАЧА 4
class Task4 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        DynamicQueue queue = new DynamicQueue();

        System.out.print("Сколько чисел добавить в очередь? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Число " + (i + 1) + ": ");
            queue.enqueue(sc.nextDouble());
        }

        DynamicQueue temp = new DynamicQueue();

        while (!queue.isEmpty()) {
            double val = queue.dequeue();
            if (Math.abs(val % 2) > 0.000001) {   // нечётное
                temp.enqueue(val);
            }
        }

        while (!temp.isEmpty()) queue.enqueue(temp.dequeue());

        System.out.println("Очередь после удаления чётных чисел:");
        queue.display();
        sc.close();
    }
}

//ЗАДАЧА 5
class Task5 {
    private int[] heap;
    private int size;

    public Task5(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i) { return 2 * i + 1; }
    private int rightChild(int i) { return 2 * i + 2; }

    private void maxHeapify(int i) {
        int largest = i;
        int l = leftChild(i);
        int r = rightChild(i);

        if (l < size && heap[l] > heap[largest]) largest = l;
        if (r < size && heap[r] > heap[largest]) largest = r;

        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;
            maxHeapify(largest);
        }
    }

    public void insert(int value) {
        if (size == heap.length) {
            System.out.println("Heap переполнен!");
            return;
        }
        heap[size] = value;
        int current = size;
        size++;

        while (current > 0 && heap[current] > heap[parent(current)]) {
            int temp = heap[current];
            heap[current] = heap[parent(current)];
            heap[parent(current)] = temp;
            current = parent(current);
        }
    }

    public void buildHeap() {
        for (int i = (size / 2) - 1; i >= 0; i--) {
            maxHeapify(i);
        }
    }

    public void print() {
        System.out.print("Heap: ");
        for (int i = 0; i < size; i++) System.out.print(heap[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Введите размер heap: ");
        int capacity = sc.nextInt();
        Task5 h = new Task5(capacity);

        System.out.print("Сколько чисел добавить? ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Число " + (i + 1) + ": ");
            h.insert(sc.nextInt());
        }

        System.out.println("До Heapify:");
        h.print();

        h.buildHeap();

        System.out.println("После Heapify (Max-Heap):");
        h.print();
        sc.close();
    }
}