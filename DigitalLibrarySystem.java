import java.util.*;

public class DigitalLibrarySystem {

    static class Book {
        String title;
        String author;
        String genre;
        boolean isBorrowed = false;
        Book(String title, String author, String genre) {
            this.title = title;
            this.author = author;
            this.genre = genre;
        }

        public String toString() {
            return title + " by " + author + " [" + genre + "] " + (isBorrowed ? "(Borrowed)" : "");
        }
    }

    static class User {
        String username;
        String password;
        List<Book> borrowedBooks = new ArrayList<>();
        User(String username, String password) {
            this.username = username;
            this.password = password;
        }
    }

    static Scanner sc = new Scanner(System.in);
    static Map<String, User> users = new HashMap<>();
    static List<Book> books = new ArrayList<>();
    static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {
        seedBooks();
        System.out.println("=== Welcome to Digital Library System ===");

        while (true) {
            System.out.println("\n1. Admin Login\n2. User Login\n3. User Signup\n4. Exit");
            System.out.print("Choose an option: ");
            int choice = getIntInput();

            if (choice == 1)
                adminLogin();
            else if (choice == 2)
                userLogin();
            else if (choice == 3)
                userSignup();
            else if (choice == 4) {
                System.out.println("Exiting... Goodbye!");
                break;
            } else
                System.out.println("Invalid option!");
        }
    }

    // ADMIN
    static void adminLogin() {
        System.out.print("Enter admin password: ");
        String pass = sc.nextLine();

        if (!pass.equals(ADMIN_PASSWORD)) {
            System.out.println("Incorrect password!");
            return;
        }

        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View All Books\n2. Add Book\n3. Remove Book\n4. View All Users\n5. Logout");
            System.out.print("Choose: ");
            int ch = getIntInput();

            if (ch == 1)
                viewBooks();
            else if (ch == 2)
                addBook();
            else if (ch == 3)
                removeBook();
            else if (ch == 4)
                viewUsers();
            else if (ch == 5) {
                System.out.println("Admin logged out.");
                break;
            } else
                System.out.println("Invalid choice!");
        }
    }

    // USER
    static void userSignup() {
        System.out.print("Enter new username: ");
        String uname = sc.nextLine();
        if (users.containsKey(uname)) {
            System.out.println("Username already exists!");
            return;
        }
        System.out.print("Create password: ");
        String pass = sc.nextLine();

        users.put(uname, new User(uname, pass));
        System.out.println("Account created successfully!");
    }

    static void userLogin() {
        System.out.print("Username: ");
        String uname = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        User user = users.get(uname);
        if (user == null || !user.password.equals(pass)) {
            System.out.println("Invalid credentials!");
            return;
        }

        while (true) {
            System.out.println("\n--- User Menu ---");
            System.out.println("1. View Books\n2. Borrow Book\n3. Return Book\n4. View Borrowed Books\n5. Get Recommendations\n6. Logout");
            System.out.print("Choose: ");
            int ch = getIntInput();

            if (ch == 1)
                viewBooks();
            else if (ch == 2)
                borrowBook(user);
            else if (ch == 3)
                returnBook(user);
            else if (ch == 4)
                viewBorrowedBooks(user);
            else if (ch == 5)
                recommendBooks(user);
            else if (ch == 6) {
                System.out.println("Logged out.");
                break;
            } else
                System.out.println("Invalid option!");
        }
    }

    static void seedBooks() {
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy"));
        books.add(new Book("1984", "George Orwell", "Dystopian"));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "Classic"));
        books.add(new Book("Harry Potter", "J.K. Rowling", "Fantasy"));
        books.add(new Book("The Da Vinci Code", "Dan Brown", "Thriller"));
    }

    static void viewBooks() {
        System.out.println("\n--- Available Books ---");
        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }
    static void addBook() {
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        System.out.print("Enter genre: ");
        String genre = sc.nextLine();

        books.add(new Book(title, author, genre));
        System.out.println("Book added successfully!");
    }

    static void removeBook() {
        viewBooks();
        System.out.print("Enter book number to remove: ");
        int idx = getIntInput() - 1;

        if (idx >= 0 && idx < books.size()) {
            System.out.println("Removed: " + books.remove(idx).title);
        } else {
            System.out.println("Invalid number!");
        }
    }

    static void viewUsers() {
        System.out.println("\n--- Registered Users ---");
        if (users.isEmpty()) {
            System.out.println("No users registered yet!");
            return;
        }
        for (String name : users.keySet()) {
            System.out.println("- " + name);
        }
    }

    static void borrowBook(User user) {
        viewBooks();
        System.out.print("Enter book number to borrow: ");
        int idx = getIntInput() - 1;

        if (idx >= 0 && idx < books.size()) {
            Book b = books.get(idx);
            if (b.isBorrowed) {
                System.out.println("Book already borrowed!");
            } else {
                b.isBorrowed = true;
                user.borrowedBooks.add(b);
                System.out.println("You borrowed: " + b.title);
            }
        } else {
            System.out.println("Invalid number!");
        }
    }

    static void returnBook(User user) {
        if (user.borrowedBooks.isEmpty()) {
            System.out.println("No borrowed books!");
            return;
        }

        System.out.println("\nYour borrowed books:");
        for (int i = 0; i < user.borrowedBooks.size(); i++) {
            System.out.println((i + 1) + ". " + user.borrowedBooks.get(i));
        }
        System.out.print("Enter book number to return: ");
        int idx = getIntInput() - 1;

        if (idx >= 0 && idx < user.borrowedBooks.size()) {
            Book b = user.borrowedBooks.remove(idx);
            b.isBorrowed = false;
            System.out.println("Returned: " + b.title);
        } else {
            System.out.println("Invalid number!");
        }
    }

    static void viewBorrowedBooks(User user) {
        System.out.println("\n--- Borrowed Books ---");
        if (user.borrowedBooks.isEmpty()) {
            System.out.println("No borrowed books yet!");
        } else {
            for (Book b : user.borrowedBooks) {
                System.out.println("- " + b);
            }
        }
    }

    // RECOMMENDATION
    static void recommendBooks(User user) {
        if (user.borrowedBooks.isEmpty()) {
            System.out.println("Borrow some books first to get recommendations!");
            return;
        }

        Map<String, Integer> genreCount = new HashMap<>();
        for (Book b : user.borrowedBooks) {
            genreCount.put(b.genre, genreCount.getOrDefault(b.genre, 0) + 1);
        }

        String favGenre = Collections.max(genreCount.entrySet(), Map.Entry.comparingByValue()).getKey();
        System.out.println("Based on your interest in " + favGenre + " books, you might like:");

        boolean found = false;
        for (Book b : books) {
            if (b.genre.equalsIgnoreCase(favGenre) && !user.borrowedBooks.contains(b)) {
                System.out.println("- " + b);
                found = true;
            }
        }

        if (!found)
            System.out.println("No new recommendations available!");
    }

    static int getIntInput() {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }
}