interface Add {
    void add(int a, int b);
}

interface Square {
    int square(int n);
}

interface StringLength {
    int getLength(String s);
}

public class m1 {

    public static void main(String[] args) {

        // Example 1: Addition
        Add obj = (a, b) -> System.out.println(a + b);
        obj.add(10, 20);

        // Example 2: Square
        Square sq = n -> n * n;
        System.out.println("Square = " + sq.square(5));

        // Example 3: String Length
        StringLength len = s -> s.length();
        System.out.println("Length = " + len.getLength("Suraj"));
    }
}