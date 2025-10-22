package com.Management.springbootmaterial.entities;

import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "product")
public class Product {

    public static final int ENABLED = 1;
    public static final int DISABLED = 0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    private long price;

    private int quantity;

    private String unit;

    @Column(name = "description",columnDefinition = "TEXT")
    @Lob
    private String description;

    private int enable;

    // @ManyToOne
    // @JoinColumn(name = "category_id")
    // private Category category;


    @ManyToMany
    @JoinTable(
            name = "product_category",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> category;
}
