package com.orangehrm.test;

import org.testng.annotations.Test;

import org.testng.Assert;
import com.orangehrm.base.BaseClass;

public class DummyClass extends BaseClass {
    @Test
	public void dummytest() {
		String title=driver.getTitle();
		 Assert.assertEquals(title, "OrangeHRM", "Test Failed - Title is not matching");
	    System.out.println("test passes");
	}
	
}
