package kittu.shop.panBhandar.repository;
	
	import org.springframework.data.jpa.repository.JpaRepository;
	import org.springframework.data.jpa.repository.Query;
	import org.springframework.data.repository.query.Param;
	import org.springframework.stereotype.Repository;

import kittu.shop.panBhandar.entity.Product;

import java.util.List;

	@Repository
	public interface ProductRepository extends JpaRepository<Product, Long> {
	    
		@Query(value = "SELECT p.id, p.name, p.price, p.quantity, p.category_id, c.name AS category_name " +
	               "FROM product p JOIN category c ON p.category_id = c.id " +
	               "WHERE c.name = :categoryName",
	       nativeQuery = true)
		List<Product> findByCategoryName(@Param("categoryName") String categoryName);
	    
	    List<Product> findByQuantityLessThan(int quantity);
	    
	    @Query("SELECT p FROM Product p WHERE p.name LIKE %:name%")
	    List<Product> findByNameContaining(@Param("name") String name);
	}
	
	
	


