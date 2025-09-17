package za.co.wethimkcode.io;

import java.util.InputMismatchException;
import java.util.Scanner;

public class StandardIo implements Io {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void print(String message) {
        System.out.print(message);
    }

    @Override
    public void println(String message) {
        System.out.println(message);
    }

    @Override
    public String anyString(String prompt) {
        print(prompt);
        return scanner.nextLine();
    }

    @Override
    public int anyInteger(String prompt) {
        while (true) {
            print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    @Override
    public float anyFloat(String prompt) {
        while (true) {
            print(prompt);
            try {
                float value = Float.parseFloat(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                println("Invalid input. Please enter a valid float.");
            }
        }
    }
}
