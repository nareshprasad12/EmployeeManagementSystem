package com.example.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.entity.Employee;
import com.example.service.EmployeeService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("employee", new Employee());

        return "employeeRegister";
    }
    
    @PostMapping("/register")
    public String registerEmployee(@Valid @ModelAttribute Employee employee,
                                   BindingResult result,
                                   Model model) {

        if (result.hasErrors()) {
            return "employeeRegister";
        }

        if (employeeService.existsByEmail(employee.getEmail())) {

            model.addAttribute("emailError",
                    "Email already exists");

            return "employeeRegister";
        }

        employeeService.registerEmployee(employee);

        return "redirect:/employee/login";
    }
    
    @GetMapping("/login")
    public String loginPage(Model model) {

        model.addAttribute("employee", new Employee());

        return "employeeLogin";
    }
     
    
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {

        Optional<Employee> employee =
                employeeService.login(email, password);

        if(employee.isPresent()) {

            session.setAttribute("loggedInEmployee",
                                 employee.get());

            return "redirect:/employee/dashboard";
        }

        model.addAttribute("error",
                "Invalid Email or Password");

        return "employeeLogin";

    }
    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {

        if(session.getAttribute("loggedInEmployee")==null){

            return "redirect:/employee/login";

        }

        return "employeeDashboard";
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
    
    @GetMapping("/list")
    public String employeeList(Model model,
                               HttpSession session) {

        if(session.getAttribute("loggedInAdmin")==null){

            return "redirect:/admin/login";

        }

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        return "employees";

    }
    
    @GetMapping("/profile")
    public String profile(Model model,
                          HttpSession session) {

        Employee employee =
                (Employee) session.getAttribute("loggedInEmployee");

        if (employee == null) {
            return "redirect:/employee/login";
        }

        model.addAttribute("employee", employee);

        // Add this line
        model.addAttribute("role", "EMPLOYEE");

        return "employeeProfile";
    }
}