import java.util.Scanner;
//УЗЕЛ ДЕРЕВА
class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

//БИНАРНОЕ ДЕРЕВО
class BinaryTree {
    TreeNode root;

    public BinaryTree() {
        root = null;
    }

    // Вставка (BST)
    public void insert(int val) {
        root = insertRec(root, val);
    }

    private TreeNode insertRec(TreeNode node, int val) {
        if (node == null) return new TreeNode(val);
        if (val < node.data) node.left = insertRec(node.left, val);
        else if (val > node.data) node.right = insertRec(node.right, val);
        return node;
    }

    // Удаление элемента
    public void delete(int val) {
        root = deleteRec(root, val);
    }

    private TreeNode deleteRec(TreeNode node, int val) {
        if (node == null) return null;
        if (val < node.data) node.left = deleteRec(node.left, val);
        else if (val > node.data) node.right = deleteRec(node.right, val);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            node.data = minValue(node.right);
            node.right = deleteRec(node.right, node.data);
        }
        return node;
    }

    private int minValue(TreeNode node) {
        int min = node.data;
        while (node.left != null) {
            min = node.left.data;
            node = node.left;
        }
        return min;
    }

    // Вывод дерева (in-order)
    public void print() {
        System.out.print("Дерево (in-order): ");
        printRec(root);
        System.out.println();
    }

    private void printRec(TreeNode node) {
        if (node == null) return;
        printRec(node.left);
        System.out.print(node.data + " ");
        printRec(node.right);
    }

    // Количество чётных и нечётных
    public void countEvenOdd() {
        int[] count = new int[2]; // 0 - even, 1 - odd
        countRec(root, count);
        System.out.println("Чётных: " + count[0] + " | Нечётных: " + count[1]);
    }

    private void countRec(TreeNode node, int[] count) {
        if (node == null) return;
        if (node.data % 2 == 0) count[0]++;
        else count[1]++;
        countRec(node.left, count);
        countRec(node.right, count);
    }

    // Max и Min
    public void findMaxMin() {
        if (root == null) {
            System.out.println("Дерево пусто");
            return;
        }
        int max = maxValue(root);
        int min = minValue(root);
        System.out.println("Максимум: " + max + " | Минимум: " + min);
    }

    private int maxValue(TreeNode node) {
        int max = node.data;
        while (node.right != null) {
            max = node.right.data;
            node = node.right;
        }
        return max;
    }

    // Проверка на пустоту + удаление всего дерева
    public boolean isEmpty() {
        return root == null;
    }

    public void deleteTree() {
        root = null;
        System.out.println("Дерево полностью удалено");
    }

    // Высота дерева
    public int height() {
        return heightRec(root);
    }

    private int heightRec(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }
}

//ПРОСТАЯ ХЕШ-ТАБЛИЦА
class SimpleHashTable {
    private Integer[] table;
    private int size;

    public SimpleHashTable(int capacity) {
        size = capacity;
        table = new Integer[size];
    }

    private int hash(int key) {
        return Math.abs(key) % size;
    }

    public void add(int key) {
        int index = hash(key);
        while (table[index] != null) {
            index = (index + 1) % size; // линейное пробирование
        }
        table[index] = key;
    }

    public void remove(int key) {
        int index = hash(key);
        int start = index;
        while (table[index] != null) {
            if (table[index] == key) {
                table[index] = null;
                return;
            }
            index = (index + 1) % size;
            if (index == start) break;
        }
    }

    public void print() {
        System.out.print("Хеш-таблица: ");
        for (int i = 0; i < size; i++) {
            System.out.print("[" + i + "]:" + (table[i] == null ? "-" : table[i]) + " ");
        }
        System.out.println();
    }

    public int sum() {
        int s = 0;
        for (Integer val : table) if (val != null) s += val;
        return s;
    }

    public void maxMin() {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        boolean hasElements = false;
        for (Integer val : table) {
            if (val != null) {
                hasElements = true;
                if (val > max) max = val;
                if (val < min) min = val;
            }
        }
        if (!hasElements) System.out.println("Хеш-таблица пуста");
        else System.out.println("Макс: " + max + " | Мин: " + min);
    }

    public void oddEven() {
        int odd = 0, even = 0;
        for (Integer val : table) {
            if (val != null) {
                if (val % 2 == 0) even++;
                else odd++;
            }
        }
        System.out.println("Чётных: " + even + " | Нечётных: " + odd);
    }
}

//ЗАДАЧИ 1–6: БИНАРНОЕ ДЕРЕВО
class TaskBinary1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();
        System.out.println("=== Задача 1: Создание + вставка ===");
        while (true) {
            System.out.print("Введите число (999 — выход): ");
            int val = sc.nextInt();
            if (val == 999) break;
            tree.insert(val);
            tree.print();
        }
        sc.close();
    }
}

class TaskBinary2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();
        System.out.println("=== Задача 2: Создание + удаление ===");
        tree.insert(50); tree.insert(30); tree.insert(70); tree.insert(20); tree.insert(40);
        tree.print();
        while (true) {
            System.out.print("Удалить число (999 — выход): ");
            int val = sc.nextInt();
            if (val == 999) break;
            tree.delete(val);
            tree.print();
        }
        sc.close();
    }
}

class TaskBinary3 {
    static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        System.out.println("=== Задача 3: Чётные / нечётные ===");
        int[] values = {5, 8, 3, 12, 7, 4, 9};
        for (int v : values) tree.insert(v);
        tree.print();
        tree.countEvenOdd();
    }
}

class TaskBinary4 {
    static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        System.out.println("=== Задача 4: Max и Min ===");
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) tree.insert(v);
        tree.print();
        tree.findMaxMin();
    }
}

class TaskBinary5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();
        System.out.println("=== Задача 5: Проверка на пустоту + удаление дерева ===");
        tree.insert(10); tree.insert(20);
        System.out.println("Пусто? " + tree.isEmpty());
        tree.print();
        tree.deleteTree();
        System.out.println("Пусто после удаления? " + tree.isEmpty());
        sc.close();
    }
}

class TaskBinary6 {
    static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        System.out.println("=== Задача 6: Высота дерева ===");
        int[] values = {50, 30, 70, 20, 40, 60, 80, 10};
        for (int v : values) tree.insert(v);
        tree.print();
        System.out.println("Высота дерева = " + tree.height());
    }
}

//ЗАДАЧИ 7–10: ХЕШ-ТАБЛИЦА
class TaskBinary7 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Задача 7: Хеш-таблица (add, remove, print) ===");
        System.out.print("Размер таблицы: ");
        int cap = sc.nextInt();
        SimpleHashTable ht = new SimpleHashTable(cap);
        while (true) {
            System.out.println("1.add  2.remove  3.print  0.выход");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) { System.out.print("Число: "); ht.add(sc.nextInt()); }
            else if (ch == 2) { System.out.print("Удалить: "); ht.remove(sc.nextInt()); }
            else if (ch == 3) ht.print();
        }
        sc.close();
    }
}

class TaskBinary8 {
    static void main(String[] args) {
        SimpleHashTable ht = new SimpleHashTable(10);
        System.out.println("=== Задача 8: Сумма элементов ===");
        int[] vals = {5, 8, 12, 3, 7};
        for (int v : vals) ht.add(v);
        ht.print();
        System.out.println("Сумма = " + ht.sum());
    }
}

class TaskBinary9 {
    static void main(String[] args) {
        SimpleHashTable ht = new SimpleHashTable(10);
        System.out.println("=== Задача 9: Max и Min ===");
        int[] vals = {15, 3, 27, 8, 42};
        for (int v : vals) ht.add(v);
        ht.print();
        ht.maxMin();
    }
}

class TaskBinary10 {
    static void main(String[] args) {
        SimpleHashTable ht = new SimpleHashTable(10);
        System.out.println("=== Задача 10: Чётные / нечётные ===");
        int[] vals = {4, 7, 12, 9, 2, 15};
        for (int v : vals) ht.add(v);
        ht.print();
        ht.oddEven();
    }
}