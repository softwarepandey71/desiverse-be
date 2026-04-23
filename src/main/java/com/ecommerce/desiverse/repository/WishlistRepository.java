package com.ecommerce.desiverse.repository;
import com.ecommerce.desiverse.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    // ✅ user ke saare wishlist items
    List<Wishlist> findByUserId(Long userId);

    // ✅ check item already exists (duplicate avoid)
    boolean existsByUserIdAndProductId(Long userId, Long productId);

    // ✅ remove item
    void deleteByUserIdAndProductId(Long userId, Long productId);

}
