package test.java.demo;

public class ProductData {
    
    private String title;
    private String imageUrl;
    private int reviewCount;

    public ProductData(String title, String imageUrl, int reviewCount) {
        this.title = title;
        this.imageUrl = imageUrl;
        this.reviewCount = reviewCount;
    }

    public String getTitle() {
        return title;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public int getReviewCount() {
        return reviewCount;
    }
}
