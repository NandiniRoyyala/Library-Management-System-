package com.nt.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.nt.modal.Student;



@Controller
public class StudentController {

	@GetMapping("/student")
	public String getMethodName(Model model) {

		List<Student> list = Arrays.asList(
				new Student(1, "Sunil", "CoreJava"),
				new Student(2, "Suresh", "Spring"),
				new Student(3, "Ganesh", "SpringBoot"), 
				new Student(4, "Vali", "Microservices"),
				new Student(5, "Kamal", "RestFul"));
		        model.addAttribute("students", list);
		        return "student";
	}

}
