package com.Management.springbootmaterial.entities;

import java.util.ArrayList;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="category")
public class Category {

    public static final int ENABLED = 1;
    public static final int DISABLED = 0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    private int enable;

    // @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    // private List<Product> products = new ArrayList<>();
}
