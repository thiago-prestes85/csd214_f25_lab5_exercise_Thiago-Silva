package ca.saultcollege.lab5.entities;

import jakarta.persistence.*;
import java.util.Objects;

/*** ProductEntity is the abstract base class for all publication products.
 * It uses SINGLE_TABLE inheritance so all subclasses share the same table.*/


@Entity
@Table(name = "products")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "product_type",
        discriminatorType = DiscriminatorType.STRING,
        length = 20
)
public abstract class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private int copies;

    // ===== Constructors =====
    public ProductEntity() {}

    public ProductEntity(String title, double price, int copies) {
        this.title = title;
        this.price = price;
        this.copies = copies;
    }

    // ===== Getters & Setters =====
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    public int getCopies() { return copies; }

    public void setCopies(int copies) { this.copies = copies; }

    // ===== Utility =====
    @Override
    public String toString() {
        return "ProductEntity{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", copies=" + copies +
                '}';
    }
}
