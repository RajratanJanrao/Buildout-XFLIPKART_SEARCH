package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import test.java.demo.ProductData;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //open url
    public void openUrl(String url) {
        driver.get(url);
    }

    //search product
    public void searchProduct(String productName){

        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@name='q']")));
        
        searchBox.click();
        searchBox.sendKeys(Keys.CONTROL + "a");
        searchBox.sendKeys(Keys.DELETE);        
         
        searchBox.sendKeys(productName);
        searchBox.sendKeys(Keys.ENTER);
    }

    //click sort option
    public void clickSortOption(String sortOption){

        WebElement sortElement = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[normalize-space()='" + sortOption + "']")));
        
        sortElement.click();
    }

    // get list of elements
    public List<WebElement> getElements(By locator){
        return wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(locator)
        );
    }

    //get visible elements
    public List<WebElement> getVisibleElements(By locator) {
        
        // Wait until elements are present in DOM
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));

         // Always fetch fresh elements
        return driver.findElements(locator);
    }

    //get visible searched product cards
    public List<WebElement> getVisibleProductCards(){
        return getVisibleElements(
            By.xpath("//div[contains(@class,'RGLWAk')]")
        );
    }

    //extract Numberic rating
    public double extractRating(WebElement ratingElement){

        String ratingText = ratingElement.getText(); // e.g., "4.3 ★"
        if(ratingText == null || ratingText.isEmpty()) {
            return -1;
        }
        try{
            return Double.parseDouble(ratingText.split(" ")[0]);
        } catch(Exception e){
            return -1;
        }
    }

    //count Ratings <= given value
    public int countRatingsLessThanEqual(double threshold){

        int count = 0;

        List<WebElement> ratingList = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='a7saXW']//div[@class='MKiFS6']")));

        for(WebElement ratingElement : ratingList) {
            double ratingValue = extractRating(ratingElement);

            if(ratingValue >0 && ratingValue <= threshold){
                count++;
            }
        }
        return count;
    }

    //findElement inside parent element
    public List<WebElement> findChildElements(WebElement parent, By childLocator){
        return parent.findElements(childLocator);
    }

    //getText of element
    public String getElementText(WebElement element){
    try {
            return element.getText().trim();
        } catch (Exception e) {
            return "";
        }    }

    //extract integer from string text
    public int extractInteger(String text){
        return Integer.parseInt(text.replaceAll("\\D", ""));
    }

    //to click checkbox of rating star
    public void selectRatingCheckbox(int rating){
        String xpath = String.format(
            "//div[contains(text(),'%d') and contains(text(),'above')]", rating);
        
        WebElement checkBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
        );
        
        wait.until(ExpectedConditions.elementToBeClickable(checkBox));
        try {
            checkBox.click();
            Thread.sleep(500);
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", checkBox);
        }
    }

    // function to grab product details and sort with highest review count first 
    public List<ProductData> getTopProductsByReviews(int limit){

        List<WebElement> products = getVisibleProductCards();
        List<ProductData> validProducts = new ArrayList<>();

        //Extract product data
        for(WebElement product : products){

            ProductData data = extractProductData(product);

            if(data != null){
                validProducts.add(data);
            }
        }

        //sort by review count descending
        Collections.sort(validProducts, (p1, p2) -> //lambda = shorter version of Comparator block
            p2.getReviewCount()- p1.getReviewCount()
        );

        //pick top 'limit' products
        List<ProductData> topProducts = new ArrayList<>();

        for(int i=0; i< validProducts.size() && i<limit; i++){
            topProducts.add(validProducts.get(i));
        }
        return topProducts;

    }

    //extract product data
    public ProductData extractProductData(WebElement product){
        try{
            String title = getElementText(
                product.findElement(By.xpath(".//a[contains(@class,'pIpigb')]"))
            );

            String imageUrl = product.findElement(
                By.xpath(".//img[contains(@class,'UCc1lI')]")
            ).getAttribute("src");

            String reviewText = getElementText(
                product.findElement(By.xpath(".//span[contains(@class,'PvbNMB')]"))
            );

            if(title.isEmpty() || imageUrl == null || reviewText.isEmpty()){
                return null;
            }

            int reviewCount = extractInteger(reviewText);

            return new ProductData(title, imageUrl, reviewCount);

        }catch(Exception e){
            return null;
        }
    }

    //printer 
    public void printProductDetails (List<ProductData> products){
        int rank = 1;
        for(ProductData product: products){
            System.out.println("Rank "+ rank); 
            System.out.println("Review Count : " + product.getReviewCount());
            System.out.println("Title  : "+ product.getTitle());
            System.out.println("Image URL : "+ product.getImageUrl()); 
            System.out.println("-------------------------");
            rank++;
        }
    }

}
