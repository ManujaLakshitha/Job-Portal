package com.jobportal.job_portal_backend.role.repository;

import com.jobportal.job_portal_backend.role.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleRepository extends JpaRepository<Role, Long> {

}