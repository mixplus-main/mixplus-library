package com.mixplus.library.utils;

import java.util.Collection;
import java.util.List;
import java.util.Locale;

public class StringFilter {

    public List<String> contains(
            Collection<String> values,
            String input
    ) {
        return contains(values, input, true);

    }

    public List<String> contains(
            Collection<String> values,
            String input,
            boolean allowEmpty
    ) {
        return contains(values, input, allowEmpty, false);
    }

    public List<String> contains(
            Collection<String> values,
            String input,
            boolean allowEmpty,
            boolean ignoreCase
    ) {
        if (!allowEmpty && input.isEmpty()) {
            return List.of();
        }

        if (ignoreCase) {
            input = input.toLowerCase(Locale.ROOT);
        }

        String finalInput = input;
        return values.stream()
                .filter(value -> ignoreCase
                        ? value.toLowerCase(Locale.ROOT).contains(finalInput)
                        : value.contains(finalInput))
                .toList();
    }

    public List<String> startsWith(
            Collection<String> values,
            String input
    ) {
        return startsWith(values, input, true);
    }

    public List<String> startsWith(
            Collection<String> values,
            String input,
            boolean allowEmpty
    ) {
        return startsWith(values, input, allowEmpty, false);
    }

    public List<String> startsWith(
            Collection<String> values,
            String input,
            boolean allowEmpty,
            boolean ignoreCase
    ) {
        if (!allowEmpty && input.isEmpty()) {
            return List.of();
        }

        if (ignoreCase) {
            input = input.toLowerCase(Locale.ROOT);
        }

        String finalInput = input;
        return values.stream()
                .filter(value -> ignoreCase
                        ? value.toLowerCase(Locale.ROOT).startsWith(finalInput)
                        : value.startsWith(finalInput))
                .toList();
    }

    public List<String> endsWith(
            Collection<String> values,
            String input
    ) {
        return endsWith(values, input, true);
    }

    public List<String> endsWith(
            Collection<String> values,
            String input,
            boolean allowEmpty
    ) {
        return endsWith(values, input, allowEmpty, false);
    }

    public List<String> endsWith(
            Collection<String> values,
            String input,
            boolean allowEmpty,
            boolean ignoreCase
    ) {
        if (!allowEmpty && input.isEmpty()) {
            return List.of();
        }

        if (ignoreCase) {
            input = input.toLowerCase(Locale.ROOT);
        }

        String finalInput = input;
        return values.stream()
                .filter(value -> value.endsWith(finalInput))
                .toList();
    }

    public List<String> containsExclude(
            Collection<String> values,
            String input,
            String exclude
    ) {
        return containsExclude(values, input, exclude, false);
    }

    public List<String> containsExclude(
            Collection<String> values,
            String input,
            String exclude,
            boolean ignoreCase
    ) {
        if (ignoreCase) {
            input = input.toLowerCase(Locale.ROOT);
        }

        String finalInput = input;
        return values.stream()
                .filter(value -> value.replace(exclude, "").contains(finalInput))
                .toList();
    }

    public List<String> equals(
            Collection<String> values,
            String input
    ) {
        return equals(values, input, false);
    }

    public List<String> equals(
            Collection<String> values,
            String input,
            boolean ignoreCase
    ) {
        if (ignoreCase) {
            input = input.toLowerCase(Locale.ROOT);
        }

        String finalInput = input;
        return values.stream()
                .filter(value -> value.equals(finalInput))
                .toList();
    }
}
