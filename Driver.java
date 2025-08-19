import java.util.*;

public class Driver {
    public static void main(String[] args) {
        List<Book> books = DatasetReader.readDataset("data.csv");
        
        if (books.isEmpty()) {
            System.out.println("No books found in the dataset.");
            return;
        }
        
        System.out.println("Dataset loaded successfully! Total books: " + books.size());
        System.out.println("================================================");
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Find total number of books by an author");
            System.out.println("2. Show all authors in the dataset");
            System.out.println("3. Show all books by an author");
            System.out.println("4. Classify books by user rating");
            System.out.println("5. Show prices of all books by an author");
            System.out.println("6. Print details of all books");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    findTotalBooksByAuthor(books, scanner);
                    break;
                case 2:
                    showAllAuthors(books);
                    break;
                case 3:
                    showBooksByAuthor(books, scanner);
                    break;
                case 4:
                    classifyBooksByRating(books, scanner);
                    break;
                case 5:
                    showBookPricesByAuthor(books, scanner);
                    break;
                case 6:
                    printAllBookDetails(books);
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void findTotalBooksByAuthor(List<Book> books, Scanner scanner) {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine();
        
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        
        System.out.println("Total number of books by " + authorName + ": " + count);
    }

    public static void showAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        
        System.out.println("All authors in the dataset (" + authors.size() + " unique authors):");
        System.out.println("================================================");
        
        List<String> sortedAuthors = new ArrayList<>(authors);
        Collections.sort(sortedAuthors);
        
        for (String author : sortedAuthors) {
            System.out.println(author);
        }
    }

    public static void showBooksByAuthor(List<Book> books, Scanner scanner) {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine();
        
        List<Book> authorBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                authorBooks.add(book);
            }
        }
        
        if (authorBooks.isEmpty()) {
            System.out.println("No books found for author: " + authorName);
        } else {
            System.out.println("Books by " + authorName + " (" + authorBooks.size() + " books):");
            System.out.println("================================================");
            for (Book book : authorBooks) {
                System.out.println("- " + book.getTitle());
            }
        }
    }

    public static void classifyBooksByRating(List<Book> books, Scanner scanner) {
        System.out.print("Enter rating to search for (e.g., 4.5): ");
        double rating = scanner.nextDouble();
        
        List<Book> matchingBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getUserRating() == rating) {
                matchingBooks.add(book);
            }
        }
        
        if (matchingBooks.isEmpty()) {
            System.out.println("No books found with rating: " + rating);
        } else {
            System.out.println("Books with rating " + rating + " (" + matchingBooks.size() + " books):");
            System.out.println("================================================");
            for (Book book : matchingBooks) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }

    public static void showBookPricesByAuthor(List<Book> books, Scanner scanner) {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine();
        
        List<Book> authorBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                authorBooks.add(book);
            }
        }
        
        if (authorBooks.isEmpty()) {
            System.out.println("No books found for author: " + authorName);
        } else {
            System.out.println("Books and prices by " + authorName + " (" + authorBooks.size() + " books):");
            System.out.println("================================================");
            for (Book book : authorBooks) {
                System.out.println("- " + book.getTitle() + ": $" + book.getPrice());
            }
        }
    }

    public static void printAllBookDetails(List<Book> books) {
        System.out.println("Printing details of all books:");
        System.out.println("================================================");
        for (Book book : books) {
            book.printDetails();
        }
    }
}
