package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ERP_Login;
import pages.EditProductList;
import pages.Inventory;
import pages.ProductList;
import pages.Stock;


@Listeners(utils.Lisners.class) 

public class Test_Script extends BaseTest {
	
	@Test(priority = 0, enabled = true)
	public void testHRMSLogin() throws InterruptedException {

		// ERP - 1.Login functionality.
		ERP_Login erp_login = new ERP_Login(driver);
		erp_login.loginmethod();
	}
	
	@Test(priority = 1, enabled = true)
	public void testInventory() throws InterruptedException {
		
		//ERP - 2 Inventory
		Inventory inventory = new Inventory(driver);
		inventory.inventorymethod();
	}
	
	@Test(priority = 2, enabled = true )
	public void testproductlist() throws InterruptedException {
		
		//ERP - 3 Product list.
		ProductList productlist = new ProductList(driver);
		productlist.productlistmethod();
	}
	
	@Test(priority = 3, enabled = true)
	public void teststock() throws InterruptedException {
		
		//ERP - 4 Test Stock.
		Stock stock = new Stock(driver);
		stock.stockmethod();
	}
	
	@Test(priority = 4, enabled = true)
	public void testeditproductlist() throws InterruptedException {
	
		//ERP - 5 Edit Product list.
		EditProductList ep = new EditProductList(driver);
		ep.editproductlistmethod();
	}
}
