package com.neosoft.ExceptionController;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@Controller
public class Handler {
	
	@GetMapping("/welcome")
	public String  welcome() {
		int x=10;
		System.out.println("here before Aruthemetic exceptin");
		//int result =x/0;
		System.out.println("here before Aruthemetic exceptin");

		return "Exception Handler class Demo ";
		//return "Welcome To Pojo exception handling page  ";
				
	}
	
	
	
	@ExceptionHandler( value = ArithmeticException.class)
	public String handlingException(Model model) {	
	String msg="You Should Check whether You have put 0 ";
			model.addAttribute("errMsg",msg);
		return "error";
	}
}
