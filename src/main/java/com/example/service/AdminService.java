package com.example.service;

import java.util.Optional;

import com.example.entity.Admin;

public interface AdminService {

    Optional<Admin> login(String email, String password);

}