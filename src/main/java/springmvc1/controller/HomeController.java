package springmvc1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

//Using Model object 

@Controller
public class HomeController {
	@RequestMapping("/home")
	public String home(Model model)
	{
		System.out.println("Hello Atharv!!! This is Home Controller....");
		model.addAttribute("name", "Atharv Ji!!");
		return "Index";
	}
	
	@RequestMapping("/about")
	public ModelAndView about()
	{
		System.out.println("Hello Atharv!!!...this is About me controller.....");
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("name", "Atharv Ji");
		modelAndView.addObject("Id", 12345);
		return modelAndView;
	} 

}
