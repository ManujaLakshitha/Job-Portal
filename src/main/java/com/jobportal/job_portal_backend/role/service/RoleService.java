package com.jobportal.job_portal_backend.role.service;


import com.jobportal.job_portal_backend.role.dto.RoleResponse;

import java.util.List;


public interface RoleService {


    List<RoleResponse> getAllRoles();


    RoleResponse getRoleById(Long id);

}