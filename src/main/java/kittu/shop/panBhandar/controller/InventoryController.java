package kittu.shop.panBhandar.controller;

	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kittu.shop.panBhandar.entity.Category;
import kittu.shop.panBhandar.entity.Product;
import kittu.shop.panBhandar.service.InventoryService;

	@RestController
	@RequestMapping("/api")
	public class InventoryController {

	    @Autowired
	    private InventoryService inventoryService;

	    @GetMapping("/inventory")
	    public List<Product> getAllProducts() {
	        return inventoryService.getAllProducts();
	    }

	    @GetMapping("/categories")
	    public List<Category> getAllCategories() {
	        return inventoryService.getAllCategories();
	    }

	    @GetMapping("/inventory/category/{categoryName}")
	    public List<Product> getProductsByCategory(@PathVariable String categoryName) {
	        return inventoryService.getProductsByCategory(categoryName);
	    }

	    @GetMapping("/inventory/low-stock")
	    public List<Product> getLowStockProducts() {
	        return inventoryService.getLowStockProducts();
	    }

	    @GetMapping("/inventory/search")
	    public List<Product> searchProducts(@RequestParam String name) {
	        return inventoryService.searchProducts(name);
	    }

	    @GetMapping("/inventory/{id}")
	    public Product getProductById(@PathVariable Long id) {
	        return inventoryService.getProductById(id);
	    }

	    @GetMapping("/categories/{id}")
	    public Category getCategoryById(@PathVariable Long id) {
	        return inventoryService.getCategoryById(id);
	    }

	    // Health check endpoint for mobile app
	    @GetMapping("/health")
	    public String healthCheck() {
	        return "Backend is running!";
	    }
	
}
