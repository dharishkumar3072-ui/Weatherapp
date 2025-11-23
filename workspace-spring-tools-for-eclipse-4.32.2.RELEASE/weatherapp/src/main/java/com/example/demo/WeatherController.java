package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Controller
public class WeatherController {
    @Autowired
    private WeatherService weatherService;
	@GetMapping("/")
	public String display()
	{
		return "weather";
	}
	
	@GetMapping("weather")
	public String show weather details (@RequestParam String City,
			Model model )
	{
	WeatherResponse weatherResponse = weatherService.getWeather(City);
	model.addAttribute("weather",weatherResponse);
		return "Weather";  
	}
}
