package com.example.demo.util;

import java.util.Random;

public final class AccountNumberGenerator {

    private static final Random RANDOM =
            new Random();

    private AccountNumberGenerator() {
    }

    public static String generate() {

        return "AC"
                + (100000000L
                + Math.abs(
                RANDOM.nextLong()
                % 900000000L));
    }
}