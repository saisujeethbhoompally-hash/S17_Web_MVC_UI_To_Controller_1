package src.main.java.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PathURIParameterVariablesController {
	
	@GetMapping("/{nm}/pathuriparametersvariables/{ag}/{phNO}/{gndr}")
	public String getPathURIParameterVariablesData(
			@PathVariable("nm") String name,
			@PathVariable("ag") int age,
			@PathVariable("phNO") long phoneNumber,
			@PathVariable("gndr") String gender,
			Model modelObj) {
		String st=name+" :: "+age+" :: "+phoneNumber +" :: "+gender +" :: " +"Are the user details";
		modelObj.addAttribute("modelObjData", st);
		return "pathuriparametervariable";
	}

}
