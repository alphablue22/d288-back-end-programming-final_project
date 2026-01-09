package com.example.demo.entities;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "divisions")
@Getter
@Setter
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id")
    private Long id;

    @Column(name = "division")
    private String division_name;

    @Column(name = "create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name = "last_update")
    @UpdateTimestamp
    private Date last_update;

    @ManyToOne(fetch = FetchType.LAZY) //static v
    @JoinColumn(name = "country_id", nullable = false, updatable = false, insertable = false)
    private Country country;

    @Column(name = "country_id")
    private long country_id;

    @OneToMany(mappedBy = "division")
    private Set<Customer> customers;

    // Constructors
    public Division(long id, long country_id) {
        this.id = id;
        this.country_id = country_id;
    }

    public Division() {

    }


    public void setCountry(Country country) {
        setCountry_id(country.getId());
        this.country = country;
    }

}
