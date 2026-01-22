package LambdaExpression;

interface Employeee {
    int getSalary();
}

//public class VariablesInLamdaExpression {
//    public static void main(String[] args) {
//        doSomething();
//    }
//    static int a = 100;
//    private static void doSomething(){
//
//        Employeee emp = () -> {
//            a = 400;
//            return a;
//        };
//        System.out.println(emp.getSalary());
//    }
//}



public class VariablesInLamdaExpression {
    public static void main(String[] args) {
        doSomething();
    }
    static int a = 100;
    private static void doSomething(){

        Employeee emp = () -> {
            a = 400;
            return a;
        };

        Employeee emp1 = new Employeee() {
            final int a = 1000;
            @Override
            public int getSalary() {
                return a;
            }
        };


        System.out.println(emp.getSalary());
        System.out.println(emp1.getSalary());
    }
}
