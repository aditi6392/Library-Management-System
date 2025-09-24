package LibraryManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagement {
    static ArrayList<Book> br = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;
        while (running) {
            System.out.println("\n======Library Management System======");
            System.out.println("1.Add Book");
            System.out.println("2.View all book");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            System.out.println("5.Exit");
            System.out.println("Enter choice:");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewBook();
                    break;
                case 3:
                    borrowBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid input");
            }
        }
        sc.close();
    }

    public static void addBook() {
        System.out.println("Enter Book id:");
        String id = sc.nextLine();

        System.out.println("Enter Title:");
        String title = sc.nextLine();

        System.out.println("Enter Author name:");
        String author = sc.nextLine();

        br.add(new Book(id, title, author));
        System.out.println("Book added succesfully.");

    }

    public static void viewBook() {
        if (br.isEmpty()) {
            System.out.println("No books available");
        }
        for (Book books : br) {
            books.display();
        }
    }

    public static void borrowBook() {
        System.out.println("Enter book id:");
        String id = sc.nextLine();
        for (Book b : br) {
            if (b.id.equals(id)) {
                if (!b.isborrowed) {
                    b.isborrowed = true;
                    System.out.println("You borrowed book:" + b.title);
                } else {
                    System.out.println("Sorry, book already borrowed");
                }
                return;
            }

        }
        System.out.println("Book not found");
    }
    public static void returnBook(){
        System.out.println("Enter book id:");
        String id=sc.nextLine();
        for (Book b:br){

            if (b.id.equals(id)){
                if (b.isborrowed){
                    b.isborrowed=false;
                    System.out.println("You return:"+b.title);
                }
                else{
                    System.out.println("This book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }
}

