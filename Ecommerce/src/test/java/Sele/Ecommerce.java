package Sele;
 
import java.time.Duration;
import java.util.Scanner;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class Ecommerce {
 
    static WebDriver driver;
    static WebDriverWait wait;
 
    // ============ MULTI BROWSER METHOD ============
    public static WebDriver getDriver(String browser) {
 
        switch (browser.toLowerCase()) {
 
            case "chrome":
                return new ChromeDriver();
 
            case "edge":
                return new EdgeDriver();
 
 
            default:
                System.out.println("Invalid browser. Launching Chrome by default.");
                return new ChromeDriver();
        }
    }
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter browser name (chrome / edge / firefox): ");
        String browser = sc.nextLine();
 
        driver = getDriver(browser);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
 
        driver.get("https://demowebshop.tricentis.com/");
 
        // ================= LOGIN =================
 
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log in"))).click();
 
        driver.findElement(By.id("Email")).sendKeys("bojjasobha@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("sobha@");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
 
        // ================= PRODUCT SEARCH =================
 
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("small-searchterms")));
        searchBox.sendKeys("Computing and Internet");
 
        driver.findElement(By.xpath("//input[@value='Search']")).click();
 
        // Click on product
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Computing and Internet"))).click();
 
        // ================= CAPTURE PRODUCT PRICE =================
 
        WebElement priceElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("price-value-13")));
 
        String productPrice = priceElement.getText();
        System.out.println("Product Page Price: " + productPrice);
 
        // Add to cart
        driver.findElement(By.id("add-to-cart-button-13")).click();
 
        // ================= GO TO CART =================
 
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Shopping cart"))).click();
 
        // ================= VALIDATE CART PRICE =================
 
        WebElement cartPriceElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("product-unit-price")));
 
        String cartPrice = cartPriceElement.getText();
        System.out.println("Cart Price: " + cartPrice);
 
        if (productPrice.equals(cartPrice)) {
            System.out.println("Price validation PASSED");
        } else {
            System.out.println("Price validation FAILED");
        }
 
        // ================= CHECKOUT =================
 
        wait.until(ExpectedConditions.elementToBeClickable(By.id("termsofservice"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();
 
        // ================= BILLING ADDRESS =================
 
        if (driver.findElements(By.id("billing-address-select")).size() > 0) {
            Select select = new Select(driver.findElement(By.id("billing-address-select")));
            select.selectByVisibleText("New Address");
        }
 
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("BillingNewAddress_FirstName")));
 
        driver.findElement(By.id("BillingNewAddress_FirstName")).clear();
        driver.findElement(By.id("BillingNewAddress_FirstName")).sendKeys("Bojja");
 
        driver.findElement(By.id("BillingNewAddress_LastName")).clear();
        driver.findElement(By.id("BillingNewAddress_LastName")).sendKeys("Sobha");
 
        driver.findElement(By.id("BillingNewAddress_Email")).clear();
        driver.findElement(By.id("BillingNewAddress_Email"))
                .sendKeys("yourregisteredemail@gmail.com");
 
        Select country = new Select(driver.findElement(By.id("BillingNewAddress_CountryId")));
        country.selectByVisibleText("India");
 
        driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Hyderabad");
        driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("Madhapur");
        driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("500081");
        driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("9876543210");
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='Billing.save()']"))).click();
 
        // ================= SHIPPING ADDRESS =================
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='Shipping.save()']"))).click();
 
        // ================= SHIPPING METHOD =================
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='ShippingMethod.save()']"))).click();
 
        // ================= PAYMENT METHOD =================
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='PaymentMethod.save()']"))).click();
 
        // ================= PAYMENT INFO =================
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='PaymentInfo.save()']"))).click();
 
        // ================= CONFIRM ORDER =================
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='ConfirmOrder.save()']"))).click();
 
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//strong[contains(text(),'Your order has been successfully processed!')]")));
 
        System.out.println("Order placed successfully!");
 
        driver.quit();
        sc.close();
    }
}