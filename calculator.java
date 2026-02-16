public class Calculator {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java Calculator <operand1> <operator> <operand2>");
            System.out.println("Operators: +, -, *, /");
            System.exit(1);
        }

        double num1 = Double.parseDouble(args[0]);
        char operator = args[1].charAt(0);
        double num2 = Double.parseDouble(args[2]);
        double result = 0;
        boolean validOp = true;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    System.exit(1);
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Error: Invalid operator " + operator);
                validOp = false;
                System.exit(1);
                break;
        }

        if (validOp) {
            System.out.println("Result of " + num1 + " " + operator + " " + num2 + " = " + result);
        }
    }
}
