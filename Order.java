import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Order {
	private int orderId;
	private int customerId;
	private AVLTree <Integer, Integer> products;  
	private double totalPrice;
	private LocalDate orderDate;
	private String status;

// ========= Constructor =========
	
	public Order() {
		orderId = 0;
		customerId = 0;
		totalPrice = 0;
	    status = "";
	    products = new AVLTree<Integer, Integer>();
	}
	public Order(int orderId, int customerId, Integer [] productIds, double totalPrice, String orderDate, String status) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.totalPrice = totalPrice;
		if (orderDate.contains("/")) {
	        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        this.orderDate = LocalDate.parse(orderDate, f);
	    } else {
	        this.orderDate = LocalDate.parse(orderDate);
	    }
	    this.status = status;
	    products = new AVLTree<Integer, Integer>();
	    
	    for (int i = 0 ; i < productIds.length; i++)
	          products.insert(productIds[i], productIds[i]);
	}

// ========== Adds\removes product to a specific order ========== 
	public void addProduct (Integer product){
        products.insert(product, product);
    }

    public boolean removeProduct( Integer P){
    	return products.removeKey(P);
    }
   
// ========== To print order's information ==========
    public String toString() {
    	    String data =  "Order ID: " + orderId +
    	                   "\nCustomer ID: " + customerId +
    	                   "\nOrder date: " + orderDate +
    	                   "\nOrder status: " + status;

    	    if (!products.empty()) {

    	        data += "\nOrder products: ";
    	        LinkedList<Integer> ids = products.inOrdertraverseData();

    	        ids.findFirst();
    	        while (true) {
    	            data += "[" + ids.retrieve() + "] ";

    	            if (ids.last()) break;
    	            ids.findNext();
    	        }
    	    }

    	    data += "\nTotal price: " + totalPrice;
    	    return data;
    }
    
    public String getdataToFile () {
    	String data = "";
		if (!products.empty())
			data += products;
		data = data.replaceAll(",", ";");
		
		return orderId + ", " + customerId + ", " + orderDate + ", " + status + ", " + data + ", " + totalPrice;
	}
// ========= Setters & Getters =========    
	public void setStatus(String status) {
		this.status = status;
	}

	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public void setProducts(AVLTree<Integer, Integer> products) {
		this.products = products;
	}

	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}

	public int getOrderId() {
		return orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public AVLTree<Integer, Integer> getProducts() {
		return products;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public LocalDate getOrderDate() {
		return orderDate;
	}

	public String getStatus() {
		return status;
	}
}

