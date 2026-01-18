package LambdaExpression;

interface Employee{
    String getRole();
    int getIncome();
}

public class AnonymousClass {

    /*
    *
    * If interface is not functional interface
    * and we want to define more than abstract function
    * and want to use without implimentation class
    * than Anonymous class comes into picture
    *
    * we define implimentation while create refrence of interface.
    * thats it.
    *
    * */

    public static void main(String[] args) {
        Employee emp1 = new Employee() {
            @Override
            public String getRole() {
                return "Software Developer";
            }

            @Override
            public int getIncome() {
                return 100000;
            }
        };

        System.out.println(emp1.getIncome());
        System.out.println(emp1.getRole());

    }
}
