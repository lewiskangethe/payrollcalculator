package com.pluralsight;

import java.io.FileReader;
import java.io.IOException;

public class Employee2 {
    public static void main(String[] args) {
        class BufferedFileReader {
            public static void main(String[] args) {
                try (FileReader reader = new FileReader("\"C:\\Users\\kamau\\Downloads\\DataFiles\\DataFiles\\employees.csv\"")) {
                    char[] buffer = new char[1024];
                    int numChars;
                    while ((numChars = reader.read(buffer)) != -1) {
                        System.out.print(new String(buffer, 0, numChars));
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

}
