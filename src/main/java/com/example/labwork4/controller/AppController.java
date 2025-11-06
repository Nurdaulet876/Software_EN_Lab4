package com.example.labwork4.controller;

import com.example.labwork4.model.ApplicationRequest;
import com.example.labwork4.model.Courses;
import com.example.labwork4.model.Operators;
import com.example.labwork4.service.AppService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/requests")
public class AppController {

    private final AppService service;

    public AppController(AppService service) {
        this.service = service;
    }

    @GetMapping
    public String home(Model model){
        model.addAttribute("requests", service.getAllRequests());
        return "index";
    }

    @GetMapping("/new")
    public String addRequestPage(Model model){
        model.addAttribute("applicationRequest", new ApplicationRequest());
        model.addAttribute("courses", service.getCourses());
        return "add";
    }

    @PostMapping("/save")
    public String saveRequest(@ModelAttribute ApplicationRequest r){
        r.setHandled(false);
        service.saveRequest(r);
        return "redirect:/requests";
    }

    @GetMapping("/{id}")
    public String requestDetail(@PathVariable Long id, Model model){
        model.addAttribute("request", service.getRequest(id));
        return "detail";
    }

    @PostMapping("/{id}/delete")
    public String deleteRequest(@PathVariable Long id){
        service.deleteRequest(id);
        return "redirect:/requests";
    }

    @GetMapping("/pending")
    public String pending(Model model){
        model.addAttribute("requests", service.getPending());
        return "index";
    }

    @GetMapping("/processed")
    public String processed(Model model){
        model.addAttribute("requests", service.getProcessed());
        return "index";
    }

    @GetMapping("/{id}/chooseOperators")
    public String chooseOperators(@PathVariable Long id, Model model){
        model.addAttribute("request", service.getRequest(id));
        model.addAttribute("operators", service.getOperators());
        return "chooseOperators";
    }

    @PostMapping("/{id}/assignOperators")
    public String assignOperators(@PathVariable Long id, @RequestParam List<Long> operatorIds){
        ApplicationRequest req = service.getRequest(id);
        List<Operators> list = new ArrayList<>();
        for(Long opId : operatorIds){
            list.add(service.getOperator(opId));
        }
        req.setOperators(list);
        req.setHandled(true);
        service.saveRequest(req);
        return "redirect:/requests/"+id+"/operators";
    }

    @GetMapping("/{id}/operators")
    public String viewAssigned(@PathVariable Long id, Model model){
        model.addAttribute("request", service.getRequest(id));
        return "assignedOperators";
    }

    @PostMapping("/{id}/removeOperator/{operatorId}")
    public String removeOperator(@PathVariable Long id, @PathVariable Long operatorId){
        ApplicationRequest req = service.getRequest(id);
        req.getOperators().removeIf(o -> o.getId().equals(operatorId));
        service.saveRequest(req);
        return "redirect:/requests/"+id+"/operators";
    }

    @GetMapping("/courses")
    public String courses(Model model){
        model.addAttribute("courses", service.getCourses());
        return "courses";
    }

    @GetMapping("/courses/add")
    public String addCoursePage(Model model){
        model.addAttribute("course", new Courses());
        return "addCourse";
    }

    @PostMapping("/courses/save")
    public String saveCourse(@ModelAttribute Courses course){
        service.saveCourse(course);
        return "redirect:/requests/courses";
    }

    @PostMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id){
        service.deleteCourse(id);
        return "redirect:/requests/courses";
    }

    @GetMapping("/operators")
    public String operators(Model model){
        model.addAttribute("operators", service.getOperators());
        return "operators";
    }

    @GetMapping("/operators/add")
    public String addOperatorPage(Model model){
        model.addAttribute("operator", new Operators());
        return "addOperator";
    }

    @PostMapping("/operators/save")
    public String saveOperator(@ModelAttribute Operators op){
        service.saveOperator(op);
        return "redirect:/requests/operators";
    }

    @PostMapping("/operators/delete/{id}")
    public String deleteOperator(@PathVariable Long id){
        service.deleteOperator(id);
        return "redirect:/requests/operators";
    }
}
