package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

	
	@Value("${weather.api.key}")
	private String apikey;
private final String APIURL = 
"https://api.openweathermap.org/data/2.5/weather?q={City}&appid={apikey}&units=metric";

public WeatherResponse getWeather(String City)
{
RestTemplate restTemplate = new RestTemplate();
return restTemplate.getForObject(APIURL,WeatherResponse.class,City,apikey);  
}
}
