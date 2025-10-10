package com.encora.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.encora.web.model.School;

public interface SchoolRepository extends JpaRepository<School, Integer> {

}
