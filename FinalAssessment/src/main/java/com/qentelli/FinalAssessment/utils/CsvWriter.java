package com.qentelli.FinalAssessment.utils;

import java.io.FileWriter;
import java.io.IOException;

public class CsvWriter {

    public static void saveCredentials(String username, String password) {
        String filePath = "src/main/resources/testdata/generatedUsers.csv";

        try (FileWriter writer = new FileWriter(filePath, true)) {

            // append mode = true
            writer.append(username)
                  .append(",")
                  .append(password)
                  .append("\n");

            System.out.println("Credentials saved successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}