package LambdaExpression;

@FunctionalInterface
interface Animal{
    String sound();
    /*
    *
    * only single abstract method allowed in functional interface.
    * can give implimentation directly on use, without using implimentation class for this.
    *
    * */

    static void sayHello(){
        System.out.println("Hello Dear!");
    }

    default void sayBye(){
        System.out.println("Bye Bye...");
    }

}

public class FunctionaInterface {
    public static void main(String[] args) {
        Animal animal = () -> "Hoooo";
        System.out.println(animal.sound());
        Animal.sayHello();
        animal.sayBye();
    }
}
