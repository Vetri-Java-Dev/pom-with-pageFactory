package com.test;
import org.testng.annotations.DataProvider;

import com.utility.ExcelUtil;

public class DataProviderForOrangeHRM {
	
	@DataProvider(name="testData")
	public Object[][] getValidCredential(){
		return ExcelUtil.readExcel("OrangeHRM-testData.xlsx","Sheet1");
	}
}
