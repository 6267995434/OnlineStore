package kittu.shop.panBhandar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kittu.shop.panBhandar.entity.Category;
import kittu.shop.panBhandar.entity.Product;
import kittu.shop.panBhandar.repository.CategoryRepository;
import kittu.shop.panBhandar.repository.ProductRepository;

	@Service
	public class InventoryService {

	    @Autowired
	    private ProductRepository productRepository;

	    @Autowired
	    private CategoryRepository categoryRepository;

	    public List<Product> getAllProducts() {
	        return productRepository.findAll();
	    }

	    public List<Category> getAllCategories() {
	        return categoryRepository.findAll();
	    }

	    public List<Product> getProductsByCategory(String categoryName) {
	        return productRepository.findByCategoryName(categoryName);
	    }

	    public List<Product> getLowStockProducts() {
	        return productRepository.findByQuantityLessThan(50);
	    }

	    public List<Product> searchProducts(String name) {
	        return productRepository.findByNameContaining(name);
	    }

	    public Product getProductById(Long id) {
	        return productRepository.findById(id).orElse(null);
	    }

	    public Category getCategoryById(Long id) {
	        return categoryRepository.findById(id).orElse(null);
	    }
	
}
