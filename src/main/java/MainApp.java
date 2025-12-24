public class MainApp {

    // Method 1: Prints welcome message
    public void printWelcome() {
        System.out.println("Welcome to Git Practice Project");
    }

    // Method 2: Adds two numbers
    public int addNumbers(int a, int b) {
        return a + b;
    }

    // Method 3: Prints result
    public void printResult(int result) {
        System.out.println("Result is: " + result);
    }

    // Main method
    public static void main(String[] args) {
        MainApp app = new MainApp();

        app.printWelcome();

        int sum = app.addNumbers(10, 20);

        app.printResult(sum);
    }
}
