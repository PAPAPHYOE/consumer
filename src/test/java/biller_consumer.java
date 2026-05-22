import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.*;



public class biller_consumer {
    private static final Logger log = LoggerFactory.getLogger(biller_consumer.class);
    private static AndroidDriver<WebElement> driver;
    private int beforeBalance;
    private int afterBalance;
    String transition_id;
    String transition_history_id;
    int before_search_count;
    int after_search_count;
    private String paymbillent;


    @BeforeClass
    public void setUp() throws MalformedURLException {

        final String Appium_Server_URL = "http://127.0.0.1:4723";

        UiAutomator2Options option = new UiAutomator2Options();

        option.setCapability("appium:ignoreHiddenApiPolicyError", true);

        driver = new AndroidDriver(new URL(Appium_Server_URL), option);
    }

    public int getBalance() throws InterruptedException {
        String eye_icon_xpath = "//android.widget.ScrollView/android.view.View/android.widget.ImageView[2]";

        driver.findElement(AppiumBy.xpath(eye_icon_xpath)).click();

        String balance_xpath = "//android.widget.ScrollView/android.view.View/android.view.View[4]";
        Thread.sleep(3000);
        String bal = driver.findElement(AppiumBy.xpath(balance_xpath)).getDomAttribute("content-desc");
        System.out.println(bal);
        String bal_string = "";
        if (bal.contains(","))
            for (String b : bal.split(","))
                bal_string += b;
        else bal_string = bal;
        System.out.println("Balance String : " + bal_string);
        driver.findElement(AppiumBy.xpath(eye_icon_xpath)).click();// new eyeicon

        return (int) Double.parseDouble(bal_string);drivetry {
            driver.hideKeyboard();
        } catch (Exception e) {
            System.out.println("Keyboard already hidden");

    }


    public int transactionSearch(String paymbillent) throws InterruptedException {

        //Scroll up
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 506, 1196));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), 506, 1000));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));

        driver.perform(List.of(swipe));//Need to check this command***********


        driver.findElement(AppiumBy.accessibilityId("Transaction History")).click();
        Thread.sleep(2000);


        System.out.println("Transaction History");
        Thread.sleep(2000);



        String filter_xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[2]";
        driver.findElement(AppiumBy.xpath(filter_xpath)).click();
        System.out.println("Filter Click Success");
        Thread.sleep(3000);

        String selectAll = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.widget.ImageView[1]";
        driver.findElement(By.xpath(selectAll)).click();
        Thread.sleep(5000);

        driver.findElement(AppiumBy.accessibilityId("Gift Card")).click();
        Thread.sleep(3000);

//        String select_all = "//android.view.View[@content-desc=\"Select All\"]";
//        driver.findElement(AppiumBy.xpath(select_all)).click();
//        Thread.sleep(3000);

        driver.findElement(AppiumBy.accessibilityId(paymbillent)).click(); //
        driver.findElement(AppiumBy.accessibilityId("Filter")).click();
        Thread.sleep(2000);
        System.out.println("Internet Bill Payment button click success");

        List<WebElement> wallet_els = driver.findElements(AppiumBy.xpath("//android.widget.ImageView[(contains(@content-desc,\"Bill Payment (Internet)\"))]"));
        Thread.sleep(2000);

        //back
        driver.findElement(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")).click();
        System.out.println("Back Button Click Success");
        return wallet_els.size();

    }


    public void sendPassword() throws InterruptedException {
        driver.findElement(AppiumBy.xpath("//android.widget.EditText")).click();
        Thread.sleep(1000);
        List<Integer> password = new ArrayList<>(Arrays.asList(1, 1, 2, 2, 3, 3));
        for (int p : password) {
            String xpath = String.format("//android.view.View[@content-desc=\"%s\"]", p);
            Thread.sleep(1000);
            driver.findElement(AppiumBy.xpath(xpath)).click();
        }
    }


    @Test(priority = 3)
    public void payOoredooFTTH() throws InterruptedException {

        beforeBalance = getBalance();
        System.out.println("Before Balance " + beforeBalance);

        if (!paymbillent.isEmpty()) {
            driver.findElement(AppiumBy.accessibilityId(paymbillent)).click();}
        System.out.println("Before Search Count " + before_search_count);

        //Open Other Payments
        driver.findElement(AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Other Payments\"]")).click();
        Thread.sleep(8000);

        //Wait & Tap Internet
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Internet\"]")))
                .click();
        Thread.sleep(3000);

        //Scroll & Tap on Ooredoo FTTH
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"Ooredoo FTTH\"))"
        )).click();
        Thread.sleep(3000);

        //Tap on Customer Billing ID field
        String billingID = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[1]";
        WebElement BillerID = driver.findElement(By.xpath(billingID));
        BillerID.click();
        BillerID.sendKeys("112233");


        //Amount
        WebElement amountField = driver.findElement(By.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[2]"));
        amountField.click();
        amountField.sendKeys("5000");
        Thread.sleep(3000);

        //Dimiss keyboard
        driver.hideKeyboard();

        //Invoice Number
        WebElement invoiceField = driver.findElement(By.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[3]"));
        invoiceField.click();
        invoiceField.sendKeys("123456");

        //Dimiss keyboard
        driver.hideKeyboard();


        //Customer name
        WebElement nameField = driver.findElement(By.xpath("//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.widget.EditText[4]"));
        nameField.sendKeys("May May");

        //Tap Next
        driver.findElement(By.xpath("//android.widget.Button[@text=\"Next\"]")).click();
        Thread.sleep(3000);

        //Get Amount , Fee and Total Amount
        String amountText = driver.findElement(By.xpath("//android.view.View[@text=\"5,000.00 MMK\"]")).getText();
        String feeText = driver.findElement(By.xpath("//android.view.View[@text=\"500.00 MMK\"]")).getText();
        String totalText = driver.findElement(By.xpath("//android.view.View[@text=\"5,500.00 MMK\"]")).getText();
        System.out.println(amountText + "" + feeText + totalText);

        //Remove MMK and comma,convert to float
        float amount = Float.parseFloat(amountText.replace(",", "").replace(" MMK", ""));
        float fee = Float.parseFloat(feeText.replace(",", "").replace(" MMK", ""));
        float total = Float.parseFloat(totalText.replace(",", "").replace(" MMK", ""));

        //Verify total = amount + fee
        if (total == (amount + fee)) {
            System.out.println("✅ Total amount is correct: " + total);
        } else {
            System.out.println("❌ Total amount mismatch! Expected: " + (amount + fee) + " but found: " + total);
        }
        Assert.assertEquals(total, amount + fee, "Total amount is incorrect");

        //Scroll down to memo field
    scrollDownOnce();


//        // Assume all 3 values are double
//        double amount = 5000.00;
//        double fee = 500.00;
//        double total = 5500.00;
//
//        // Optional: Console output
//        if (Math.abs(total - (amount + fee)) < 0.01) {
//            System.out.println("✅ Total amount is correct: " + total);
//        } else {
//            System.out.println("❌ Total amount mismatch! Expected: " + (amount + fee) + " but found: " + total);
//        }
//
//        // JUnit/TestNG assertion with delta
//        double delta = 0.01;
//        Assert.assertEquals(total, amount + fee, delta, "Total amount is incorrect");

    //Fill Memo
        String memo = "//android.widget.EditText";
        WebElement memo1 = driver.findElement(AppiumBy.xpath(memo));
        memo1.click();
        memo1.sendKeys("ppp");

        //Dimiss keyboard
        driver.hideKeyboard();
        Thread.sleep(3000);

//    WebElement memoField = driver.findElement(AppiumBy.xpath("//android.widget.EditText"));
//    memoField.click();
//    memoField.sendKeys("ppp");
//    driver.hideKeyboard();
//    Thread.sleep(3000);

        //Click paynow
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@text=\"Pay Now\"]")).click();
        System.out.println("Click Pay Now button Success");

        //Enter transaction password
        sendPassword();
        Thread.sleep(3000);
        System.out.println("Trans password Filled Success");
        Thread.sleep(8000);

        //close button
        driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]")).click();
    //Scroll down to memo field
    scrollDownOnce();

        afterBalance = getBalance();
        System.out.println("After Balance " + afterBalance);
        System.out.println("Balupdate" + (beforeBalance - afterBalance));

        after_search_count = transactionSearch("Internet Bill Payment");
        System.out.println("After Search Count " + after_search_count);

    }

    public void scrollDownOnce() {

        //Scroll up
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

// Start point
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 163, 363));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // End Point
       swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), 159, 771));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));



//        int startX=835;
//        int startY=1140;
//        int endX=835;
//        int endY=1428;
//        TouchAction<?> touchAction = new TouchAction<>(driver);
//        touchAction
//                .press(PointOption.point(startX, startY))
//                .waitAction(waitOptions(Duration.ofMillis(500)))
//                .moveTo(PointOption.point(endX, endY))
//                .release()
//                .perform();





    }
    @Test(priority = 4)
    public void myanmarNetawaThone() throws InterruptedException {
//        scrollDownOnce();
//
//        beforeBalance = getBalance();
//        System.out.println("Before Balance " + beforeBalance);
//        before_search_count = transactionSearch();
//        System.out.println("Before Search Count " + before_search_count);
//
//        //Open Other Payments
//        driver.findElement(AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Other Payments\"]")).click();
//        Thread.sleep(6000);

        //Scroll to Gift Card
       WebElement Card =  driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"Gift Card\"))"));
       String gCard = Card.getText();
        Thread.sleep(7000);
    System.out.println("Gift Card" + gCard);
        //Click on See All
    driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"Gift Card\"]")).click();
    Thread.sleep(7000);

ss();



//

        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"Myanmar Net Awa Thone\"]")).click();
        Thread.sleep(3000);

    //Select Product and Tap Awa Thone 1000 Kyats+
    driver.findElement(AppiumBy.xpath("//android.view.View[@text=\"Awa Thone 1000 Kyats\"]")).click();
    Thread.sleep(3000);

    //Tap on Next
    driver.findElement(AppiumBy.xpath("//android.widget.Button[@text=\"Next\"]")).click();
    Thread.sleep(2000);

        //Get Amount Text
        String amountText = driver.findElement(AppiumBy.xpath("(//android.view.View[@text=\"1,000.00 MMK\"])[1]")).getText();


        //Get Total text
        String totalText = driver.findElement(AppiumBy.xpath("(//android.view.View[@text=\"1,000.00 MMK\"])[2]")).getText();

        //Compare amount and total
        if (amountText.equals(totalText)) {
            System.out.println("✅ Amount and Total are equal: " + amountText);
        } else {
            System.out.println("❌ Amount and Total mismatch! Amount: " + amountText + ", Total: " + totalText);
        }

        // Assertion
        Assert.assertEquals(totalText, amountText, "Amount and Total are not equal!");

        //Tap on Buy Now
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@text=\"Buy Now\"]")).click();

        System.out.println("Click Buy Now button Success");
        Thread.sleep(2000);

        //Enter transaction password
        sendPassword();
        Thread.sleep(3000);
        System.out.println("Trans password Filled Success");
        Thread.sleep(10000);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]"))

    );
    element.click();


    //scrollDownOnce();
    afterBalance = getBalance();
    System.out.println("Before Balance " + afterBalance);
    System.out.println("Balupdate" + (beforeBalance - afterBalance));
    String card="Gift Card";//
    after_search_count = transactionSearch(card);
        System.out.println("Before Search Count " + after_search_count);






    }

    //Scroll to Myanmar Net Awa Thone
    public void ss() {

        //Scroll up
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
// Start point
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 709, 1612));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // End Point
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), 664, 771));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
}

@Test
public  void test() throws InterruptedException {
    String card="Gift Card";//Internet Bill Payment
    after_search_count = transactionSearch(card);
    System.out.println("Before Search Count " + after_search_count);
}
}






































    //    @Disabled
//    @Test
//    public int ooredoo (){
//        String billerID = "//android.widget.EditText[1]";
//        String Amount = "//android.widget.EditText[2]";
//
//       WebElement billeridinput= driver.findElement(AppiumBy.xpath(billerID));
//       billeridinput.click();
//       billeridinput.sendKeys("12332");
//
//       WebElement Amountinput = driver.findElement(AppiumBy.xpath(Amount));
//       Amountinput.click();
//       Amountinput.sendKeys("12332");
//
//
//    }
//}








