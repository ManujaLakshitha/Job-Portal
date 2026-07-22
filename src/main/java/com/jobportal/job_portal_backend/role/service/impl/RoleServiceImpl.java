package com.jobportal.job_portal_backend.role.service.impl;


import com.jobportal.job_portal_backend.role.dto.RoleResponse;
import com.jobportal.job_portal_backend.role.entity.Role;
import com.jobportal.job_portal_backend.role.mapper.RoleMapper;
import com.jobportal.job_portal_backend.role.repository.RoleRepository;
import com.jobportal.job_portal_backend.role.service.RoleService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


import java.util.List;


@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {


    private final RoleRepository roleRepository;

    private final RoleMapper roleMapper;



    @Override
    public List<RoleResponse> getAllRoles(){


        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .toList();

    }



    @Override
    public RoleResponse getRoleById(Long id){


        Role role = roleRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Role not found")
                );


        return roleMapper.toResponse(role);

    }

}