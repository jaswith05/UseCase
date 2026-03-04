package utils; 

import java.io.BufferedReader; 
import java.io.FileReader; 
import java.io.IOException; 
import java.util.ArrayList; 
import java.util.List; 

public class CSVReader {

    public static List<String[]> readCSV(String filePath) {
        List<String[]> data = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line; 
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] row = line.split(",");

                for (int i = 0; i < row.length; i++) {
                    row[i] = row[i].trim();
                }

                data.add(row);
            }

            br.close();

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("CSV file not found at path: " + filePath + " " + e.getMessage());
        }

        return data;
    }

    public static Object[][] getCSVDataAsObject(String filePath) {
        List<String[]> csvData = readCSV(filePath);
        Object[][] data = new Object[csvData.size()][];

        for (int i = 0; i < csvData.size(); i++) {
            data[i] = csvData.get(i);
        }

        return data;
    }
}