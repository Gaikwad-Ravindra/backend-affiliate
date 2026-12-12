package com.affiliate.backend.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity   // Hibernate la sangto: ha class mhanje database table ahe
@Data     // Lombok: getter, setter, toString automatic banavto (tula lihaychi garaj nahi)
public class Category {

    @Id                                                   // ha primary key ahe
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // id automatic vadhto (1, 2, 3...)
    private Long id;

    @Column(nullable = false)   // rikama (null) chalnar nahi
    private String name;        // Laptops

    @Column(nullable = false, unique = true)   // rikama nahi + duplicate nahi
    private String slug;                       // laptops (URL madhe vaparnar)
}