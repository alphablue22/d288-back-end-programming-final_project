package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "carts")
@Getter
@Setter
public class Cart {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "cart_id")  // Fixing the primary key column name
    private Long id;

    @Column(name = "order_tracking_number")  // Fix snake_case naming
    private String orderTrackingNumber;

    @Column(name = "package_price")
    private BigDecimal package_price;  // Fixed camelCase variable name

    @Column(name = "party_size")
    private int party_size;  // Fixed camelCase variable name

    @Enumerated(EnumType.STRING)  // Ensures StatusType is stored as a string
    @Column(name = "status")
    private StatusType status;

    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;  // Fixed camelCase variable name

    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;  // Fixed camelCase variable name

    // Many-to-One relationship with Customer
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)  // Foreign key reference
    private Customer customer;

    // One-to-Many relationship with CartItem
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CartItem> cartItem = new HashSet<>();

    public void add(CartItem cartItem) {
        if (cartItem != null) {
            if (this.cartItem == null) {
                this.cartItem = new HashSet<>();
            }
            this.cartItem.add(cartItem);
            cartItem.setCart(this);
        }
    }

    public Cart(){

    }
}