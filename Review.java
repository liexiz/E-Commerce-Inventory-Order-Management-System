public class Review {
	private int reviewId;
	private int productId;
	private int customerId;
	private int rating;
	private String comment;
	
// ========== Constructor ==========
	public Review(int reviewId, int productId, int customerId, int rating, String comment) {
		this.reviewId = reviewId;
		this.productId = productId;
		this.customerId = customerId;
		this.rating = rating;
		this.comment = comment;
	}
	
//========== To print review's information ==========
	public String toString() {
		String data = "Review ID: " + reviewId + "\nproduct ID: " + productId + "\ncustomer ID: " + customerId + "\nrating score: " + rating +
				"\ncomment: " + comment;
		return data;
	}
	
	public String getDataToFile(){
        return reviewId + ", " + productId + ", " + customerId + ", " + rating + ", " + comment; 
    }

//========== Setters & Getters ==========
	public void setReviewId(int reviewId) {
		this.reviewId = reviewId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public void setRating(int ratingScore) {
		this.rating = ratingScore;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
	
	public int getReviewId() {
		return reviewId;
	}
	
	public int getProductId() {
		return productId;
	}
	
	public int getCustomerId() {
		return customerId;
	}

	public int getRating() {
		return rating;
	}

	public String getComment() {
		return comment;
	}
	
}
