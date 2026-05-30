package com.qentelli.FinalAssessment.utils;
 
import java.time.LocalDateTime;

import java.time.format.DateTimeFormatter;
 
public class DateUtils {
 
    public static String getCurrentTimestamp() {
 
        DateTimeFormatter formatter =

                DateTimeFormatter.ofPattern(

                        "yyyyMMddHHmmss");
 
        return LocalDateTime.now()

                .format(formatter);

    }

}
 