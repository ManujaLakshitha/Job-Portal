package com.jobportal.job_portal_backend.role.controller;


import com.jobportal.job_portal_backend.common.response.ApiResponse;
import com.jobportal.job_portal_backend.role.dto.RoleResponse;
import com.jobportal.job_portal_backend.role.service.RoleService;


import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {


    private final RoleService roleService;



    @GetMapping
    public ApiResponse<List<RoleResponse>> getAllRoles(){


        return new ApiResponse<>(
                true,
                "Roles fetched successfully",
                roleService.getAllRoles()
        );

    }



    @GetMapping("/{id}")
    public ApiResponse<RoleResponse> getRoleById(
            @PathVariable Long id){


        return new ApiResponse<>(
                true,
                "Role fetched successfully",
                roleService.getRoleById(id)
        );

    }

}