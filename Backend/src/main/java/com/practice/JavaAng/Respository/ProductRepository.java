package com.practice.JavaAng.Respository;

import com.practice.JavaAng.Entity.Category;
import com.practice.JavaAng.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

//    @Query("select c from " +
//            "category c " +
//            "left join fetch " +
//            "c.products " +
//            "where c.name=:name")

@Query("SELECT c FROM Category c LEFT JOIN FETCH c.products WHERE c.catName = :name")
    Optional<Category> findByNameWithProducts(@Param("name") String name);
    //join used over "auto-version" code, to overcome n+1 problem
}
