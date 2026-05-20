package com.pluralsight.generics;

public class Program {
    public static void main(String[] args) {
        SwapBox<String> words = new SwapBox<>("Coffee", "Monster");
        SwapBox<Integer> scores = new SwapBox<>(1, 2);
        SwapBox<Double> prices = new SwapBox<>(20.50, 30.50);

        System.out.println("Swap Box!");
        displayBox("Words", words);
        System.out.println();

        displayBox("Scores", scores);
        System.out.println();

        displayBox("Prices", prices);
        System.out.println();

    }

    public static <T> void displayBox(String label, SwapBox<T> box) {
        System.out.printf("%s before swap:  %s %n", label, box.describe());
        box.swap();
        System.out.printf("%s after swap: %s %n", label, box.describe());
    }
}