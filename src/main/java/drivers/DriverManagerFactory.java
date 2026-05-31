package drivers;

import org.openqa.selenium.safari.SafariDriver;

public class DriverManagerFactory {
    public static DriverManager getDriverManager(String browser){
        if(browser.equalsIgnoreCase("chrome")){
            return new ChromeDriverManager();
        } else if (browser.equalsIgnoreCase("firefox")){
            return new FireFoxDriverManager();
        } else if (browser.equalsIgnoreCase("edge")){
            return new EdgeDriverManager();
        } else {
            throw new IllegalArgumentException("Browser not supported: " +browser);
        }
    }
}
