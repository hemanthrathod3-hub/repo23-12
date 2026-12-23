package com.webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize 
{
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		//Fetch the dimension
		Dimension dimension1 = driver.manage().window().getSize();
		System.out.println(dimension1);
		//height
		int dimHeight1 = dimension1.getHeight();
		System.out.println(dimHeight1);
		//width
		System.out.println(dimension1.getWidth());//1051
		//maximize the window
		Thread.sleep(2000);
		driver.manage().window().maximize();
		//print dimension of maximize window
		Dimension maxDim = driver.manage().window().getSize();
		System.out.println(maxDim);//(1552, 832)
		//fetch the height of maxmized window
		System.out.println("The Currenrt Height of the Broser window is: "+maxDim.getHeight());
		System.out.println("The Currenrt Height of the Broser window is: "+maxDim.height);
		//fetch the width of the maxmized window
		System.out.println("The Currenrt Height of the Broser window is: "+maxDim.getWidth());
		System.out.println("The Currenrt Height of the Broser window is: "+maxDim.width);
	}

}
