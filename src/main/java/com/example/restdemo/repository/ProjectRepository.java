package com.example.restdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restdemo.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

}
