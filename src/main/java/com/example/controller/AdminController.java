package com.example.controller;

import java.util.Optional;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Admin;
import com.example.entity.Employee;
import com.example.service.AdminService;
import com.example.service.AssetService;
import com.example.service.DashboardService;
import com.example.service.EmployeeService;
import com.example.service.LeaveService;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private final AdminService adminService;
    private final EmployeeService employeeService;
    private final LeaveService leaveService;
    private final AssetService assetService;
    private final DashboardService dashboardService;
    
    public AdminController(AdminService adminService,
            EmployeeService employeeService,
            LeaveService leaveService,
            AssetService assetService,
            DashboardService dashboardService) {

this.adminService = adminService;
this.employeeService = employeeService;
this.leaveService = leaveService;
this.assetService = assetService;
this.dashboardService = dashboardService;

}

    @GetMapping("/login")
    public String loginPage() {
        return "adminLogin";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {

        Optional<Admin> admin = adminService.login(email, password);

        if (admin.isPresent()) {

            session.setAttribute("loggedInAdmin", admin.get());

            return "redirect:/admin/dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");

        return "adminLogin";
    }
    
   
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
    
    @GetMapping("/employees")
    public String employeeList(
            @RequestParam(defaultValue = "0") int page,
            Model model,
            HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/admin/login";
        }

        Page<Employee> employeePage =
                employeeService.getEmployeesByPage(page);

        model.addAttribute("employeePage", employeePage);
        model.addAttribute("employees", employeePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", employeePage.getTotalPages());

        return "employees";
    }
    
    @GetMapping("/editEmployee/{id}")
    public String editEmployee(@PathVariable Integer id,
                               Model model,
                               HttpSession session) {

        if(session.getAttribute("loggedInAdmin")==null){

            return "redirect:/admin/login";

        }

        Optional<Employee> employee =
                employeeService.getEmployeeById(id);

        if(employee.isPresent()){

            model.addAttribute("employee",
                    employee.get());

            return "editEmployee";
        }

        return "redirect:/admin/employees";

    }
    
    @PostMapping("/updateEmployee")
    public String updateEmployee(
            @Valid @ModelAttribute Employee employee,
            BindingResult result) {

        if(result.hasErrors()){

            return "editEmployee";

        }

        employeeService.updateEmployee(employee);

        return "redirect:/admin/employees";

    }
    
    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable Integer id,
                                 HttpSession session) {

        if(session.getAttribute("loggedInAdmin")==null){

            return "redirect:/admin/login";

        }

        employeeService.deleteEmployee(id);

        return "redirect:/admin/employees";

    }
    
    @GetMapping("/employees/profile/{id}")
    public String employeeProfile(@PathVariable Integer id,
                                  Model model,
                                  HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/admin/login";
        }

        Optional<Employee> employee = employeeService.getEmployeeById(id);

        if (employee.isPresent()) {

            model.addAttribute("employee", employee.get());

            // Add this line
            model.addAttribute("role", "ADMIN");

            return "employeeProfile";
        }

        return "redirect:/admin/employees";
    }
    
    @GetMapping("/employees/search")
    public String searchEmployees(
            @RequestParam String type,
            @RequestParam String keyword,
            Model model,
            HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/admin/login";
        }

        model.addAttribute("employees",
                employeeService.searchEmployees(type, keyword));

        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);

        return "employees";
    }
    
    @GetMapping("/employees/sort")
    public String sortEmployees(
            @RequestParam String field,
            Model model,
            HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {
            return "redirect:/admin/login";
        }

        model.addAttribute("employees",
                employeeService.sortEmployees(field));

        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);

        return "employees";
    }
    
    @GetMapping("/leaves")
    public String leaveRequests(Model model,
                                HttpSession session) {

        if(session.getAttribute("loggedInAdmin")==null){

            return "redirect:/admin/login";

        }

        model.addAttribute("leaves",
                leaveService.getAllLeaves());

        return "adminLeaveList";

    }
    
    @GetMapping("/leave/approve/{id}")
    public String approveLeave(@PathVariable Integer id,
                               HttpSession session) {

        if(session.getAttribute("loggedInAdmin")==null){

            return "redirect:/admin/login";

        }

        leaveService.approveLeave(id);

        return "redirect:/admin/leaves";

    }
    
    @GetMapping("/leave/reject/{id}")
    public String rejectLeave(@PathVariable Integer id,
                              HttpSession session) {

        if(session.getAttribute("loggedInAdmin")==null){

            return "redirect:/admin/login";

        }

        leaveService.rejectLeave(id);

        return "redirect:/admin/leaves";

    }
    
    @GetMapping("/assets")
    public String assetRequests(Model model,
                                HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {

            return "redirect:/admin/login";

        }

        model.addAttribute("assets",
                assetService.getAllAssets());

        return "adminAssetList";

    }
    
    @GetMapping("/asset/approve/{id}")
    public String approveAsset(@PathVariable Integer id,
                               HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {

            return "redirect:/admin/login";

        }

        assetService.approveAsset(id);

        return "redirect:/admin/assets";

    }
    
    @GetMapping("/asset/reject/{id}")
    public String rejectAsset(@PathVariable Integer id,
                              HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {

            return "redirect:/admin/login";

        }

        assetService.rejectAsset(id);

        return "redirect:/admin/assets";

    }
    
    @GetMapping("/asset/deliver/{id}")
    public String deliverAsset(@PathVariable Integer id,
                               HttpSession session) {

        if (session.getAttribute("loggedInAdmin") == null) {

            return "redirect:/admin/login";

        }

        assetService.deliverAsset(id);

        return "redirect:/admin/assets";

    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model,
                            HttpSession session) {

        if(session.getAttribute("loggedInAdmin")==null){
            return "redirect:/admin/login";
        }

        model.addAttribute("dashboard",
                dashboardService.getDashboardData());

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        return "adminDashboard";
    }

}