package com.example.pagination.repository;

import com.example.pagination.entity.Applicant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicantCrudRepository extends CrudRepository<Applicant,Long> {
}
