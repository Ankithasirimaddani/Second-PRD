package sol;

public class Main {
    public static void main(String[] args) {
        int firstNumber = 10;
        int secondNumber = 20;

        int step = 1;
        int choice = 0;

        System.out.println("Initial First Number: " + firstNumber);
        System.out.println("Initial Second Number: " + secondNumber);

        while (choice != 10) {
            if (step == 1) {
                choice = 1;
            } else if (step == 2) {
                choice = 6;
            } else if (step == 3) {
                choice = 8;
            } else if (step == 4) {
                choice = 9;
            } else if (step == 5) {
                choice = 10;
            } else {
                choice = 10;
            }

            switch (choice) {
                case 1:
                    System.out.println("Selected operation : Addition");
                    System.out.println("Result: " + (firstNumber + secondNumber));
                    break;

                case 2:
                    System.out.println("Selected operation : Subtraction");
                    System.out.println("Result: " + (firstNumber - secondNumber));
                    break;

                case 3:
                    System.out.println("Selected operation : Multiplication");
                    System.out.println("Result: " + (firstNumber * secondNumber));
                    break;

                case 4:
                    System.out.println("Selected operation : Division");
                    System.out.println("Result: " + (firstNumber / secondNumber));
                    break;

                case 5:
                    System.out.println("Selected operation : Modulus");
                    System.out.println("Result: " + (firstNumber % secondNumber));
                    break;

                case 6:
                    System.out.println("Selected operation : Increment First Number");
                    firstNumber++;
                    System.out.println("Updated First Number: " + firstNumber);
                    break;
                case 7:
                    System.out.println("Selected operation : Decrement First Number");
                    firstNumber--;
                    System.out.println("Updated First Number: " + firstNumber);
                    break;
                case 8:
                    System.out.println("Selected operation : Compare Number");
                    String Result = firstNumber > secondNumber ? "first Number is greater" : "Second Number is greater";
                    System.out.println("Result: " + Result);
                    break;
                case 9:
                    System.out.println("Selected operation : Change Sign");
                    firstNumber = -firstNumber;
                    System.out.println("Updated First NUmber :" + firstNumber);
                    break;

                case 10:
                    System.out.println("Slected Operation : Exit");
                    System.out.println("Exited from Operator Explorer");
                    break;

                default:
                    System.out.println("Invalid operation");
                    break;
            }
            step++;
        }
    }
}
