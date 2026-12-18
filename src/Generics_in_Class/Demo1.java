package Generics_in_Class;

class Box<T>
{
    // Practicing Git version control
    T value;

    // Constructor
    public Box(T value) {
        this.value = value;
    }

    // Getter
    public T getValue() {
        return value;
    }

    // Setter
    public void setValue(T value) {
        this.value = value;
    }

}
public class Demo1 {
    public static void main(String[] args) {
        Box<String> b1 = new Box<>("Java");
        System.out.println(b1.getValue());

        Box<Integer> b2 = new Box<>(100);
        System.out.println(b2.getValue());

        Box<Boolean> b3 = new Box<>(true);
        System.out.println(b3.getValue());

        // Change the value
        b2.setValue(200);
        System.out.println(b2.getValue());
    }
}
