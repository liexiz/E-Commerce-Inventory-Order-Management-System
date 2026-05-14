import java.io.File;
import java.util.Scanner;

public class CustomersManager {
	 private AVLTree<Integer, Customer> listOfCustomersID = new AVLTree<Integer, Customer>();
	 private AVLTree<String, Customer> listOfCustomersName = new AVLTree<String, Customer>();
	 Scanner input = new Scanner(System.in);

// ========== To store customers information from file to listOfCustomers ==========
	 public CustomersManager (String nameOfFile) {
		 try {
	            File file = new File(nameOfFile);
	            Scanner FilerReader = new Scanner(file);
	            FilerReader.nextLine(); // To skip header line

	            while (FilerReader.hasNext()) {
	            	//Each field in the line will be in a separate index in the array ProductData
	                String[] customersData = FilerReader.nextLine().split(",");
	                
	                int CustomerId = Integer.parseInt(customersData[0]);
	                String name = customersData[1].trim();
	                String email = customersData[2].trim();
	                
	                listOfCustomersID.insert(CustomerId, new Customer(CustomerId, name, email));
	                listOfCustomersName.insert(name, new Customer(CustomerId, name, email));
	            }
	            FilerReader.close();
	        } catch (Exception ex) {
	            System.out.println("The file cannot be read" + ex.getMessage());
	        }
	 }

// ========== To store recently registered customer's information in listOfCustomers ==========
	 public void registerNewCustomer () {
		 
		 System.out.println("Please enter the following customer information:");
		 System.out.println("Customer ID: ");
		 int customerId = input.nextInt();
		 
		 while(listOfCustomersID.findkey(customerId)) {
			 System.out.println("The ID entered already exists, enter another customer ID: ");
			 customerId = input.nextInt();
		 }
		 
		 System.out.println("Name: ");
		 input.nextLine();
		 String name = input.nextLine();
		 
		 System.out.println("Email: ");
		 String email = input.next();
		 
		 Customer newCustomer = new Customer(customerId, name, email);
		 listOfCustomersID.insert(customerId,newCustomer);
		 listOfCustomersName.insert(name, newCustomer);
		 System.out.println("Customer registered successfully!");
		
	 }

// ========== To view orders history -ID- for a certain customer ==========
	 public void viewOrderHistory() {
		 if (listOfCustomersID.empty()) {
			 System.out.println("No customers found!");
			 return;
		 }
		 
		 System.out.print("Enter the customer ID: ");
		 int customerId = input.nextInt();

		 if (listOfCustomersID.findkey(customerId)) {
			 Customer c = listOfCustomersID.retrieve();
			 AVLTree<Integer, Integer> ordersTree = c.getListOfOrders();

			 if (ordersTree.empty()) {
				 System.out.println("No Orders for this customer yet!");
			 } 
			 else {
				 System.out.println("===== Order history for customer " + customerId + " =====");
				 System.out.print("Order IDs: ");
				 ordersTree.traverseInOrder();   
				 System.out.println();             
			 }
			 return;
		 }

		 System.out.println("No customer found with the given ID!");
	 }

	 
// ========== To return customer's ID ==========
	 public Customer getCustomerID() {

		 if (listOfCustomersID.empty()) {
			 System.out.println("No Customers yet!");
			 return null;
		 }

		 System.out.print("Enter customer ID: ");
		 int customerId = input.nextInt();
		 
		 if (listOfCustomersID.findkey(customerId)) {
			 System.out.print(listOfCustomersID.retrieve());
			 return listOfCustomersID.retrieve();
		 }
			    
		 System.out.println("No Customer found with the given ID!");
		 return null;
			    
	 }

// ========== To print Customers name in alphabetical order ==========
	 public void PrintOrderedNames() {
		 listOfCustomersName.printKeys();
	 }
	 
// ========== Setters & Getters ==========

	 public void setListOfCustomersID(AVLTree<Integer, Customer> listOfCustomersID) {
		 this.listOfCustomersID = listOfCustomersID;
	 }

	 public void setListOfCustomersName(AVLTree<String, Customer> listOfCustomersName) {
		 this.listOfCustomersName = listOfCustomersName;
	 }

	public AVLTree<Integer, Customer> getListOfCustomersID() {
		return listOfCustomersID;
	}

	public AVLTree<String, Customer> getListOfCustomersName() {
		return listOfCustomersName;
	}
	 
}
