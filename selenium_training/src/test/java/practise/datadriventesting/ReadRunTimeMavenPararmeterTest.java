package practise.datadriventesting;

import org.testng.annotations.Test;

public class ReadRunTimeMavenPararmeterTest {
	@Test
public void runtimeParameterTest() {


		 
		        String URL = System.getProperty("url");
		        String BROWSER = System.getProperty("browser");
		        String USERNAME = System.getProperty("username");
		        String PASSWORD = System.getProperty("password");

		        System.out.println("Env Data ==> URL ==> " + URL);
		        System.out.println("Browser Data ==> " + BROWSER);
		        System.out.println("Username ==> " + USERNAME);
		        System.out.println("Password ==> " + PASSWORD);
		    }
		
	}

