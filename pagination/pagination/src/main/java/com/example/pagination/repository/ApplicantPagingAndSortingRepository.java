package com.example.pagination.repository;

import com.example.pagination.entity.Applicant;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicantPagingAndSortingRepository extends PagingAndSortingRepository<Applicant,Long> {
}
