package library;

public class Book {
    private String title;
    private String author;
    private int year;
    private double price;
    private boolean isAvailable;

    private static int totalBooks = 0;

    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.year = 0;
        this.price = 0.0;
        this.isAvailable = true;
        totalBooks++;
    }

    public Book(String title, String author, int year, double price, boolean isAvailable) {
        this.title = title;
        this.author = author;
        setYear(year);
        setPrice(price);
        this.isAvailable = isAvailable;
        totalBooks++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        } else {
            System.out.println("Invalid year! Setting default year 2024.");
            this.year = 2024;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative! Setting price to 0.");
            this.price = 0.0;
        }
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public String getInfo() {
        String status = isAvailable ? "Available" : "Borrowed";
        return title + " by " + author + " (" + year + "), Price: " + price + " KZT, Status: " + status;
    }

    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("You successfully borrowed: " + title);
        } else {
            System.out.println("Sorry, " + title + " is already borrowed.");
        }
    }
}