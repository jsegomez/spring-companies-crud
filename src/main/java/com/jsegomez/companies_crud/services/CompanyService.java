package com.jsegomez.companies_crud.services;

import com.jsegomez.companies_crud.entities.Company;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CompanyService {
    Company readByName(String name);
    Company readById(Long id);
    List<Company> readAll();
    Page<Company> readPage(Pageable pageable);
    Company create(Company company);
    Company update(Company company, Long id);
    void delete(Long id);
}
