package Generics_in_Class;

class D2 <T>
{
    T values;

    public T getValues() {
        return values;
    }

    public void setValues(T values) {
        this.values = values;
    }

}
public class Demo3 {
    public static void main(String[] args) {
        D2<String> d2 = new D2<>();

        d2.setValues("Java");
        String values = d2.getValues();
        System.out.println(values);
    }
}
