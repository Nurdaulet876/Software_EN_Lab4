//package com.example.labwork4.controller;
//
//import com.example.labwork4.model.ApplicationRequest;
//import com.example.labwork4.service.AppRequestService;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/requests")
//public class AppRequestController {
//
//    private final AppRequestService appRequestService;
//
//    public AppRequestController(AppRequestService appRequestService) {
//        this.appRequestService = appRequestService;
//    }
//
//    @GetMapping
//    public String getAllRequests(Model model) {
//        model.addAttribute("requests", appRequestService.getAll());
//        return "index";
//    }
//
//    @GetMapping("/pending")
//    public String getPendingRequests(Model model) {
//        model.addAttribute("requests", appRequestService.findByHandled(false));
//        return "pending";
//    }
//
//    @GetMapping("/processed")
//    public String getProcessedRequests(Model model) {
//        model.addAttribute("requests", appRequestService.findByHandled(true));
//        return "processed";
//    }
//
//    @GetMapping("/new")
//    public String showAddForm(Model model) {
//        model.addAttribute("applicationRequest", new ApplicationRequest());
//        return "add";
//    }
//
//    @PostMapping
//    public String addRequest(@ModelAttribute ApplicationRequest applicationRequest) {
//        applicationRequest.setHandled(false);
//        appRequestService.add(applicationRequest);
//        return "redirect:/requests";
//    }
//
//    @GetMapping("/{id}")
//    public String viewRequest(@PathVariable Long id, Model model) {
//        ApplicationRequest request = appRequestService.getById(id);
//        if (request == null) return "redirect:/requests";
//        model.addAttribute("request", request);
//        return "detail";
//    }
//
//    @PostMapping("/{id}/process")
//    public String processRequest(@PathVariable Long id) {
//        ApplicationRequest request = appRequestService.getById(id);
//        if (request != null) {
//            request.setHandled(true);
//            appRequestService.add(request);
//        }
//        return "redirect:/requests/" + id;
//    }
//
//    @PostMapping("/{id}/delete")
//    public String deleteRequest(@PathVariable Long id) {
//        appRequestService.delete(id);
//        return "redirect:/requests";
//    }
//}
