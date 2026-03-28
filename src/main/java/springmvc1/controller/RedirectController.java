package springmvc1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class RedirectController
{
	@RequestMapping("/one")
	public String one()
	{
		System.out.println("First");
		return "";
	}
	@RequestMapping("/two")
	public String two()
	{
		System.out.println("Second");
		return "";
	}

}
