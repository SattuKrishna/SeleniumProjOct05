package spack;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ClassNine {
	
	
	@Test(dataProvider="getData")
	public void logintest(String username,String password)
	{
		
		System.out.println("User got successfully logged with his username "+username+"password"+password);
	}
	
	@DataProvider
	
	public Object[][] getData()
	{
		Object[][] data=new Object[3][2];
		
		data[0][0]="krishna";
		data[0][1]="12345";
		data[1][0]="rahul";
		data[1][1]="678910";
		data[2][0]="kris";
		data[2][1]="11121314";
		return data;
		
		
	}

}
