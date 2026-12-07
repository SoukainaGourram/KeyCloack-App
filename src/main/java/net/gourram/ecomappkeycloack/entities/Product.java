package net.gourram.ecomappkeycloack.entities;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import net.gourram.ecomappkeycloack.entities.Product;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder @ToString
public class Product {
    @Id
    private String id;
    private String name;
    private double price;
    private int  quantity;


}
