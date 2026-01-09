package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name="customers")
@Getter
@Setter

public class Customer {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "customer_first_name", nullable = false)
    private String firstName;

    @Column(name = "customer_last_name", nullable = false)
    private String lastName;

    @Column(name = "phone", nullable = false)
    private String phone;

    @Column(name = "postal_code", nullable = false)
    private String postal_code;

    @ManyToOne
    @JoinColumn(name = "division_id", nullable = false)
    private Division division;

    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "customer")
    private Set<Cart> carts;

    public Customer() {

    }


    public void add(Cart cart) {
        if (carts == null) {
            carts = new HashSet<>();
        } else {
            carts.add(cart);
            cart.setCustomer(this);
        }
    }

    // Constructors, Getters, Setters
    // Constructor requiring phone number
    public Customer(String address, String firstName, String lastName, String postal_code, String phone, Division division) {
        this.address = address;
        this.firstName = firstName;
        this.lastName = lastName;
        this.postal_code = postal_code;
        this.phone = phone;
        this.division = division;


    }
}
