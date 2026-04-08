package com.practice.JavaAng.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Builder
@AllArgsConstructor

@NoArgsConstructor
@Getter
@Setter

public class Category {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String catName;

    @OneToMany(mappedBy = "category",fetch=FetchType.LAZY)
    private List<Product> products;


}
