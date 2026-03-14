package com.jsegomez.companies_crud.repositories;

import com.jsegomez.companies_crud.entities.WebSite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WebSiteRepository extends JpaRepository<WebSite, Long> {

}
