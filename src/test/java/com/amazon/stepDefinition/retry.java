package com.amazon.stepDefinition;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class retry implements IRetryAnalyzer{
	
	int i = 1;
	int j = 2;

	public boolean retry(ITestResult result) {
		
		if(i<j)
		{
			i++;
			return true;
		}
		System.out.println(result.getName());
		return false;
	}
	
	

}
