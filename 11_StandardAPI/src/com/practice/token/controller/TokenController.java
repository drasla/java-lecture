package com.practice.token.controller;

public class TokenController {
    public String afterToken(String str) {
        return str.replaceAll("\\s+", "");
    }

    public String firstCap(String input) {
        char cap = input.toUpperCase().charAt(0);
        String result = "";
        result += cap;
        for (int i = 1; i < input.length(); i++) {
            result += input.charAt(i);
        }

        return result;
    }

    public int findChar(String input, char one) {
        int count = 0;
        for (int i = 0; i < input.length(); i++) {
            if (one == input.charAt(i)) {
                count++;
            }
        }
        return count;
    }
}
