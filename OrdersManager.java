
import java.time.LocalDate;
import java.io.File;
import java.util.Scanner;
import java.util.Date;
import java.time.format.DateTimeFormatter;

public class OrdersManager {
	private AVLTree<Integer, Order> listOfOrders = new AVLTree<Integer, Order>();
	Scanner input = new Scanner(System.in);

// ========= Constructor =========
	public OrdersManager(String fileName, AVLTree<Integer, Customer> listOfCustomers) {
		try {
	        File file = new File(fileName);
	        Scanner FilerReader = new Scanner(file);
	        FilerReader.nextLine(); // To skip header line

	        while (FilerReader.hasNext()) {
	            String[] orderData = FilerReader.nextLine().split(",");

	            int orderId = Integer.parseInt(orderData[0]);
	            int customerId = Integer.parseInt(orderData[1]);

	            // Handle product IDs
	            String productsString = orderData[2].replaceAll("\"", "");
	            String[] productsArray = productsString.split(";");
	            Integer[] productIds = new Integer[productsArray.length];

	            for (int i = 0; i < productIds.length; i++)
	                productIds[i] = Integer.parseInt(productsArray[i].trim());

	            double price = Double.parseDouble(orderData[3]);
	            String date = orderData[4];
	            String status = orderData[5];

	            listOfOrders.insert(orderId,new Order(orderId, customerId, productIds, price, date, status));
	            
	            if(listOfCustomers.findkey(customerId)) {
	            	Customer c = listOfCustomers.retrieve();
	            	c.addOrder(orderId);
	            	listOfCustomers.update(customerId, c);
	            }
	        } 
			
			FilerReader.close();
		} catch (Exception e) {
			System.out.println("Error reading file: " + e.getMessage());
		}
	}

// ========= Remove order by ID =========
	public boolean removeOrder(int orderId) {
		if (listOfOrders.findkey(orderId)) {
			if (listOfOrders.retrieve().getStatus().compareToIgnoreCase("cancelled") == 0) {
				System.out.println("The order that you are trying to cancel is already cancelled!");
				return false;
			}
		
			else {
				Order o = listOfOrders.retrieve();
				o.setStatus("cancelled");
				listOfOrders.update(orderId, o);
				System.out.println("The order has been cancelled successfully!");
				return true;
			}
		}
		System.out.println("The order ID has not found!");
		return false;
	}

// ========= Update order status =========
	public boolean UpdateOrder(int orderID) {
		if (listOfOrders.findkey(orderID)) {
			if (listOfOrders.retrieve().getStatus().compareToIgnoreCase("cancelled") == 0) {
				System.out.println("Cannot update an order that has a cancelled status!");
				return false;
			}
		
		Order o = listOfOrders.retrieve();
		
		System.out.println("Enter the new order status (Pending, shipped, delivered)");
		String newStatus = input.next();
		
		while ((newStatus.compareToIgnoreCase("pending") != 0  ) &&
                (newStatus.compareToIgnoreCase("shipped") != 0  ) &&
                (newStatus.compareToIgnoreCase("delivered") != 0  )) {
			System.out.println("Wrong input, please try again!");
            System.out.println("Enter the new order status (Pending, shipped, delivered)");
            newStatus = input.next();
		}
		
		o.setStatus(newStatus);
		listOfOrders.update(orderID, o);

        System.out.println("The status of order with ID " + orderID + "  has been updated to " + newStatus + " successfully!");
        return true;
		}
		System.out.println("The order ID has not found!");
        return false;
    
	}

// ========== Searches for a certain order ID ==========
	public Order searchOrderID(int orderID) {
        if (listOfOrders.findkey(orderID)) 
        	return listOfOrders.retrieve();
        return null;
    }


// ========= Return orders between two dates =========
	public AVLTree<Date, Order> BetweenTwoDates(String date1, String date2) {

		AVLTree<Date, Order> result = new AVLTree<Date, Order>();
	    
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	    LocalDate start = LocalDate.parse(date1, formatter);
	    LocalDate end   = LocalDate.parse(date2, formatter);
	    result = listOfOrders.intervalSearchDate(start, end);
	    return result;
	}

// ========= Search order by ID =========
	public boolean orderIdExists(int id) {
		return listOfOrders.findkey(id);
	}

// ========== Getter ==========
	public AVLTree<Integer, Order> getListOfOrders() {
		return listOfOrders;
	}
}
