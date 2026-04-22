// Write a program to read the data using java.io.BufferedReader to read the text from a disk file of your computer. The program will not handle the exception declared, which results in compilation error. So, handle them here exception handlers.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q2 {
    public static void main(String[] args) {
        BufferedReader br = null;

        try {
            // Provide the file path (change according to your system)
            br = new BufferedReader(new FileReader("sample.txt"));

            String line;

            // Read file line by line
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } 
        catch (IOException e) {
            System.out.println("Error occurred while reading the file: " + e.getMessage());
        } 
        finally {
            try {
                if (br != null) {
                    br.close();  // Close the file
                }
            } 
            catch (IOException e) {
                System.out.println("Error while closing the file");
            }
        }
    }
}