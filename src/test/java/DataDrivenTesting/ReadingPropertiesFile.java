package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {
				
		FileInputStream fi=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\config.properties");
		
		//loading properties file
		Properties pro=new Properties();
		pro.load(fi);
		
		//Reading data from properties file
		
		String url=pro.getProperty("appurl");
		String email=pro.getProperty("email");
		String password=pro.getProperty("password");
		String order=pro.getProperty("orderid");
		String cid=pro.getProperty("customerid");
		
		System.out.println(url+" "+email+" "+password+" "+order+" "+cid);
		
		Set<String> keys=pro.stringPropertyNames();
		System.out.println(keys);
		
		Set<Object> key=pro.keySet();
		System.out.println(key);
		
		Collection<Object> values=pro.values();
		
		System.out.println(values);
		
		fi.close();

	}

}
