package Generics_in_Class;

class B
{
    private Object value;

    public void setValue(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }
}

public class Demo2 {
    public static void main(String[] args) {
        B b = new B();
        b.setValue("Java");
        String value =(String)b.getValue();
        System.out.println(value);
    }
}
