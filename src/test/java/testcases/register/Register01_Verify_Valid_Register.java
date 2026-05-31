package testcases.register;

import Base.BaseTest;
import Report.ExtentReportManager;
import drivers.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CommonDialog;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;

public class Register01_Verify_Valid_Register extends BaseTest {
    @Test
    public void test_value_register(){
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://demo1.cybersoft.edu.vn");
        driver.manage().window().maximize();
        ExtentReportManager.info("Bước 1: Mở trình duyệt và truy cập vào trang Demo1");
        LOG.info("Bước 1: Mở trình duyệt và truy cập vào trang Demo1");
//        ChromeOptions options = new ChromeOptions();
//        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tắt automation bar
//        options.setExperimentalOption("useAutomationExtension", false); // tắt automation bar

//        // Disable password save dialog
//        Map<String, Object> prefs = new HashMap<>();
//        prefs.put("credentials_enable_service", false);
//        prefs.put("profile.password_manager_enabled", false);
//        options.setExperimentalOption("prefs", prefs);

//        WebDriver chromeDriver = new ChromeDriver(options);
//        chromeDriver.manage().window().maximize(); //maximize windows
//        chromeDriver.get("https://demo1.cybersoft.edu.vn"); // home page

        // Khai báo WebDriverWait
//        WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));
        // Khai báo FluentWait
        FluentWait<WebDriver> wait = new FluentWait<>(driver);
        wait.withTimeout(Duration.ofSeconds(30));// set timeout chờ
        wait.pollingEvery(Duration.ofSeconds(1));// set bao lâu kiểm tra lại
        wait.ignoring(NoSuchElementException.class);// khai báo exception bỏ qua
        // Khai báo Page Object
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Pre-condition: User is on Register page
        ExtentReportManager.info("Buớc 2: Click vào link 'Đăng ký' trên thanh điều hướng");
        LOG.info("Bước 2: Click vào link 'Đăng ký' trên thanh điều hướng");

        // Click on 'Đăng ký' on the top right
        homePage.getTopBarNavigation().navigateToRegisterPage();
        ExtentReportManager.info("Buớc 3: Nhập thông tin hợp lệ vào form đăng ký");
        LOG.info("Bước 3: Nhập thông tin hợp lệ vào form đăng ký");

        // Step 1: Enter account on "Tài khoản" textbox
        String accountName = UUID.randomUUID().toString(); // 32 kí tự
        String email = accountName + "@example.com";
        System.out.println("Account:" +accountName);
        System.out.println("Email:" +email);

        ExtentReportManager.info("Buớc 4: Nhập thông tin hợp lệ vào ô tài khoản");
        LOG.info("Bước 4: Nhập thông tin hợp lệ vào ô tài khoản");
        // Khai báo locator kiểu By (chưa tìm element)
        registerPage.enterAccount(accountName);

        ExtentReportManager.info("Buớc 5: Nhập thông tin hợp lệ vào ô mật khẩu");
        LOG.info("Bước 5: Nhập thông tin hợp lệ vào ô mật khẩu");
        // Step 2: Enter password on "Mật khẩu"
        String password = "123456";
        registerPage.enterPassword(password);

        ExtentReportManager.info("Buớc 6: Nhập thông tin hợp lệ vào ô nhập lại mật khẩu");
        LOG.info("Buớc 6: Nhập thông tin hợp lệ vào ô nhập lại mật khẩu");
        // Step 3: Re-enter password
        registerPage.reEnterPassword(password);

        ExtentReportManager.info("Buớc 7: Nhập thông tin hợp lệ vào ô họ tên");
        LOG.info("Buớc 7: Nhập thông tin hợp lệ vào ô họ tên");
        // Step 4: Enter fullname
        registerPage.enterFullname("John Johnson");

        ExtentReportManager.info("Buớc 8: Nhập thông tin hợp lệ vào ô email");
        LOG.info("Buớc 8: Nhập thông tin hợp lệ vào ô email");
        // Step 5: Enter email
        registerPage.enterEmail(email);

        ExtentReportManager.info("Buớc 9: Click vào button 'Đăng ký'");
        LOG.info("Buớc 9: Click vào button 'Đăng ký'");
        // Step 6: Click register
        registerPage.clickRegister();
        // Step 7: Verify valid register successfully
        // VP 1 (Verify Point 1): "Đăng ký thành công" message displays
//        By byLblRegisterMsg = By.id("swal2-title");
//        WebElement lblRegisterMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(byLblRegisterMsg));
//        String recordedRegisterMsg = lblRegisterMsg.getText();

        ExtentReportManager.info("Buớc 10: Kiểm tra message 'Đăng ký thành công' hiển thị");
        LOG.info("Buớc 10: Kiểm tra message 'Đăng ký thành công' hiển thị");
        CommonDialog commonDialog = new CommonDialog(driver);
        String recordedRegisterMsg = commonDialog.getMsg();
        Assert.assertEquals(recordedRegisterMsg,"Đăng ký thành công","Register text message failed!");
        // Wait message dialog disappear
//        commonDialog.waitForDialogDisappears();
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(byLblRegisterMsg));

        // Click 'Đồng ý' button on message dialog
        ExtentReportManager.info("Buớc 11: Click vào button 'Đóng' trên message dialog");
        LOG.info("Buớc 11: Click vào button 'Đóng' trên message dialog");
        commonDialog.clickBtnAgree();

        // VP2: Log in successfully with registered account
        ExtentReportManager.info("Buớc 12: Click vào link 'Đăng nhập' trên thanh điều hướng");
        LOG.info("Buớc 12: Click vào link 'Đăng nhập' trên thanh điều hướng");
        // Click "Đăng nhập" link
        homePage.getTopBarNavigation().navigateToLoginPage();

        ExtentReportManager.info("Buớc 13: Nhập thông tin hợp lệ vào ô tài khoản");
        LOG.info("Buớc 13: Nhập thông tin hợp lệ vào ô tài khoản");
        // Enter account to login
        loginPage.enterAccount(accountName);

        ExtentReportManager.info("Buớc 14: Nhập thông tin hợp lệ vào ô mật khẩu");
        LOG.info("Buớc 14: Nhập thông tin hợp lệ vào ô mật khẩu");
        // Enter password to login
        loginPage.enterPassword(password);

        ExtentReportManager.info("Buớc 15: Click vào button 'Đăng nhập'");
        LOG.info("Buớc 15: Click vào button 'Đăng nhập'");
        // Click 'Đăng nhập' button
        loginPage.clickLogin();

        // VP: 'Đăng nhập thành công' message displays
        ExtentReportManager.info("Buớc 16: Kiểm tra message 'Đăng nhập thành công' hiển thị");
        LOG.info("Buớc 16: Kiểm tra message 'Đăng nhập thành công' hiển thị");
//        By byLblLoginMsg = By.id("swal2-title");
//        WebElement lblLoginMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(byLblLoginMsg));
//        String recordedLoginMsg = lblLoginMsg.getText();
        String recordedLoginMsg = commonDialog.getMsg();
        Assert.assertEquals(recordedLoginMsg,"Đăng nhập thành công","Login text message failed!");
//        driver.quit(); // close browser & quit chromeDriver process
    }
}
