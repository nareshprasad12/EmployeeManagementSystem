package com.example.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.entity.AssetRequest;
import com.example.entity.Employee;
import com.example.service.AssetService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/asset")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }
    
    @GetMapping("/request")
    public String requestAssetPage(Model model,
                                   HttpSession session) {

        if (session.getAttribute("loggedInEmployee") == null) {

            return "redirect:/employee/login";

        }

        model.addAttribute("assetRequest", new AssetRequest());

        return "assetForm";
    }
    
    @PostMapping("/request")
    public String requestAsset(
            @Valid @ModelAttribute AssetRequest assetRequest,
            BindingResult result,
            HttpSession session) {

        if (result.hasErrors()) {

            return "assetForm";
        }

        Employee employee =
                (Employee) session.getAttribute("loggedInEmployee");

        assetRequest.setEmployee(employee);

        assetService.requestAsset(assetRequest);

        return "redirect:/asset/history";
    }
    
    @GetMapping("/history")
    public String assetHistory(Model model,
                               HttpSession session) {

        Employee employee =
                (Employee) session.getAttribute("loggedInEmployee");

        if (employee == null) {

            return "redirect:/employee/login";
        }

        model.addAttribute("assets",
                assetService.getEmployeeAssets(employee.getId()));

        return "assetList";
    }
    
    @GetMapping("/edit/{id}")
    public String editAsset(@PathVariable Integer id,
                            Model model,
                            HttpSession session) {

        if (session.getAttribute("loggedInEmployee") == null) {
            return "redirect:/employee/login";
        }

        Optional<AssetRequest> asset =
                assetService.getAssetById(id);

        if (asset.isPresent()) {

            model.addAttribute("assetRequest",
                    asset.get());

            return "assetForm";
        }

        return "redirect:/asset/history";
    }

   

    @PostMapping("/update")
    public String updateAsset(
            @Valid @ModelAttribute("assetRequest") AssetRequest assetRequest,
            BindingResult result,
            HttpSession session) {

        if (result.hasErrors()) {
            return "assetForm";
        }

        Employee employee =
                (Employee) session.getAttribute("loggedInEmployee");

        assetRequest.setEmployee(employee);

        assetService.updateAsset(assetRequest);

        return "redirect:/asset/history";
    }

   

    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Integer id,
                              HttpSession session) {

        if (session.getAttribute("loggedInEmployee") == null) {
            return "redirect:/employee/login";
        }

        assetService.deleteAsset(id);

        return "redirect:/asset/history";
    }

}