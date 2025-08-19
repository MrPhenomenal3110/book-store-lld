# Book Store LLD Project

This project implements a book management system that reads and analyzes Amazon's Top 50 bestselling books dataset from 2009 to 2019. The dataset contains information about 550 books with details such as title, author, user rating, reviews, price, year, and genre.

## Project Structure

The project consists of three main Java files:

1. **Book.java** - Defines the Book class with all necessary attributes and methods
2. **DatasetReader.java** - Handles reading and parsing the CSV dataset
3. **Driver.java** - Main application with interactive menu and all required functionality

## Features

### Core Functionality

1. **Total number of books by an author**

   - Takes author name as input and returns the count of books written by that author

2. **All authors in the dataset**

   - Displays a complete list of all unique authors in the dataset

3. **Names of all books by an author**

   - Takes author name as input and returns all books written by that author

4. **Classify books by user rating**

   - Takes a rating value and returns all books with that specific rating

5. **Price of all books by an author**
   - Takes author name as input and returns book names with their prices

### Additional Features

- **Print all book details** - Displays comprehensive information for all books
- **Interactive menu system** - User-friendly command-line interface
- **Error handling** - Gracefully handles malformed data and file errors
- **CSV parsing** - Robust CSV parsing that handles quoted fields and commas

## How to Run

### Prerequisites

- Java 8 or higher
- The `data.csv` file in the project directory

### Compilation

```bash
javac *.java
```

### Execution

```bash
java Driver
```

## Usage

1. **Compile the project**: `javac *.java`
2. **Run the application**: `java Driver`
3. **Choose from the interactive menu**:
   - Option 1: Find total books by an author
   - Option 2: Show all authors
   - Option 3: Show books by an author
   - Option 4: Classify books by rating
   - Option 5: Show prices of all books by an author
   - Option 6: Print all book details
   - Option 7: Exit

## Example Usage

```
Dataset loaded successfully! Total books: 550
================================================

Choose an option:
1. Find total number of books by an author
2. Show all authors in the dataset
3. Show all books by an author
4. Classify books by user rating
5. Show prices of all books by an author
6. Print details of all books
7. Exit
Enter your choice (1-7): 1
Enter author name: Stephen King
Total number of books by Stephen King: 4
```

## Architecture Details

### Book Class

- Contains all book attributes with proper encapsulation
- Includes getters, setters, and a `printDetails()` method
- Handles data types appropriately (String, double, int)

### DatasetReader Class

- Implements robust CSV parsing
- Handles quoted fields and commas within quotes
- Skips malformed data lines gracefully
- Returns a List<Book> for easy manipulation

### Driver Class

- Interactive command-line interface
- Implements all required functionality
- Uses Scanner for user input
- Provides clear output formatting

## Error Handling

- **File not found**: Graceful error message if data.csv is missing
- **Malformed data**: Skips lines with invalid data and continues processing
- **Invalid user input**: Handles unexpected input gracefully
- **Number parsing**: Catches and handles number format exceptions
