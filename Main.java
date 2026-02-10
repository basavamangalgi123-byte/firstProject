import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        System.out.println("=================================");
        System.out.println("   Command-Line Calculator");
        System.out.println("=================================");
        
        while (running) {
            System.out.println("\nSelect an operation:");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");
            System.out.print("\nEnter your choice (1-5): ");
            
            String choice = scanner.nextLine().trim();
            
            if (choice.equals("5")) {
                System.out.println("\nThank you for using the calculator. Goodbye!");
                running = false;
                continue;
            }
            
            if (!choice.matches("[1-4]")) {
                System.out.println("\nError: Invalid choice. Please enter a number between 1 and 5.");
                continue;
            }
            
            double num1 = 0, num2 = 0;
            boolean validInput = true;
            
            try {
                System.out.print("Enter first number: ");
                num1 = Double.parseDouble(scanner.nextLine().trim());
                
                System.out.print("Enter second number: ");
                num2 = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\nError: Invalid number format. Please enter valid numbers.");
                validInput = false;
            }
            
            if (!validInput) {
                continue;
            }
            
            try {
                double result = 0;
                String operation = "";
                
                switch (choice) {
                    case "1":
                        result = calculator.add(num1, num2);
                        operation = "+";
                        break;
                    case "2":
                        result = calculator.subtract(num1, num2);
                        operation = "-";
                        break;
                    case "3":
                        result = calculator.multiply(num1, num2);
                        operation = "*";
                        break;
                    case "4":
                        result = calculator.divide(num1, num2);
                        operation = "/";
                        break;
                }
                
                System.out.println("\nResult: " + num1 + " " + operation + " " + num2 + " = " + result);
                
            } catch (ArithmeticException e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
}
