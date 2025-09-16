package com.crio.OnlineGrocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.crio.OnlineGrocery.entity.GroceryItem;
public interface GroceryIemRepository extends JpaRepository<GroceryItem, Long>{
}
