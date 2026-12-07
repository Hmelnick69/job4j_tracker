package ru.job4j.collection;

import java.util.Comparator;

public class StringCompare implements Comparator<String> {
    @Override
    public int compare(String left, String right) {
        for (int index = 0; index < right.length() && index < left.length(); index++) {
            var result = Character.compare(left.charAt(index), right.charAt(index));
            if (result != 0) {
                return result;
            }
        } return Integer.compare(left.length(), right.length());
    }
}