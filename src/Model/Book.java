package Model;

public class Book {
    private int id;
    private String title;
    private String author;
    private int stock;

    // Constructor 
    public Book(int id, String title, String author, int stock) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getStock() { return stock; }

    // Reducir en 1 el stock 
    public void reduceStock() { 
        if (stock > 0) stock--; 
    }

    // Representación en String del libro
    @Override
    public String toString() {
        return id + " - " + title + " (" + author + ") Stock: " + stock;
    }
}

