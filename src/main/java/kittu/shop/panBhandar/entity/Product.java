package kittu.shop.panBhandar.entity;

	import jakarta.persistence.*;

	@Entity
	@Table(name = "product")
	public class Product {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String name;

	    @ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "category_id")
	    private Category category;

	    @Column(name="price")
	    private double price;

	    @Column(name="quantity")
	    private int quantity;

	    // Constructors
	    public Product() {}

	    public Product(String name, Category category, double price, int quantity) {
	        this.name = name;
	        this.category = category;
	        this.price = price;
	        this.quantity = quantity;
	    }

	    // Getters and Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public Category getCategory() { return category; }
	    public void setCategory(Category category) { this.category = category; }

	    public double getPrice() { return price; }
	    public void setPrice(double price) { this.price = price; }

	    public int getQuantity() { return quantity; }
	    public void setQuantity(int quantity) { this.quantity = quantity; }

	    // Helper method to get category name for JSON response
	    public String getCategoryName() {
	        return category != null ? category.getName() : null;
	    }
	
}
