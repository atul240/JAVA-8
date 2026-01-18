package LambdaExpression;

public class ThreadUsingLambda {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            for(int i=0; i<10; i++){
                System.out.println("A :: "+i);
            }
        };
        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);
        thread1.start();
        thread2.start();
    }
}
