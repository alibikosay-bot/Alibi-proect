package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Book defaultBook = new Book();
        Book book1 = new Book("Abai Zholy", "Mukhtar Auezov", 1942, 4500.0, true);
        Book book2 = new Book("Koshpendiler", "Ilyas Esenberlin", 1969, 5200.0, true);

        Member member1 = new Member("Alibi", 101, 2);
        Librarian librarian1 = new Librarian("Aigerim", 501, 250000.0);

        System.out.println("=== Add a New Book ===");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        Book userBook = new Book(title, author, year, price, true);

        System.out.println("\n=== Before Modification ===");
        System.out.println(defaultBook.getInfo());

        defaultBook.setTitle("Clean Code");
        defaultBook.setAuthor("Robert Martin");
        defaultBook.setYear(2008);
        defaultBook.setPrice(-100);
        defaultBook.setPrice(8000.0);

        System.out.println("=== After Modification ===");
        System.out.println(defaultBook.getInfo());

        System.out.println("\n=== Testing Methods ===");
        book1.borrowBook();
        book1.borrowBook();

        System.out.println("Can " + member1.getName() + " borrow more? " + member1.canBorrowMore());
        member1.addBorrowedBook();

        System.out.println("Librarian annual salary: " + librarian1.calculateAnnualSalary() + " KZT");
        librarian1.giveRaise(30000.0);

        System.out.println("\n=== All Books in Library (Array) ===");
        Book[] books = {defaultBook, book1, book2, userBook};
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i].getInfo());
        }

        System.out.println("\nTotal books created: " + Book.getTotalBooks());

        scanner.close();
    }
}