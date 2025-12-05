package ca.saultcollege.lab5.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.Date;

/*** MagazineEntity represents a magazine product.
* It inherits title, price, and copies from ProductEntity.*/

@Entity
@DiscriminatorValue("MAG")
public class MagazineEntity extends ProductEntity {

    private int orderQty;
    private Date currentIssue;

    public MagazineEntity() {}

    public MagazineEntity(String title, double price, int copies,
                          int orderQty, Date currentIssue) {
        super(title, price, copies);
        this.orderQty = orderQty;
        this.currentIssue = currentIssue;
    }

    public int getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(int orderQty) {
        this.orderQty = orderQty;
    }

    public Date getCurrentIssue() {
        return currentIssue;
    }

    public void setCurrentIssue(Date currentIssue) {
        this.currentIssue = currentIssue;
    }

    @Override
    public String toString() {
        return "MagazineEntity{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", price=" + getPrice() +
                ", copies=" + getCopies() +
                ", orderQty=" + orderQty +
                ", currentIssue=" + currentIssue +
                '}';
    }
}
