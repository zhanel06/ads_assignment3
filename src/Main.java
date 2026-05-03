public class Main {
    public static void main(String[] args) {

        System.out.println("PART 1: HashTable Test");

        int capacity = 13;
        MyHashTable<MyTestingClass, Integer> table = new MyHashTable<>(capacity);

        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(i * 2, "user" + i);
            table.put(key, i);
        }

        System.out.println("Elements inserted: " + table.size());

        MyTestingClass sampleKey = new MyTestingClass(200, "user100");

        System.out.println("Value for key (200): " + table.get(sampleKey));
        System.out.println("Contains value 5000: " + table.contains(5000));

        System.out.println("Removing key (200): " + table.remove(sampleKey));
        System.out.println("Check again: " + table.get(sampleKey));

        System.out.println("\nBuckets");
        table.printBuckets();

        System.out.println("\nPART 2: BST Test");

        BST<Integer, String> tree = new BST<>();

        tree.put(1, "Astana");
        tree.put(14, "Turkistan");
        tree.put(5, "Ekibastuz");
        tree.put(18, "Zhezkazgan");
        tree.put(9, "Taldykorgan");
        tree.put(7, "Temirtau");
        tree.put(3, "Balkhash");

        System.out.println("Search key 7 → " + tree.get(7));

        tree.delete(18);
        System.out.println("Removed key 18");

        System.out.println("Current size: " + tree.size());

        System.out.println("\nSorted output (in-order):");

        for (BST<Integer, String>.Node node : tree) {
            System.out.println(node.getKey() + " : " + node.getValue());
        }

        System.out.println("\n=== END ===");
    }
}