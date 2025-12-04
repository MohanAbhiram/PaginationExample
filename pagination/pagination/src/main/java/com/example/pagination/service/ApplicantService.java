package com.example.pagination.service;

import com.example.pagination.entity.Applicant;
import com.example.pagination.repository.ApplicantCrudRepository;
import com.example.pagination.repository.ApplicantPagingAndSortingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicantService {
    @Autowired
    private ApplicantCrudRepository applicantCrudRepository;

    @Autowired
    private ApplicantPagingAndSortingRepository applicantPagingAndSortingRepository;
    public List<Applicant> getAllApplicants() {
        Iterable<Applicant> all = applicantCrudRepository.findAll();

        List<Applicant> applicantList = new ArrayList<>();
        all.forEach(applicantList::add);

        return applicantList;
    }
    public Applicant saveApplicant(Applicant applicant) {
        applicantCrudRepository.save(applicant);
        return null;
    }
    public Iterable<Applicant> getApplicantsWithPagination(int page,int size){
        return applicantPagingAndSortingRepository.findAll(PageRequest.of(page, size));
    }
}
