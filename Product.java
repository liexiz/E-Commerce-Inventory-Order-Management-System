public class Product {
	private int productId, stock;
	private String name;
	private double price;
	private AVLTree <Integer, Integer> listOfReviews;   
// ========== Constructor & Methods ==========
	public Product(int productId, String name, double price, int stock) {
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.stock = stock;
		listOfReviews = new AVLTree<Integer, Integer>();
	}

// ========== To add\remove from stock ==========
	public void addToStock (int stock) {
		this.stock += stock;
	}
	
	public void removeFromStock (int stock) {
		this.stock -= stock;
	}

// ========== To add\remove review ==========
	public void addReview (Integer review) {
		listOfReviews.insert(review, review);
	}
	
	public boolean removeReview(Integer review) {
	    return listOfReviews.removeKey(review);
	}

// ========== To print product's information ==========
	public String toString() {
		    String data = "\n=== Product info ===\n" 
		            + "Product ID: " + productId 
		            + "\nName: " + name 
		            + "\nPrice: " + price 
		            + "\nStock: " + stock;

		    if (stock == -1)
		        data += "\nProduct had been Archived, not available for use";

		    if (!listOfReviews.empty()) {
		        data += "\nProduct reviews (IDs only): ";

		        // ناخذ الريفيو IDs من الـ AVL ونطبعها كـ String بدل ما نطبعها مباشرة
		        LinkedList<Integer> ids = listOfReviews.inOrdertraverseData();
		        ids.findFirst();
		        while (true) {
		            data += "[" + ids.retrieve() + "] ";
		            if (ids.last()) break;
		            ids.findNext();
		        }
		    } else {
		        data += "\nNo reviews for this product";
		    }

		    return data;  
		}

	public String getdataToFile() {
        return productId + ", " + name + ", " + price + ", " + stock; 
    }

// ========== Setters & Getters ==========
	
	public void setStock(int stock) {
		this.stock = stock;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	public void setProductId(int productId) {
		this.productId = productId;
	}

	public void setListOfReviews(AVLTree<Integer, Integer> listOfReviews) {
		this.listOfReviews = listOfReviews;
	}

	public int getProductId() {
		return productId;
	}

	public int getStock() {
		return stock;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	public AVLTree<Integer, Integer> getListOfReviews() {
		return listOfReviews;
	}
}
