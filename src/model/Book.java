package model;

public class Book {

    private String title;
    private String author;
    private int price;
    private String imagePath;
    private String category; // <-- new field

    public Book(String title, String author, int price, String imagePath, String category) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.imagePath = imagePath;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPrice() {
        return price;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getCategory() {
        return category;
    }
    
}
