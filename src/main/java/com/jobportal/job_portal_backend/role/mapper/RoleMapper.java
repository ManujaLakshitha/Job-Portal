package com.jobportal.job_portal_backend.role.mapper;


import com.jobportal.job_portal_backend.role.dto.RoleResponse;
import com.jobportal.job_portal_backend.role.entity.Role;
import org.springframework.stereotype.Component;


@Component
public class RoleMapper {


    public RoleResponse toResponse(Role role){

        return new RoleResponse(
                role.getId(),
                role.getName()
        );
    }

}