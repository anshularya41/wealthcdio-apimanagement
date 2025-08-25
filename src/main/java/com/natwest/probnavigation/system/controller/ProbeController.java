package com.natwest.probnavigation.system.controller;

import com.natwest.probnavigation.system.dto.CommandRequest;
import com.natwest.probnavigation.system.dto.ProbeResponse;
import com.natwest.probnavigation.system.service.ProbeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/probe")
public class ProbeController {

    @Autowired
    private ProbeService probeService;

    @PostMapping("/commands")
    public ResponseEntity<ProbeResponse> executeCommands(@RequestBody CommandRequest request) {
        try {
            ProbeResponse response = probeService.executeCommands(request.getCommands());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}