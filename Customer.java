
public class Customer {
	private int customerId;
	private String name, email;
	private AVLTree <Integer, Integer> listOfOrders;

// ========== Constructor & Methods ==========
	public Customer (int customerId, String name, String email) {
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		listOfOrders = new AVLTree <Integer, Integer> ();
	}

// ========== Adds\removes order to a specific customer ========== 
	public void addOrder (int orderId) {
		listOfOrders.insert(orderId, orderId);
	}
	
	public boolean removeOrder (int orderId) {
		return listOfOrders.removeKey(customerId);
	}

// ========== To print customer's information ==========
	public String toString () {
	    String data = "=== Customer info ===\n" 
	            + "Customer ID: " + customerId 
	            + "\nName: " + name 
	            + "\nEmail: " + email;

	    if (!listOfOrders.empty()) {
	        data += "\nCustomer orders: ";
	        data += getOrdersAsString(listOfOrders) + "\n";
	    } 
	    else {
	        data += "\nCustomer orders: none" + "\n";
	    }

	    return data;
	}

	private String getOrdersAsString(AVLTree<Integer,Integer> tree) {
	    StringBuilder sb = new StringBuilder();
	    LinkedList<Integer> orders = tree.inOrdertraverseData(); 

	    if (!orders.empty()) {
	        orders.findFirst();
	        while (true) {
	            sb.append("[").append(orders.retrieve()).append("] ");

	            if (orders.last()) break;
	            orders.findNext();
	        }
	    }

	    return sb.toString();
	}

	
	public String getdataToFile () {
		return customerId + "," + name + "," + email ;
	}
	
// ========== Setters & Getters ==========
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}	

	public void setListOfOrders(AVLTree<Integer, Integer> listOfOrders) {
		this.listOfOrders = listOfOrders;
	}
	
	public int getCustomerId() {
		return customerId;
	}
	
	public String getName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}

	public AVLTree<Integer, Integer> getListOfOrders() {
		return listOfOrders;
	}
}

