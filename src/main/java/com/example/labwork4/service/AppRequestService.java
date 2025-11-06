//package com.example.labwork4.service;
//
//import com.example.labwork4.model.ApplicationRequest;
//import com.example.labwork4.repository.AppRequestRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class AppRequestService {
//    private final AppRequestRepository appRequestRepository;
//
//    public AppRequestService(AppRequestRepository appRequestRepository) {
//        this.appRequestRepository = appRequestRepository;
//    }
//
//    public List<ApplicationRequest> getAll(){
//        return appRequestRepository.findAll();
//    }
//
//    public ApplicationRequest getById(Long id) {
//        return appRequestRepository.findById(id).orElse(null);
//    }
//
//
//    public List<ApplicationRequest> findByHandled(boolean handled){
//        return appRequestRepository.findByHandled(handled);
//    }
//
//    public ApplicationRequest add(ApplicationRequest applicationRequest){
//        return appRequestRepository.save(applicationRequest);
//    }
//
//    public void delete(Long id){
//        appRequestRepository.deleteById(id);
//    }
//
//}
