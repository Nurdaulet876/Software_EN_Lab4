package com.example.labwork4.repository;

import com.example.labwork4.model.ApplicationRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppRequestRepository extends JpaRepository <ApplicationRequest, Long> {
    List<ApplicationRequest> findByHandled(boolean handled);

}
