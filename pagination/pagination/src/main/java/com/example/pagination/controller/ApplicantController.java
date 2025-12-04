package com.example.pagination.controller;

import com.example.pagination.entity.Applicant;
import com.example.pagination.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {
    @Autowired
    private ApplicantService applicantService;

    @GetMapping
    public List<Applicant> getAllApplicants(){
        return applicantService.getAllApplicants();
    }
    @PostMapping
    public Applicant saveApplicant(@RequestBody Applicant applicant){
        return applicantService.saveApplicant(applicant);
    }
    @GetMapping("/page")
    public Iterable<Applicant> getApplicantWithPagination(
            @RequestParam int page,
            @RequestParam int size){
        return applicantService.getApplicantsWithPagination(page,size);
    }
}
