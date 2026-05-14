import java.time.LocalDate;
import java.util.Date;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static Scanner input = new Scanner(System.in);

    // Products
    public static ProductsManager loadProducts = new ProductsManager("prodcuts.csv");
    public static AVLTree<Integer, Product> products = loadProducts.getListOfProducts();

    // Customers
    public static CustomersManager loadCustomers = new CustomersManager("customers.csv");
    public static AVLTree<Integer, Customer> customers = loadCustomers.getListOfCustomersID();

    // Orders
    public static OrdersManager loadOrders = new OrdersManager("orders.csv",loadCustomers.getListOfCustomersID());     
    public static AVLTree<Integer, Order> orders = loadOrders.getListOfOrders(); 

    // Reviews
    public static ReviewsManager loadReviews = new ReviewsManager("reviews.csv",loadProducts.getListOfProducts()); 
    public static LinkedList<Review> reviews = loadReviews.getreviewsData();


    // ========== Main Method ==========
    public static void main(String[] args) {
    	System.out.println("Loading data from CSV files ...");
    	System.out.println("Data has been loaded from CSV files Successfully!");
        int choice;

        do {
            System.out.println("========== Main Menu ==========");
            System.out.println("1. Products menu");
            System.out.println("2. Customers menu");
            System.out.println("3. Orders menu");
            System.out.println("4. Reviews menu");
            System.out.println("5. Exit with saving all data to files");
            System.out.println("6. Exit without saving");
            System.out.println("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                // ========== Products ==========
                case 1:
                	int ProChoice;
                    do {
                        System.out.println("========== Products Menu ==========");
                        System.out.println("1. Add a new product");
                        System.out.println("2. Remove a product");
                        System.out.println("3. Update a product -name, price, stock-");
                        System.out.println("4. Search By ID");
                        System.out.println("5. Search products by name");
                        System.out.println("6. List all products within a price range ");
                        System.out.println("7. Track all Out-of-stock products");
                        System.out.println("8. Display all Customers Who Reviewed specific product sorted by Rating");
                        System.out.println("9. Display all Customers Who Reviewed specific product sorted by Customer ID");
                        System.out.println("10. Return to the Main menu");
                        System.out.println("Enter your choice: ");
                        ProChoice = input.nextInt();
                        switch (ProChoice) {
                            case 1:
                                loadProducts.addProduct();
                                break;
                            case 2:
                                loadProducts.removeProduct();
                                break;
                            case 3:
                                boolean isUpdated = loadProducts.updateProduct();
                                
                                if (isUpdated)
                                	System.out.println("Product is updated Successfully!");
                                break;
                            case 4:
                                Product product = loadProducts.searchProductByID();
                                if (product != null)
                                    System.out.println(product);
                                break;
                            case 5:
                                Product pro = loadProducts.searchProductByName();
                                if (pro != null)
                                    System.out.println(pro);
                                break;
                            case 6:
                            	System.out.println("Please enter the following information:");
                                System.out.println("min price :");
                                double minPrice = input.nextDouble();
                                System.out.println("max price :");
                                double maxPrice = input.nextDouble();
                                
                                while (minPrice >= maxPrice) {
                                    System.out.println("Wrong input, try again!");
                                    System.out.println("min price :");
                                    minPrice = input.nextDouble();
                                    System.out.println("max price :");
                                    maxPrice = input.nextDouble();
                                }
                                LinkedList<Product> data = loadProducts.getPriceRange(minPrice, maxPrice);
                                if (data.empty())
                                     System.out.println("No products in this range");
                                else {
                                	if (data.empty())
                                        System.out.println("Empty data");
                                    else {
                                        data.findFirst();
                                        while (!data.last()) {
                                            System.out.println(data.retrieve().toString());
                                            data.findNext();
                                        }
                                        System.out.println(data.retrieve().toString());
                                    }      		
                                }
                            	break;
                            case 7:
                                loadProducts.outOfStockProducts();
                                break;
                            case 8:
                            	customersReviewedProductSortedByRating();
                            	break;
                            case 9:
                            	customersReviewedProductSortedByCustomerId();
                            	break;
                            case 10:
                            	break;
                            default:
                                System.out.println("You have entered a wrong value, please try again");
                        }
                    } while (ProChoice != 10);
                    break;

                // ========== Customers ==========
                case 2:
                	int custChoice;
                    do {
                        System.out.println("========== Customer Menu ==========");
                        System.out.println("1. Register a new customer");
                        System.out.println("2. Place a new order for a specific customer");
                        System.out.println("3. View order history for a specific customer");
                        System.out.println("4. Extract reviews from a specific customer for all products.");
                        System.out.println("5. List all customers sorted Alphabetically.");
                        System.out.println("6. Search for a customer ID.");
                        System.out.println("7. Return to the Main menu");
                        System.out.println("Enter your choice: ");
                        custChoice = input.nextInt();
                        switch (custChoice) {
                            case 1:
                                loadCustomers.registerNewCustomer();
                                break;
                            case 2:
                                PlaceOrder();
                                break;
                            case 3:
                                loadCustomers.viewOrderHistory();
                                break;
                            case 4:
                                AllReviewsForCustomer();
                                break;
                            case 5:
                            	loadCustomers.PrintOrderedNames();
                            	break;
                            case 6:
                            	loadCustomers.getCustomerID();
                            	break;
                            case 7:
                                break;
                            default:
                                System.out.println("You have entered a wrong value, please try again");
                        }
                    } while (custChoice != 7);
                    break;

                // ========== Orders ==========
                case 3:
                	int ordChoice;
                    do {
                        System.out.println("========== Orders Menu ==========");
                        System.out.println("1. Place a new Order");
                        System.out.println("2. Cancel an Order");
                        System.out.println("3. Update an Order -Status-");
                        System.out.println("4. Search By ID");
                        System.out.println("5. All orders between two dates");
                        System.out.println("6. Return to the Main menu");
                        System.out.println("Enter your choice: ");
                        ordChoice = input.nextInt();

                        switch (ordChoice) {
                            case 1:
                                PlaceOrder();
                                break;
                            case 2:
                            	System.out.println("Enter order id :");
                                int oid = input.nextInt();
                                loadOrders.removeOrder(oid);
                                break;
                            case 3:
                                System.out.println("update to new status...");
                                if (orders.empty())
                                    System.out.println("empty Orders data");
                                else {
                                    System.out.println("Enter order ID: ");
                                    int orderID = input.nextInt();
                                    loadOrders.UpdateOrder(orderID);
                                }
                                break;
                            case 4:
                            	System.out.println("Enter order ID :");
                                int orderId = input.nextInt();
                                if (orders.find(orderId))
                                    System.out.println(orders.retrieve());
                                else
                                    System.out.println("Order Id is not found!");
                                break;
                            case 5:
                                System.out.println("Enter first date (dd/MM/yyyy)");
                                String date1 = input.next();

                                System.out.println("Enter second date (dd/MM/yyyy)");
                                String date2 = input.next();

                                AVLTree<Date, Order> o = loadOrders.BetweenTwoDates(date1, date2);
                                o.printData();
                                break;
                            case 6:
                                break;
                            default:
                                System.out.println("You have entered a wrong value, please try again");
                        }
                    } while (ordChoice != 6);
                    break;

                // ========== Reviews ==========
                case 4:
                	int revchoice;
                    do {
                        System.out.println("========== Reviews Menu ==========");
                        System.out.println("1. Add review");
                        System.out.println("2. Edit review -rating, comment-");
                        System.out.println("3. Get an average rating for a product");
                        System.out.println("4. Top 3 products most rated");
                        System.out.println("5. Common products with an average rating 4 and more between 2 customers");
                        System.out.println("6. Top 3 products with highest average rating");
                        System.out.println("7. Return to the Main menu");
                        System.out.println("Enter your choice: ");
                        revchoice = input.nextInt();
                        switch (revchoice) {
                            case 1:
                                AddNewReview();
                                break;
                            case 2:
                                loadReviews.editReview();
                                break;
                            case 3:
                            	System.out.println("Enter product ID to Get an average rating: ");
                                int pid = input.nextInt();

                                while (!products.find(pid)) {
                                    System.out.println("Wrong input, please try again!");
                                        System.out.println("Enter product ID: ");
                                    pid = input.nextInt();
                                }
                                float AVG = averageRating(pid);
                                System.out.println("Average Rating for " + pid + " is " + AVG);
                                break;
                            case 4:
                            	top3ProductsReviewd(); 
                                break;
                            case 5:
                                Customer cid1 = loadCustomers.getCustomerID();
                                Customer cid2 = loadCustomers.getCustomerID();
                                if (cid1!=null && cid2!= null)
                                commonProducts(cid1.getCustomerId(), cid2.getCustomerId());
                                else
                                	System.out.println("One or both customers are not found!");
                                break;
                            case 6:
                            	top3Products();
                            	break;
                            case 7:
                                break;
                            default:
                                System.out.println("You have entered a wrong value, please try again");
                        }
                    } while (revchoice != 7);
                    break;
                    
                case 5:
                System.out.println("Exit with saving all data to files");

                  	customers.LoadToFile("customers.txt");
                    System.out.println("Data has been loaded to customers.txt successfully!");

                    products.LoadToFile("products.txt");
                    System.out.println("Data has been loaded to products.txt successfully!");

                    reviews.LoadToFile("reviews.txt");
                    System.out.println("Data has been loaded to reviews.txt successfully!");

                    orders.LoadToFile("orders.txt");
                    System.out.println("Data has been loaded to orders.txt successfully!");
                    break;


                case 6:
                    System.out.println("See you later!");
                    break;

                default:
                    System.out.println("You have entered a wrong value, please try again");
            }
        } while (choice != 5 && choice != 6);
    }

// ========== Adds a new review to a product ==========
    public static void AddNewReview() {
    	System.out.println("Enter cutomer Id :");
        int cID =input.nextInt();
        while (!customers.find(cID)) {
            System.out.println("Customer ID dose not exist, enter another one: ");
            cID =input.nextInt();
        }
        
        System.out.println("Enter product ID :");
        int pID =input.nextInt();
        while (!products.find(pID)) {
            System.out.println("Product ID dose not exist, enter another one: ");
            pID =input.nextInt();
        }
        
        loadReviews.addReview(cID, pID);
    }

// ========== Places an order for a specific customer ==========
	public static void PlaceOrder() {
		Order new_order = new Order ();
        int total_price = 0;
        
        System.out.println("Enter order ID: ");
        int oid = input.nextInt();
        while (orders.find(oid)) {
            System.out.println("Order ID is already exists, enter another one: ");
            oid = input.nextInt();
        }
        new_order.setOrderId(oid);
        
        System.out.println("Enter customer ID:");
        int cid = input.nextInt();
        while(!customers.find(cid)) {
            System.out.println("Customer ID dose not exist, enter another one: ");
            cid = input.nextInt();
        }
        new_order.setCustomerId(cid);
        Customer cus = customers.retrieve();
        cus.addOrder(oid);
        customers.update(cus);
        char answer = 'y';
        
        while (answer == 'y' || answer == 'Y') {
            System.out.println("Enter product ID:");
            int pid = input.nextInt();
           
            if (products.find(pid)) {
                    if (products.retrieve().getStock() == 0)
                        System.out.println("The product is out of stock");
                    else {
                        Product pp = products.retrieve();
                        pp.setStock(pp.getStock()-1);
                        products.update(pp);
                        new_order.addProduct(pid);
                    
                        System.out.println("product has been added Successfully!");
                        
                        total_price += pp.getPrice();
                    }
            }
            else
                System.out.println("Product ID dose not exist!");
                
            
            System.out.println("Do you want to add more products? (Y/N)");
            answer = input.next().charAt(0);
        }
        
        new_order.setTotalPrice(total_price);
        
        System.out.println("Enter date (dd/mm/yyyy)");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate Ldate = LocalDate.parse(input.next(), formatter);
        new_order.setOrderDate(Ldate);
 
        System.out.println("Enter status (pending, shipped, delivered)");
        new_order.setStatus(input.next());
        
        orders.insert(new_order.getOrderId(), new_order);
           
        System.out.println("Order had been added Successfully!");
        System.out.println(new_order);
	}
	

// ========== Returns average rating for a product ==========	
	public static float averageRating(int productId) {
		if (reviews.empty())
	        return 0;
		
        int counter =0;
        float rate = 0;
        
        reviews.findFirst();
        while (true){
            if (reviews.retrieve().getProductId() == productId) {
                counter ++;
                rate += reviews.retrieve().getRating();
            }
            if (reviews.last())
            	break;
            
            reviews.findNext();
        }
        
        if (counter == 0)
            return 0;
        
        return (rate/counter);
    }

// ========== Prints common products between two customers ==========
	public static void commonProducts( int customerId1 , int customerId2) {
        LinkedList<Integer> pcustomer1 = new LinkedList<Integer> ();
        LinkedList <Integer> pcustomer2 = new LinkedList <Integer> ();
        
        reviews = loadReviews.getreviewsData();
        
        if (!reviews.empty()) {
            reviews.findFirst();

            while (true) {
                int cid = reviews.retrieve().getCustomerId();
                int pid = reviews.retrieve().getProductId();

                
                // CUSTOMER 1
                if (cid == customerId1 ) {
                    boolean found1 = false;

                    if (!pcustomer1.empty()) {
                        pcustomer1.findFirst();
                        while (true) {
                            if (pcustomer1.retrieve() == pid) {
                                found1 = true;
                                break;
                            }
                            if (pcustomer1.last()) break;
                            pcustomer1.findNext();
                        }
                    }

                    if (!found1)
                        pcustomer1.insert(pid);
                }
                // CUSTOMER 2
                if (cid == customerId2 ) {
                    boolean found2 = false;

                    if (!pcustomer2.empty()) {
                        pcustomer2.findFirst();
                        while (true) {
                            if (pcustomer2.retrieve() == pid) {
                                found2 = true;
                                break;
                            }
                            if (pcustomer2.last()) break;
                            pcustomer2.findNext();
                        }
                    }

                    if (!found2)
                        pcustomer2.insert(pid);
                }

                if (reviews.last())
                    break;
                reviews.findNext();
            }

            
            // PRINT pcustomer1
           
            if (pcustomer1.empty())
                System.out.println("pcustomer1 is empty!");
            else {
                System.out.print("Customer 1 Products: ");
                pcustomer1.findFirst();
                while (true) {
                    System.out.print(pcustomer1.retrieve() + " ");
                    if (pcustomer1.last()) break;
                    pcustomer1.findNext();
                }
                System.out.println();
            }

           
            // PRINT pcustomer2
           
            if (pcustomer2.empty())
                System.out.println("pcustomer2 is empty!");
            else {
                System.out.print("Customer 2 Products: ");
                pcustomer2.findFirst();
                while (true) {
                    System.out.print(pcustomer2.retrieve() + " ");
                    if (pcustomer2.last()) break;
                    pcustomer2.findNext();
                }
                System.out.println();
            }

            
            // COMMON PRODUCTS WITH AVG RATE
           

            LinkedPQ<Product> averageRate = new LinkedPQ<Product>();

            if (!pcustomer1.empty() && !pcustomer2.empty()) {

                pcustomer1.findFirst();
                while (true) {
                    int productId = pcustomer1.retrieve();

                    // check if productId exists in pcustomer2
                    boolean exists = false;

                    if (!pcustomer2.empty()) {
                        pcustomer2.findFirst();
                        while (true) {

                            if (productId == pcustomer2.retrieve()) {
                                exists = true;
                                break;
                            }

                            if (pcustomer2.last())
                            	break;
                            pcustomer2.findNext();
                        }
                    }

                    if (exists) {
                        float avg = averageRating(productId);
                        if (avg >= 4) {
                            Product p = loadProducts.getProductInfo(productId);
                            averageRate.enqueue(p, avg);
                        }
                    }

                    if (pcustomer1.last()) 
                    	break;
                    pcustomer1.findNext();
                }

                // print result
                System.out.println("Common Products with average rating >= 4:");
                while (averageRate.length() > 0) {
                    PQElement<Product> pr = averageRate.serve();
                    
                    System.out.println("Product" + pr.data.getProductId() + ": " + pr.data.getName() +
                                       " with rating :" + pr.getP());
                    System.out.println(pr.data);
                    System.out.println();
                }

            } else {
                System.out.println("There are no common products between the two customers!");
            }

        } else {
            System.out.println("Reviews not available for all products");
        }
    }
	
// ========== Displays top three products with highest rating ==========
	public static void top3Products() {
		LinkedPQ<Product> top3 = new LinkedPQ<Product> ();
        LinkedList<Product> allProducts = products.inOrdertraverseData();
        
        if (!allProducts.empty()) {
            allProducts.findFirst();
            while (!allProducts.last()) {
                Product p = allProducts.retrieve();
                float AVGrating = averageRating (p.getProductId());
                top3.enqueue(p, AVGrating);
                
                allProducts.findNext();
            }
            Product p = allProducts.retrieve();
            float AVGrating = averageRating (p.getProductId());
            top3.enqueue(p, AVGrating);
        }
        
        System.out.println("top 3 products that has the highest average rating ordered from most to least: ");
        for ( int j = 1 ; j <= 3 && top3.length() > 0 ; j++) {
            PQElement<Product> top = top3.serve();
            System.out.println("Product " + j + " | ID: " + top.data.getProductId() 
                    + ", Name: " + top.data.getName() + ", average rating: " + top.p );
        }
    }
	
// ========== Returns all reviews for a customer ==========
	public static LinkedList<Review> AllReviewsForCustomer() {
	    System.out.println("Enter customer ID:");
	    int cid = input.nextInt();
	    while (!customers.find(cid)) {
	        System.out.println("Customer ID does not exist, enter another one: ");
	        cid = input.nextInt();
	    }
	    // Collect reviews
	    LinkedList<Review> selectedReviews = new LinkedList<>();
	    reviews.findFirst();
	    while (true) {
	        if (reviews.retrieve().getCustomerId() == cid)
	            selectedReviews.insert(reviews.retrieve());

	        if (reviews.last()) break;
	        reviews.findNext();
	    }
	    // Print result
	    if (selectedReviews.empty()) {
	        System.out.println("No reviews for customer with ID " + cid + "!");
	    } else {
	        selectedReviews.findFirst();

	        while (true) {

	            Review r = selectedReviews.retrieve();
	            int pid = r.getProductId();

	            // Print product info first
	            if (products.find(pid))
	                System.out.println(products.retrieve());
	            else
	                System.out.println("Product not found (maybe deleted).");

	            // THEN print review info
	            System.out.println("=== Review details Written by customer ID " + cid + " ===");
	            System.out.println(r);
	            System.out.println();

	            if (selectedReviews.last()) 
	            	break;
	            selectedReviews.findNext();
	        }
	    }
	    return selectedReviews;
	}

// ========== Prints customers who reviewed a product sorted by their rating ==========
	public static void customersReviewedProductSortedByRating() {
		LinkedPQ<Customer> Rating = new LinkedPQ<Customer> ();
		products = loadProducts.getListOfProducts();
    
		System.out.println("Enter product ID :");
		int productId =input.nextInt();
		while (!products.find(productId)) {
        System.out.println("Product ID dose not exist, enter another one: ");
        productId =input.nextInt();
		}
		System.out.println("Customers who reviewed this product, sorted by rating (highest → lowest):");
		if ( reviews.empty()) {
			System.out.println("No reviews yet!");
			return;
		}
    
		reviews.findFirst();
		while (!reviews.last()){
			if (reviews.retrieve().getProductId() == productId)
				if (customers.find(reviews.retrieve().getCustomerId()))
					Rating.enqueue(customers.retrieve(), reviews.retrieve().getRating());
			reviews.findNext();
		}
		if (reviews.retrieve().getProductId() == productId)
			if (customers.find(reviews.retrieve().getCustomerId()))
				Rating.enqueue(customers.retrieve(), reviews.retrieve().getRating());

		while ( Rating.length() > 0) {
			PQElement<Customer> pq = Rating.serve();
			System.out.print(pq.data);
			System.out.println("Rating " + pq.p);
		}
	}
	
// ========== Prints customers who reviewed a product sorted by their ID ==========
	public static void customersReviewedProductSortedByCustomerId() {
		AVLTree < Integer, Customer> CIDs = new AVLTree< Integer, Customer> ();
        
        System.out.println("Enter product ID :");
        int pID =input.nextInt();
        while ( ! products.find(pID)){
            System.out.println("Product ID dose not exist, enter another one: ");
            pID =input.nextInt();
        }
        
      	System.out.println("Customers who reviewed this product, sorted by Customer ID (lowest → highest):");
        if ( reviews.empty()){
            System.out.println("No reviews yet!");
            return;
        }
        
        reviews.findFirst();
        while ( ! reviews.last()) {
            if (reviews.retrieve().getProductId() == pID )
                if (customers.find(reviews.retrieve().getCustomerId()))
                    CIDs.insert(customers.retrieve().getCustomerId(), customers.retrieve());
            reviews.findNext();
        }
        if (reviews.retrieve().getProductId() == pID )
            if (customers.find(reviews.retrieve().getCustomerId()))
                CIDs.insert(customers.retrieve().getCustomerId(), customers.retrieve());
        
        CIDs.printKeysData();
	}

// ========== Displays top three products most reviewed ==========
	public static void top3ProductsReviewd() {
        LinkedPQ<Product> top3 = new LinkedPQ<Product> ();

        LinkedList<Product> allProducts = products.inOrdertraverseData();
        
        if (!allProducts.empty()) {
            allProducts.findFirst();
            while (!allProducts.last()) {
                Product p = allProducts.retrieve();
                
                int ReviewdCounter = 0;
                reviews.findFirst();
                while (!reviews.last()) {
                    if ( reviews.retrieve().getProductId() == p.getProductId())
                        ReviewdCounter += 1;
                    reviews.findNext();
                }                
                if ( reviews.retrieve().getProductId() == p.getProductId())
                    ReviewdCounter += 1;

                top3.enqueue(p, ReviewdCounter);
                
                allProducts.findNext();
            }
            Product p = allProducts.retrieve();
            
            int ReviewdCounter = 0;
            reviews.findFirst();
            while (!reviews.last()) {
                if ( reviews.retrieve().getProductId() == p.getProductId())
                    ReviewdCounter += 1;
                reviews.findNext();
            }                
            if ( reviews.retrieve().getProductId() == p.getProductId())
                ReviewdCounter += 1;

            top3.enqueue(p, ReviewdCounter);
            
            allProducts.findNext();
        }
        
        System.out.println("top 3 products that has the highest reviwes ordered from most to least: ");
        for ( int j = 1 ; j <= 3 && top3.length() > 0 ; j++) {
            PQElement<Product> top = top3.serve();
            System.out.println("Product " + j + " | ID: " + top.data.getProductId() 
                    + ", Name: " + top.data.getName() + ", number of reviews: " + top.p);
        }
    }
}