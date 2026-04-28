package epsi;

public class App {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Please provide two numbers as arguments.");
            return;
        }
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println("The result is " + (a + b));
    }
}
