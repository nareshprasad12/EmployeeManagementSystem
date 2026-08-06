package com.example.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Employee;
import com.example.entity.LeaveRequest;
import com.example.service.LeaveService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/leave")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }
    
    @GetMapping("/apply")
    public String applyLeavePage(Model model,
                                 HttpSession session) {

        if(session.getAttribute("loggedInEmployee")==null){

            return "redirect:/employee/login";

        }

        model.addAttribute("leaveRequest",
                new LeaveRequest());

        return "leaveForm";

    }
    
    @PostMapping("/apply")
    public String applyLeave(
            @Valid @ModelAttribute LeaveRequest leaveRequest,
            BindingResult result,
            HttpSession session,
            Model model) {

        if(result.hasErrors()){

            return "leaveForm";

        }

        Employee employee =
                (Employee) session.getAttribute("loggedInEmployee");

        leaveRequest.setEmployee(employee);

        leaveService.applyLeave(leaveRequest);

        return "redirect:/leave/history";

    }
    
    @GetMapping("/history")
    public String leaveHistory(Model model,
                               HttpSession session) {

        Employee employee =
                (Employee) session.getAttribute("loggedInEmployee");

        if(employee==null){

            return "redirect:/employee/login";

        }

        model.addAttribute(
                "leaves",
                leaveService.getEmployeeLeaves(
                        employee.getId()));

        return "leaveList";

    }
    
    @GetMapping("/delete/{id}")
    public String deleteLeave(@PathVariable Integer id,
                              HttpSession session) {

        if(session.getAttribute("loggedInEmployee")==null){

            return "redirect:/employee/login";

        }

        leaveService.deleteLeave(id);

        return "redirect:/leave/history";

    }
    
    @PostMapping("/update")
    public String updateLeave(
            @Valid @ModelAttribute LeaveRequest leaveRequest,
            BindingResult result) {

        if(result.hasErrors()){

            return "leaveForm";

        }

        leaveService.updateLeave(leaveRequest);

        return "redirect:/leave/history";

    }
    
    @GetMapping("/edit/{id}")
    public String editLeave(@PathVariable Integer id,
                            Model model,
                            HttpSession session) {

        if(session.getAttribute("loggedInEmployee")==null){

            return "redirect:/employee/login";

        }

        Optional<LeaveRequest> leave =
                leaveService.getLeaveById(id);

        if(leave.isPresent()){

            model.addAttribute("leaveRequest",
                    leave.get());

            return "leaveForm";

        }

        return "redirect:/leave/history";

    }
    
    

}