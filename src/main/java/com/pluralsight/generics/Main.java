package com.pluralsight.generics;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwapBox<String> words = new SwapBox<>("Coffee", "Monster");
        SwapBox<Integer> scores = new SwapBox<>(1,2);
        SwapBox<Double> prices = new SwapBox<>(20.50, 30.50);

        System.out.println("Original places:");
        System.out.println(words.describe());
        System.out.println(scores.describe());
        System.out.println(prices.describe());

        words.swap();
        scores.swap();
        prices.swap();

        System.out.println();
        System.out.println("SWAP!");
        System.out.println(words.describe());
        System.out.println(scores.describe());
        System.out.println(prices.describe());
    }
}