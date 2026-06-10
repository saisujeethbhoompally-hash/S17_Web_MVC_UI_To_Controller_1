package src.main.java.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RequestQueryParametersController {
	@GetMapping("/requestquery")
public String getRequestQueryParametersData(@RequestParam("name") String name ,@RequestParam("Age") int age ,
		@RequestParam("gndr") String gender, Model modelObj) {
		String st=name+ " :: "+age+" :: "+gender+" :: "+"These are the details of the person";
		modelObj.addAttribute("data",st);
return "requestquery";	
}
}
