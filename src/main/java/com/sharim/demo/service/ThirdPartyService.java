package com.sharim.demo.service;

import com.sharim.demo.dto.FilteredResponseDTO;
import com.sharim.demo.dto.ThirdPartyResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ThirdPartyService {

    @Autowired
    private RestTemplate restTemplate;

    public FilteredResponseDTO getUserData()
    {
        String url="https://jsonplaceholder.typicode.com/users/1";

        // 3rd party call
        ThirdPartyResponseDTO response=
                restTemplate.getForObject(url, ThirdPartyResponseDTO.class);

        // Filtering required fields
        FilteredResponseDTO filtered=new FilteredResponseDTO();
        filtered.setId(response.getId());
        filtered.setName(response.getName());
        filtered.setEmail(response.getEmail());
        filtered.setPhone(response.getPhone());

        return filtered;
    }
}
