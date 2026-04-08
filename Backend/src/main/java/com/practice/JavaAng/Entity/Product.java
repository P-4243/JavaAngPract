package com.practice.JavaAng.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor

@NoArgsConstructor
@Getter
@Setter

@Table(name="SuperMarket_Product")
public class Product {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @JoinColumn(name="category_id")
    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude// Crucial: Prevents toString() from triggering a DB fetch
    @EqualsAndHashCode.Exclude// Crucial: Prevents equals() from triggering a DB fetch
    private Category category;
    private Double price;
    private Integer stock;
    private Boolean isFlashSaleActive;
//    private Double disCountPercentage;
//    private boolean isFlashSalesActive;
    //boolean is a Primitive. It can only ever be true or false. It cannot be null.
//    Primitives cannot hold null. Objects can
    //they might have told you primitives are "faster" because they stay on the Stack memory, while objects go to the Heap.

}
