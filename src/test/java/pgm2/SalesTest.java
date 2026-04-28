package pgm2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SalesTest {
	@Test
	public static void discounttwentyTest() {
		Assert.assertEquals(Sales.discount(12500),"20% discount");
	}
	
	@Test
	public static void discountthirtyTest() {
		Assert.assertEquals(Sales.discount(22570),"30% discount");
	}
	
	@Test
	public static void discountNullTest() {
		Assert.assertEquals(Sales.discount(2500),"No discount");
	}
}
