package com.qentelli.FinalAssessment.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CsvReader {
	 public static String[] getRegistrationData(
	            String filePath,
	            int rowNumber) {

	        String line = "";

	        try {

	            BufferedReader br =
	                    new BufferedReader(
	                            new FileReader(filePath));

	            int currentRow = -1;

	            while ((line = br.readLine()) != null) {

	                currentRow++;

	                // Skip header row
	                if(currentRow == 0) {
	                    continue;
	                }

	                if(currentRow == rowNumber) {

	                    br.close();

	                    return line.split(",");
	                }
	            }

	            br.close();

	        }

	        catch(Exception e) {

	            e.printStackTrace();
	        }

	        return null;
	    }

    public static String[] getTestData(
            String filePath,
            int rowNumber)
            throws IOException {

        BufferedReader reader =
                new BufferedReader(
                        new FileReader(filePath));

        String line;
        int currentRow = -1;

        while((line = reader.readLine()) != null){

            currentRow++;

            if(currentRow == rowNumber){

                reader.close();

                return line.split(",");
            }
        }

        reader.close();

        return null;
    }

    public static String[] getLatestCredentials(
            String filePath)
            throws IOException{

        BufferedReader reader =
                new BufferedReader(
                        new FileReader(filePath));

        String line;
        String lastLine=null;

        while((line=reader.readLine())!=null){

            lastLine=line;
        }

        reader.close();

        if(lastLine!=null){

            return lastLine.split(",");
        }

        return null;
    }
}