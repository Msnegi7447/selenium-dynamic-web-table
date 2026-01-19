package Tests;



import org.testng.Assert;
import org.testng.annotations.Test;

import Base.baseTest;
import pages.WebTablePage;

public class WebTableTest extends baseTest{
	
	@Test
	public void WebPageTest() {
		WebTablePage tables = new WebTablePage(driver);
		System.out.println(tables.getTotalRows());
		Assert.assertTrue(tables.getTotalRows()>0,"Table has no rows");
		tables.searchField("Cierra");
		Assert.assertTrue(tables.valuePresent("Cierra"),"Field not found");
		tables.DeleteSelectedRow("Cierra");
		Assert.assertFalse(tables.valuePresent("Cierra"),"Row was not deleted");
		
	}
	
	

}
