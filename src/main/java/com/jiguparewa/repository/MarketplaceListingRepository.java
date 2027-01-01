package com.jiguparewa.repository;
import com.jiguparewa.model.MarketplaceListing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MarketplaceListingRepository extends JpaRepository<MarketplaceListing,Long> {
 List<MarketplaceListing> findAllByOrderByCreatedAtDesc();
}
