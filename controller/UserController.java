package com.vcube.sbapp05.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vcube.sbapp05.model.User;
import com.vcube.sbapp05.service.UserService;

@Controller
public class UserController {
	
    @Autowired
    UserService Userservice;
	@GetMapping("/")
	 String home() {
	  return "login";
	}
	@PostMapping("/login")
	public String login(@RequestParam String username,
	                    @RequestParam String password,
	                    Model model) {

	    User user = Userservice.getUserByUsernameAndPassword(username, password);

	    if (user != null) {
	        return "redirect:/user";
	    }

	    model.addAttribute("error", "Invalid Credentials");
	    return "login";
	}


	

	
	@GetMapping("/user")
	String getAllUser(Model model) {
		model.addAttribute("user",Userservice.getalluser());
		return "user";
		
	}
	@GetMapping("/add")
	public String addUser(Model model) {
	    model.addAttribute("user", new User());
	    return "add-user";
	}

	
	@PostMapping("/save")
	public String saveUser(@ModelAttribute User user) {
		Userservice. insertuser(user);
        return "redirect:/user";

	}
	@GetMapping("/login")
	public String showLogin() {
	    return "login";
	}

}
