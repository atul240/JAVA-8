package LambdaExpression;

@FunctionalInterface
interface EMployee{
    String getRole();
}

public class LambdaFunctions {
    public static void main(String[] args) {
        EMployee e1 = () -> "Software Engineer";
        EMployee e2 = () -> "DBA";
        System.out.println(e1.getRole()+" "+e2.getRole());
    }
}
