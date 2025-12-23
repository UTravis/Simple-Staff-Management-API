package com.travis.Staff.Management.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.travis.Staff.Management.API.model.Staff;

@Repository
public interface Repo extends JpaRepository<Staff, Integer> {
    
}
