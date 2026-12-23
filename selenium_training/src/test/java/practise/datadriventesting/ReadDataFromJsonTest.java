package practise.datadriventesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJsonTest {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		//steps
		
		//1: parse json physical file into java object using java parse class
		JSONParser parser = new JSONParser();
		Object obj =parser.parse(new FileReader("C:\\Users\\Lenovo\\OneDrive\\Desktop\\testdata\\appCommonData.json"));
		
		//2: convert Java obj into Json obj using down casting
		JSONObject map = (JSONObject)obj;
		
		//3: get the value from json file usin key
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout"));
	}

}
