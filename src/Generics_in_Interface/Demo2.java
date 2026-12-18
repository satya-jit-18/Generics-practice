package Generics_in_Interface;

interface animal<T,U>{
    void running (T first,U second);
}
class fish implements animal<Boolean , String>
{

    @Override
    public void running(Boolean first, String second) {
        System.out.println("Can run: " + first);
        System.out.println("Message: " + second);
    }
}
class dog implements animal<Boolean,String>
{

    @Override
    public void running(Boolean first, String second) {
        System.out.println("Can run: " + first);
        System.out.println("Message: " + second);
    }
}

public class Demo2 {
    public static void main(String[] args) {
        animal<Boolean,String> a1=new fish();
         a1.running(false,"Fish can't run");

        animal<Boolean,String>a2=new dog();
        a2.running(true,"Dog can run");
    }
}
