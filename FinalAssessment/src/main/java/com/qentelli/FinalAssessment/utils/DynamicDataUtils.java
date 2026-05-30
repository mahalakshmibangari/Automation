package com.qentelli.FinalAssessment.utils;

public class DynamicDataUtils {

    public static String getDynamicUsername() {

        return "user"

                + System.currentTimeMillis();
    }

    public static String getDynamicPassword() {

        return "Pass@"

                + System.currentTimeMillis();
    }
}