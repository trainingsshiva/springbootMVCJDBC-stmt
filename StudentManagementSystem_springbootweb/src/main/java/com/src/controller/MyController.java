package com.src.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.src.model.Student;
import com.src.service.StudentServiceImpl;
import com.src.service.StudentServiceInterface;

@Controller
public class MyController {
	
	@Autowired
	StudentServiceInterface sservice;
	
	
	
	public StudentServiceInterface getSservice() {
		return sservice;
	}

	public void setSservice(StudentServiceImpl sservice) {
		this.sservice = sservice;
	}

	@RequestMapping("/")
	public String homePage()
	{
		System.out.println("hello everyone");
		return "index";
	}
	
	@RequestMapping(value = "/login", method = RequestMethod.POST)
	public String loginPage(@RequestParam("uname") String u,@RequestParam("pwd") String p,Model m)
	{
	
		
		if(u.equalsIgnoreCase("admin") && p.equalsIgnoreCase("admin"))
		{		
			System.out.println("hi");
			return "redirect:view";
		}
		else
		{
			m.addAttribute("msg","invalid username or password");
			return "index";
		}
	}
	
	@RequestMapping("/view")
	public String viewPage(Model m)
	{	
				
			List<Student> students=sservice.display();
			m.addAttribute("students",students);
			
			return "main";
		
	}
	
	@RequestMapping("/register")
	public String registerPage(Model m)
	{
		m.addAttribute("command",new Student());
		return "register";
	}
	
	@RequestMapping("/save")
	public String saveStudent(@ModelAttribute("std") Student std)
	{
		Student s = new Student(std.getStdid(),std.getStdname(),std.getStdmobno(),std.getStdemailid(),std.getStdm1marks(),std.getStdm2marks(),std.getStdm3marks());
		int result=sservice.addStudent(s);
		
		if(result>0)
		{
			return "redirect:view";
		}
		else
		{
			return "redirect:register";
		}
	}
	
	@RequestMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") int id)
	{
		Student s=new Student();
		s.setStdid(id);
		sservice.deleteStudent(s);
		return "redirect:/view";
	}
	
	@RequestMapping("/edit/{id}")
	public String editStudent(@PathVariable("id") int id,Model m)
	{		
		Student s=sservice.display(id);
	
		m.addAttribute("command",s);
		return "updatestudent";
	}
	
	@RequestMapping("/editstudent")
	public String updateStudent(@ModelAttribute("std")Student std)
	{	
		Student s = new Student(std.getStdid(),std.getStdname(),std.getStdmobno(),std.getStdemailid(),std.getStdm1marks(),std.getStdm2marks(),std.getStdm3marks());

		sservice.updateStudent(s);
		return "redirect:/view";
	}

}
