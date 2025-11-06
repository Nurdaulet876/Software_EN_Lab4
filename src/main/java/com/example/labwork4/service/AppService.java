package com.example.labwork4.service;

import com.example.labwork4.model.ApplicationRequest;
import com.example.labwork4.model.Courses;
import com.example.labwork4.model.Operators;
import com.example.labwork4.repository.AppRequestRepository;
import com.example.labwork4.repository.CourseRepository;
import com.example.labwork4.repository.OperatorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppService {

    private final AppRequestRepository requestRepo;
    private final CourseRepository courseRepo;
    private final OperatorRepository operatorRepo;

    public AppService(AppRequestRepository requestRepo, CourseRepository courseRepo, OperatorRepository operatorRepo) {
        this.requestRepo = requestRepo;
        this.courseRepo = courseRepo;
        this.operatorRepo = operatorRepo;
    }

    public List<ApplicationRequest> getAllRequests(){ return requestRepo.findAll(); }
    public ApplicationRequest getRequest(Long id){ return requestRepo.findById(id).orElse(null); }
    public ApplicationRequest saveRequest(ApplicationRequest r){ return requestRepo.save(r); }
    public void deleteRequest(Long id){ requestRepo.deleteById(id); }
    public List<ApplicationRequest> getPending(){ return requestRepo.findByHandled(false); }
    public List<ApplicationRequest> getProcessed(){ return requestRepo.findByHandled(true); }


    public List<Courses> getCourses(){ return courseRepo.findAll(); }
    public Courses getCourse(Long id){ return courseRepo.findById(id).orElse(null); }
    public Courses saveCourse(Courses c){ return courseRepo.save(c); }
    public void deleteCourse(Long id){ courseRepo.deleteById(id); }


    public List<Operators> getOperators(){ return operatorRepo.findAll(); }
    public Operators getOperator(Long id){ return operatorRepo.findById(id).orElse(null); }
    public Operators saveOperator(Operators op){ return operatorRepo.save(op); }
    public void deleteOperator(Long id){ operatorRepo.deleteById(id); }
}
