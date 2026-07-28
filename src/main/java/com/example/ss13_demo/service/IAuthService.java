package com.example.ss13_demo.service;

import com.example.ss13_demo.models.dtos.req.RegisterReq;
import com.example.ss13_demo.models.entities.User;

public interface IAuthService {
    void register(RegisterReq req);
}
