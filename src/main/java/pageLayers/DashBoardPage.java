package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashBoardPage {
private WebDriver driver;
private By dashBoard=By.xpath("//h6[.='Dashboard']");
private  By pOption=By.xpath("//span[@class='oxd-userdropdown-tab\']");
private By logout=By.xpath("//a[.='Logout']");

public DashBoardPage(WebDriver driver)
{
	this.driver=driver;
}
public void getDashboard()
{
	driver.findElement(dashBoard);
}
public void clickLogout()
{
	driver.findElement(logout).click();
	}
}
