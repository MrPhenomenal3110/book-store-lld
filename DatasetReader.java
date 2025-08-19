import java.io.*;
import java.util.*;

public class DatasetReader {
    
    public static List<Book> readDataset(String filename) {
        List<Book> books = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean firstLine = true; // Skip header row
            
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                
                // Parse CSV line, handling commas within quotes
                String[] fields = parseCSVLine(line);
                
                // Check if we have all required fields
                if (fields.length >= 7) {
                    try {
                        String title = fields[0].trim();
                        String author = fields[1].trim();
                        double userRating = Double.parseDouble(fields[2].trim());
                        int reviews = Integer.parseInt(fields[3].trim());
                        double price = Double.parseDouble(fields[4].trim());
                        int year = Integer.parseInt(fields[5].trim());
                        String genre = fields[6].trim();
                        
                        Book book = new Book(title, author, userRating, reviews, price, year, genre);
                        books.add(book);
                    } catch (NumberFormatException e) {
                        // Skip malformed lines
                        System.err.println("Skipping malformed line: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        return books;
    }
    
    // Helper method to parse CSV line, handling commas within quotes
    private static String[] parseCSVLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(currentField.toString());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        
        // Add the last field
        fields.add(currentField.toString());
        
        return fields.toArray(new String[0]);
    }
}
