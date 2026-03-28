package springmvc1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class RedirectController
{
	@RequestMapping("/one")
	public String one()
	{
		System.out.println("First");
		return "redirect:/two";
	}
	@RequestMapping("/two")
	public RedirectView two()
	{
		RedirectView r=new RedirectView();
		r.setUrl("contact");
		System.out.println("Second");
		return r;
	}

}
