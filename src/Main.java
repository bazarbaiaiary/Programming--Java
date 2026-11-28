public class Main {

    public static void main(String[] args) {

        MyTreeSetImpl<Integer> set = new MyTreeSetImpl<>();

        set.add(10);
        set.add(5);
        set.add(15);
        set.add(3);
        set.add(7);

        System.out.println("Элементы добавлены в дерево.");
    }
}