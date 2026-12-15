package lab9;

public class Main {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add(0, "Bat");
        list.add(1, "Bold");
        list.add(2, "Anu");

        System.out.println("Linked List:");
        list.display();

        System.out.println("First element: " + list.get(0));

        list.set(1, "Dorj");

        System.out.println("After set:");
        list.display();

        list.remove(0);

        System.out.println("After remove:");
        list.display();

        System.out.println("Size: " + list.size());

        System.out.println("Is Empty: " + list.isEmpty());
    }
}
