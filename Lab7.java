public class Lab7 {

    public static void main(String[] args) {

        MyBox<Integer> integerBox = new MyBox<>();
        integerBox.add(10);
        System.out.println("Integer Box: " + integerBox.get());

        MyBox<String> stringBox = new MyBox<>();
        stringBox.add("Hello");
        System.out.println("String Box: " + stringBox.get());

        MyBox<Double> doubleBox = new MyBox<>();
        doubleBox.add(5.5);
        System.out.println("Double Box: " + doubleBox.get());

        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] strArray = {"A", "B", "C"};
        Double[] doubleArray = {1.1, 2.2, 3.3};

        System.out.println("\nInteger Array:");
        MyBox.printArray(intArray);

        System.out.println("\nString Array:");
        MyBox.printArray(strArray);

        System.out.println("\nDouble Array:");
        MyBox.printArray(doubleArray);

        MyBox<Integer> box1 = new MyBox<>();
        box1.add(15);

        MyBox<Integer> box2 = new MyBox<>();
        box2.add(25);

        Integer max = MyBox.findMax(box1, box2);
        System.out.println("\nMax value: " + max);

        MyBox<String> emptyBox = new MyBox<>();
        System.out.println("emptyBox.isEmpty(): " + emptyBox.isEmpty());
    }
}