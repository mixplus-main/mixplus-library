package com.mixplus.test;


import java.awt.*;
import java.lang.reflect.Field;
import java.util.Locale;

public class Test {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.println(getColorName(Color.YELLOW));
        }
    }

    public static String getColorName(Color color) {
        for (Field field : Color.class.getFields()) {
            try {
                if (field.get(null).equals(color)) {
                    return field.getName().toLowerCase(Locale.ROOT);
                }
            } catch (IllegalAccessException ignored) {
            }
        }

        return "white";
    }

}
