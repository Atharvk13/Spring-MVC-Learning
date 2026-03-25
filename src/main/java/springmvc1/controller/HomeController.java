package springmvc1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
	@RequestMapping("/home")
	public String home()
	{
		System.out.println("Hello Atharv!!! This is Home Controller....");
		return "Index";
	}
	
	@RequestMapping("/about")
	public String about()
	{
		System.out.println("Hello Atharv!!!...this is About me controller.....");
		return "about";
	}

}
