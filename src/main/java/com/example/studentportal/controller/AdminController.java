package com.example.studentportal.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.studentportal.model.User;
import com.example.studentportal.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return adminService.getAllUsers();
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable String id) {
        adminService.deleteUser(id);
        return "User Deleted";
    }
}
	
