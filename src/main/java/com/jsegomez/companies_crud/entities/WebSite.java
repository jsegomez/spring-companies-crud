package com.jsegomez.companies_crud.entities;

import com.jsegomez.companies_crud.entities.enums.WebSiteCategory;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "web_site")
public class WebSite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_company")
    private Company company;

    @Column(length = 32, nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(length = 32, nullable = false)
    private WebSiteCategory category;

    @Column(columnDefinition = "text")
    private String description;
}

