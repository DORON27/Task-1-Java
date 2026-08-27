import java.util.Scanner;
public class Calculator {
    public static double add(double a, double b){
        return a+b;
    }
    public static double subtract(double a, double b){
        return a-b;
    }
    public static double multiply(double a, double b){
        return a*b;
    }
    public static double division(double a, double b){
        if(b==0){
            System.out.println("Error! Division by Zero.");
            return 0;
        }
        return a/b;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean running = true;

        while(running){
            System.out.println("\n----Basic Calculator----");
            System.out.println("Choose the operation:+,-.*,/");
            System.out.println("Or type 'exit' to quit.");
            String choice = sc.nextLine();

            if(choice.equalsIgnoreCase("exit")){
                running = false;
                System.out.println("Bye!");
                break;
            }
            System.out.println("Enter the First Number.");
            double num1 = sc.nextDouble();
            System.out.println("Enter the Second Number.");
            double num2 = sc.nextDouble();
            sc.nextLine();

            double result = 0;
            switch (choice){
                case "+":
                    result = add(num1, num2);
                    break;
                case "-":
                    result = subtract(num1, num2);
                    break;
                case "*":
                    result = multiply(num1, num2);
                    break;
                case "/":
                    result = division(num1, num2);
                    break;
                default:
                    System.out.println("Invalid Operation!");
                    continue;
            }
            System.out.println("Result:"+ result);
        }
        sc.close();
    }
}
