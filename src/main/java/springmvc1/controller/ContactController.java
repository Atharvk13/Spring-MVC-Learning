package springmvc1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import springmvc1.model.User;

@Controller
public class ContactController {
	@RequestMapping("/contact")
	public String showForm() 
	{
		return "contact";
	}

	/*
	 * public String formDetailsHandler(@RequestParam("name") String
	 * name, @RequestParam("email") String email, @RequestParam("password") String
	 * password, Model model) {
	 */
	@RequestMapping (path = "/processform", method = RequestMethod.POST)
	public String formDetailsHandler(@ModelAttribute User user, Model model)
	{
		/*
		 * String name=request.getParameter("name"); String
		 * email=request.getParameter("email"); String
		 * password=request.getParameter("password");
		 */
//		model.addAttribute("name", name);
//		System.out.println(name+" "+email+" "+password);
		if(user.getName().isEmpty())
		{
			System.out.println("Return Back!!!");
			return "redirect:/contact";
		}
		return "success";
	}
}
