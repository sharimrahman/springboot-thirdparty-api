package com.sharim.demo.controller;

import com.sharim.demo.dto.FilteredResponseDTO;
import com.sharim.demo.service.ThirdPartyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DataController
{
    @Autowired
    private ThirdPartyService service;

    @GetMapping("/user")
    public FilteredResponseDTO getUser()
    {
        return service.getUserData();
    }
}