package com.jsegomez.companies_crud.services;

import com.jsegomez.companies_crud.entities.Company;
import com.jsegomez.companies_crud.entities.enums.WebSiteCategory;
import com.jsegomez.companies_crud.repositories.CompanyRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
@Transactional
@Slf4j
@AllArgsConstructor
public class CompanyServiceImpl implements CompanyService{
    private CompanyRepository companyRepository;

    @Override
    public Company readByName(String name) {
        return this.companyRepository.findByName(name).orElseThrow(() -> new NoSuchElementException("Company with name " + name + " not found"));
    }

    @Override
    public Company readById(Long id) {
        return this.companyRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Company with id " + id + " not found"));
    }

    @Override
    public List<Company> readAll() {
        return this.companyRepository.findAll();
    }

    @Override
    public Page<Company> readPage(Pageable pageable) {
        return this.companyRepository.findAll(pageable);
    }

    @Override
    public Company create(Company company) {
        company.getWebSites().forEach(webSite -> {
            boolean isCategoryNull = Objects.isNull(webSite.getCategory());
            if(isCategoryNull) {
                webSite.setCategory(WebSiteCategory.NONE);
            }
        });

        return this.companyRepository.save(company);
    }

    @Override
    public Company update(Company company, Long id) {
        var existingCompany = this.readById(id);

        if (Objects.nonNull(company.getFounder())) {
            existingCompany.setFounder(company.getFounder());
        }
        if (Objects.nonNull(company.getLogo())) {
            existingCompany.setLogo(company.getLogo());
        }
        if (Objects.nonNull(company.getFoundationDate())) {
            existingCompany.setFoundationDate(company.getFoundationDate());
        }

        return this.companyRepository.save(existingCompany);
    }

    @Override
    public void delete(Long id) {
        Company company = this.readById(id);
        this.companyRepository.deleteById(company.getId());
    }
}
