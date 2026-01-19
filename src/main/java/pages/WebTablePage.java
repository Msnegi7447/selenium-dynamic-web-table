package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Base.baseTest;

public class WebTablePage extends baseTest {
	private By TableRows = By.xpath("//div[@class='rt-tbody']//div[@class='rt-tr-group']");
	private By Search = By.id("searchBox");
	
	public WebDriver driver;
	
	public WebTablePage(WebDriver driver) {
		this.driver=driver;	
	}
	
	@Test
	public int getTotalRows() {
		int count = driver.findElements(TableRows).size();
		return count;
	}
	@Test
	public void searchField(String word) {
		driver.findElement(Search).sendKeys(word);
	}
	@Test
	public boolean valuePresent(String value) {
	List <WebElement> rows = driver.findElements(TableRows);
	for(WebElement count:rows) {
		if(count.getText().contains(value)) {
			return true;
		}
		
	}
	return false;	
	}
	
	@Test
	public void DeleteSelectedRow(String name) {
		String deletedPath = "//div[text()='"+name+"']/ancestor::div[@class='rt-tr-group']//span[@title='Delete']";
		driver.findElement(By.xpath(deletedPath)).click();
	}
	
}
