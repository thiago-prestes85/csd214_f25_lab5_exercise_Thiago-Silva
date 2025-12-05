package ca.saultcollege.lab5.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** BookEntity represents a book product. It inherits title, price, and copies from ProductEntity. */

@Entity
@DiscriminatorValue("BOOK")
public class BookEntity extends ProductEntity {

    @Column(nullable = true) // allowed since SINGLE_TABLE
    private String author;

    public BookEntity() {}

    public BookEntity(String title, double price, int copies, String author) {
        super(title, price, copies); // call parent constructor
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "BookEntity{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", price=" + getPrice() +
                ", copies=" + getCopies() +
                ", author='" + author + '\'' +
                '}';
    }
}
