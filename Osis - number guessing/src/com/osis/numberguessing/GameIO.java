package com.osis.numberguessing;

import javax.swing.JOptionPane;
import java.awt.GraphicsEnvironment;
import java.util.Scanner;

/**
 * Simple I/O abstraction.
 * - Uses Swing dialog boxes when not headless.
 * - Falls back to console for headless environments.
 */
public final class GameIO {
    private final boolean useDialogs;
    private final Scanner scanner;

    public GameIO() {
        this.useDialogs = !GraphicsEnvironment.isHeadless();
        this.scanner = this.useDialogs ? null : new Scanner(System.in);
    }

    public void info(String message) {
        if (useDialogs) {
            JOptionPane.showMessageDialog(null, message, "Guess the Number", JOptionPane.INFORMATION_MESSAGE);
        } else {
            System.out.println(message);
        }
    }

    /**
     * Prompts for an integer. Returns null if the user cancels (dialogs) or enters EOF (console).
     */
    public Integer promptInt(String prompt) {
        if (useDialogs) {
            while (true) {
                String input = JOptionPane.showInputDialog(null, prompt, "Guess the Number", JOptionPane.QUESTION_MESSAGE);
                if (input == null) return null; // cancel/close
                input = input.trim();
                if (input.isEmpty()) continue;
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException ignored) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid whole number.", "Invalid input", JOptionPane.WARNING_MESSAGE);
                }
            }
        } else {
            while (true) {
                System.out.print(prompt + " ");
                if (!scanner.hasNextLine()) return null;
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                try {
                    return Integer.parseInt(line);
                } catch (NumberFormatException ignored) {
                    System.out.println("Please enter a valid whole number.");
                }
            }
        }
    }

    /**
     * Prompts for a yes/no. Returns false if user cancels.
     */
    public boolean promptYesNo(String question) {
        if (useDialogs) {
            int result = JOptionPane.showConfirmDialog(null, question, "Guess the Number", JOptionPane.YES_NO_OPTION);
            return result == JOptionPane.YES_OPTION;
        } else {
            while (true) {
                System.out.print(question + " (y/n): ");
                if (!scanner.hasNextLine()) return false;
                String line = scanner.nextLine().trim().toLowerCase();
                if (line.equals("y") || line.equals("yes")) return true;
                if (line.equals("n") || line.equals("no")) return false;
            }
        }
    }
}
