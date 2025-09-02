package com.projectOne.projectOne.externalApis;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.projectOne.projectOne.entities.WhetherResponse;

@Service
public class CommonApiUtils {
	
	private RestTemplate restTemplate = new RestTemplate();
	
	private static volatile Properties properties =null ;
	
	public static Properties getproperties() throws IOException {
		if (properties == null) {
			synchronized (CommonApiUtils.class) {
				{
					if (properties == null) {
						try (InputStream inputStream = CommonApiUtils.class.getClassLoader().getResourceAsStream("client.properties")) {
							if (inputStream == null) {
								throw new FileNotFoundException("File Not Found");
							}
							properties = new Properties();
							properties.load(inputStream);
						}
					}
				}
			}
		}
		return properties;
	}

	public WhetherResponse fetchWhether(double latitude, double longitude) throws IOException {
		Properties prop = getproperties();
		String url = prop.getProperty("whether_api_url");
		String api_key = prop.getProperty("whether_api_key");
		
		url=url.replace("{lat}", latitude+"");
		url=url.replace("{lon}", longitude+"");
		url=url.replace("{APIkey}", api_key);
		
		HttpHeaders headers = new HttpHeaders();
		headers.add("accept", "*");
		HttpEntity httpEntity = new HttpEntity( headers);
		ResponseEntity res = restTemplate.exchange(url,HttpMethod.GET, httpEntity, WhetherResponse.class, new Object[0]);
		return (WhetherResponse)res.getBody();
	}
	
	
	
}
