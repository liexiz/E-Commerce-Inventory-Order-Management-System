import java.io.File;
import java.util.Scanner;

public class ProductsManager {
	AVLTree<Integer,Product> listOfProducts = new AVLTree<Integer,Product>();
	AVLTree<Integer,Product> archivedProducts = new AVLTree<Integer,Product>();
	 Scanner input = new Scanner(System.in);
	 
// ========== To store products information from file to listOfProducts ==========
	 public ProductsManager (String nameOfFile) {
		 try {
	            File file = new File(nameOfFile);
	            Scanner FilerReader = new Scanner(file);
	            FilerReader.nextLine(); // To skip header line

	            while (FilerReader.hasNext()) {
	            	//Each field in the line will be in a separate index in the array ProductData
	                String[] producData = FilerReader.nextLine().split(",");
	                
	                int productId = Integer.parseInt(producData[0]);
	                String name = producData[1].trim();
	                double price = Double.parseDouble(producData[2]);
	                int stock = Integer.parseInt(producData[3]);
	                
	                listOfProducts.insert(productId,new Product(productId, name, price, stock));
	            }
	            FilerReader.close();
	        } catch (Exception ex) {
	            System.out.println("The file cannot be read" + ex.getMessage());
	        }
	 }
	 
// ========== To store new product information in listOfProducts ==========
	 public void addProduct() {
		    System.out.println("Please enter the following information");
		    System.out.print("Product ID: ");
		    int productId = input.nextInt();

		    while (productIdExists(productId)) {//To check if the product already exists
		        System.out.println("The entered product ID is already exists!\nPlease enter another ID: ");
		        productId = input.nextInt();
		    }

		    System.out.print("Name: ");
		    input.nextLine();
		    String name = input.nextLine();

		    System.out.print("Price: ");
		    double price = input.nextDouble();

		    System.out.print("Stock: ");
		    int stock = input.nextInt();

		    listOfProducts.insert(productId,new Product(productId, name, price, stock));
		    System.out.println("Product added successfully!");
		}

// ========== To remove product from listOfProducts ==========	 
	 public Product removeProduct() {
		    if (listOfProducts.empty()) {
		        System.out.println("There is no product to be removed!");
		        return null;
		    }

		    System.out.println("Enter product ID: ");
		    int productID = input.nextInt();

		    if (!listOfProducts.findkey(productID)) {
		        System.out.println("No such product ID");
		        return null;
		    }

		    Product p = listOfProducts.retrieve();    
		    listOfProducts.removeKey(productID);       
		    archivedProducts.insert(productID, p);  
		    
		    System.out.println("Product with ID: " + p.getProductId() + " has been moved to archived files");
		    return p;
		}

	 
// ========== To update product information stored in listOfProducts ==========	
	 public boolean updateProduct() {
		 if (listOfProducts.empty()) {
	            System.out.println("There is no product to be updated!");
	            return false;
	        }
	        else {
	            System.out.println("Enter product ID: ");
	            int productID = input.nextInt();
	            
	            if(listOfProducts.findkey(productID) && listOfProducts.retrieve().getStock()!=-1){
	            	
	                Product p = listOfProducts.retrieve();
	                listOfProducts.removeKey(productID);
	                
	                System.out.println("1. Update Name");
	                System.out.println("2. Update price");
	                System.out.println("3. Update stock");
	                System.out.println("Enter your choice");
	                int choice = input.nextInt();
	                
	                switch ( choice ) {
	                    case 1:
	                        System.out.println("product Name: ");
	                        p.setName(input.next());
	                        listOfProducts.insert(productID,p);
	                        break;
	                    case 2:
	                        System.out.println("price: ");
	                        p.setPrice( input.nextDouble());
	                        listOfProducts.insert(productID,p);
	                        break;
	                    case 3:
	                        System.out.println("stock: ");
	                        int stock = input.nextInt();
	                        p.setStock(stock);
	                        listOfProducts.insert(productID,p);
	                        break;
	                    default:
	                        System.out.println("Wrong Choice");
	                }
	                return true;
	            }
	        }
		 	System.out.println("There is no product with the given ID or it has been archived!");
	        return false;		    
}

// ========== search for a product using entered ID from user ==========	
	 public Product searchProductByID() {
	        if (listOfProducts.empty()) {
	            System.out.println("There is no product to be searched for!");
	            return null;
	        }

	        System.out.print("Enter Product ID: ");
	        int productId = input.nextInt();

	        if(listOfProducts.findkey(productId))
	        	return listOfProducts.retrieve();
	        
	        System.out.println("No product found with the enterd ID!");
	        return null;
	    }

// ========== search for a product using entered name from user ==========
	 public Product searchProductByName() {
		    if (listOfProducts.empty()) {
		        System.out.println("There is no product to be searched for!");
		        return null;
		    }

		    System.out.print("Enter Product Name: ");
		    String name = input.nextLine().trim();
		    if (name.isEmpty())
		        name = input.nextLine().trim();

		    LinkedList<Product> list = listOfProducts.inOrdertraverseData();
		    list.findFirst();

		    while (true) {
		        if (list.retrieve().getName().equalsIgnoreCase(name))
		            return list.retrieve();

		        if (list.last())
		            break;

		        list.findNext();
		    }

		    System.out.println("The entered product name does not match any existing product!");
		    return null;
		}

// ========== Displays out of stock products ==========	 
	 public void outOfStockProducts() {
	        if (listOfProducts.empty()) {
	            System.out.println("No products found.");
	            return;
	        }

	        LinkedList<Product> list = listOfProducts.inOrdertraverseData();
	        list.findFirst();
	        while(true){
	            if(list.retrieve().getStock()==0)
	                System.out.println(list.retrieve());
	            
	            if(list.last()) break;
	            list.findNext();
	        }

	    }

// ========== Checks if the product ID is already exists ==========
	 public boolean productIdExists(int id) {
		 return listOfProducts.findkey(id);
	 }
		 
// ========== Returns products information ==========
	 public Product getProductInfo ( int productId ) {
		 if(listOfProducts.findkey(productId))
			 return listOfProducts.retrieve();
		        
		 return null;
	 }

// ========== Checks if the order ID exists ==========
	 public boolean productExists(int pID) {
		 return (listOfProducts.findkey(pID) && listOfProducts.retrieve().getStock()!=-1);
	 }
	 
// ========== Returns all products within a price range ==========
	 public LinkedList <Product> getPriceRange(double minPrice, double maxPrice) {
		 LinkedList <Product> data = listOfProducts.intervalSearchPrice(minPrice, maxPrice);
		 return data;
	 }

// ========== Getter ==========
	public AVLTree<Integer,Product> getListOfProducts() {
		return listOfProducts;
	}
}



