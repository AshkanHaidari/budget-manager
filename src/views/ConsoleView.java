package views;

import java.util.Scanner;

public class ConsoleView {
    private Scanner scanner;
    public ConsoleView() {
        scanner = new Scanner(System.in);
    }
    public void menu(){
        String text = """
                1. Add Expenses
                """;
    }
}
