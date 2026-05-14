import java.io.File;
import java.util.Scanner;


public class ReviewsManager {
	 private LinkedList<Review> listOfReviews = new LinkedList<>();
	 Scanner input = new Scanner(System.in);
	 
// ========== To store reviews information from file to listOfReviews ==========
	 public ReviewsManager (String nameOfFile, AVLTree<Integer,Product> products) {
		 try {
	            File file = new File(nameOfFile);
	            Scanner FilerReader = new Scanner(file);
	            FilerReader.nextLine(); // To skip header line

	            while (FilerReader.hasNextLine()) {
	                String line = FilerReader.nextLine();    
	                String[] reviewData = line.split(",");

	                int reviewId = Integer.parseInt(reviewData[0]);
	                int productId = Integer.parseInt(reviewData[1]);
	                int customerId = Integer.parseInt(reviewData[2]);
	                int rating = Integer.parseInt(reviewData[3]);
	                
	                StringBuilder fullComment = new StringBuilder();
	                for (int i = 4; i < reviewData.length; i++) {
	                    if (i > 4) fullComment.append(",");
	                    fullComment.append(reviewData[i]);
	                }
	                String comment = fullComment.toString().replace("\"", "").trim();

	                Review review = new Review(reviewId, productId, customerId, rating, comment);
	                listOfReviews.insert(review);

	               
	                if(products.findkey(productId)){
	                    Product p = products.retrieve();
	                    p.addReview(reviewId);
	                    products.update(productId, p);
	                }
	            }
	            FilerReader.close();
	        } catch (Exception ex) {
	            System.out.println("The file cannot be read" + ex.getMessage());
	        }
	 }
// ========== To store new product information in listOfProducts ==========
		 public void addReview(int customerId, int productId) {

			    System.out.print("Review ID: ");
			    int reviewId = input.nextInt();

			    while (reviewIdExists(reviewId)) {//To check if the review ID already exists
			        System.out.println("The entered product ID is already exists!\nPlease enter another ID: ");
			        reviewId = input.nextInt();
			    }

			    System.out.print("Rating from 1 to 5: ");
			    int rating = input.nextInt();
			    
			    while (rating < 1 || rating >5) {//To check if the review ID already exists
			    	 System.out.println("The entered rating exceeds the rating limit!\nPlease enter another ID: ");
			    	 rating = input.nextInt();
			    }

			    System.out.print("Comment: ");
			    input.nextLine();
			    String comment = input.nextLine();

			    Review review = new Review(reviewId, productId, customerId, rating, comment);
			    listOfReviews.insert(review);
			    System.out.println("Review added successfully!");
			    
			    System.out.println("Your ID is: " + review.getCustomerId());
			    
			    System.out.println("===== Your Review information is: =====");
			    System.out.println("Review ID: " + review.getReviewId());
			    System.out.println("This review has been added to a product which it's ID is: " + review.getProductId());
			    System.out.println("You added a review rate which is: " + review.getRating());
			    System.out.println("You added a review comment which is: " + review.getComment());
			    
	   
			}
		 
// ========== To edit review ==========	
	 public boolean editReview() {
		 boolean isEdited = false;
		 
		  if (listOfReviews.empty()) {
		        System.out.println("There is no review to be updated!");
		        return false;
		    }
		  else {
			  System.out.println("Please enter the review ID to be updated: ");
			  int reviewId = input.nextInt();
			  
			  while (!reviewIdExists(reviewId)) {
		            System.out.println("The entered ID does not exist, please re-enter a valid Review ID:");
		            reviewId = input.nextInt();
		        } 
			  
			  listOfReviews.findFirst();
			  while (true) {
				  if (listOfReviews.retrieve().getReviewId() == reviewId) {
					  Review editedReview = listOfReviews.retrieve();
					  
					  do {//to ensure the user enters a valid choice
					  System.out.println("Which of the following options do you want to update?");
					  System.out.println("1. rating");
					  System.out.println("2. comment");
					  System.out.print("Enter your choice: ");
					  int choice = input.nextInt();
					  
						  switch (choice) {
			            	case 1:
			            		System.out.print("Enter the new rating from 1 to 5: ");
			            		int newRating = input.nextInt();
			      
			            		 while (newRating < 1 || newRating > 5) {
			                            System.out.print("Invalid rating! Please enter a value between 1 and 5: ");
			                            newRating = input.nextInt();
			                        }
			            		 
			            		editedReview.setRating(newRating);
			            		isEdited = true;
			            		break;
			            	case 2:
			            		input.nextLine();
			            		System.out.print("Enter the new comment: ");
			            		editedReview.setComment(input.nextLine());
			            		isEdited = true;
			            		break;
			            	default:
			            		System.out.println("Invalid choice! try again.");
						  }
					  }while (isEdited==false);
					  
					  System.out.println("The review has been updated successfully!");
			          return isEdited;
				  }

			      if (listOfReviews.last()) 
			    	  break;
			      
			      listOfReviews.findNext();
			  }
		  }
		  
		  System.out.println("The entered review ID does not match any existing review!");
		  return isEdited;
		    
	    }

// ========== To get the average rating for all reviews in a product ==========
	 public double getAverageRatingForProduct(int productId) {
		    if (listOfReviews.empty())
		        return 0;

		    listOfReviews.findFirst();
		    double total = 0;
		    int count = 0;

		    while (true) {
		        Review r = listOfReviews.retrieve();
		        if (r.getProductId() == productId) {
		            total += r.getRating();
		            count++;
		        }
		        if (listOfReviews.last())
		            break;
		        listOfReviews.findNext();
		    }

		    return count == 0 ? 0 : total / count;
		}

		 
// ========== Checks if the review ID is already exists ==========
	 public boolean reviewIdExists (int id) {

		    if (listOfReviews.empty()) {
		        return false;
		    }

		    listOfReviews.findFirst();
		    while (true) {
		        Review current = listOfReviews.retrieve();
		        if (current.getReviewId() == id) {
		            return true; 
		        }
		        if (listOfReviews.last()) {
		            break;  
		        }
		        listOfReviews.findNext();
		    }
		    return false;
	 }
	 
// ========== Getter ==========
	public LinkedList<Review> getreviewsData() {
		return listOfReviews;
	}
}
