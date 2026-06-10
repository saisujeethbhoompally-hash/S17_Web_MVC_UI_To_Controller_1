package src.main.java.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import src.main.java.form.UserForm;

@Controller
public class RequestBodyController {

	@GetMapping("/userLogin")
	public String defaultPage(Model modelObj) {
		UserForm uf=new UserForm();
		modelObj.addAttribute("userForm",uf);
		return "userlogin";
	}
	
	@PostMapping("/userCredentialValidation")
	public String getUsersCredentialValidation(UserForm userForm ,Model modelObj) {
		String st="";
		String page="";
		if(null!=userForm) {
			if(null!=userForm.getLoginID()
					&& null!=userForm.getUserName()
					&& null!=userForm.getPassword()
					&& "Bhoompally Padma Rao Sai Sujeeth Chary".equalsIgnoreCase(userForm.getUserName())
					&& "Ayansh@031429".equalsIgnoreCase(userForm.getPassword())
					&& "SaiSujeeth".equalsIgnoreCase(userForm.getLoginID())) {
				st=userForm.getUserName() + " :: "+
						userForm.getLoginID()+" are correct credentials ";
				modelObj.addAttribute("modelObj",st);
				page= "validusercredential";
			}
			else {
				modelObj.addAttribute("msg"," User Entered invalid credentials ,Please cross check");
				page= "userlogin";
			}
		}
		else {
			modelObj.addAttribute("msg"," User Entered invalid credentials ,Please cross check");
			page= "userlogin";
		}
		return page;
	}
}
