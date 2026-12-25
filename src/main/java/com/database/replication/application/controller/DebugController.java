package com.database.replication.application.controller;

import com.database.replication.application.service.DebugService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// Step 16: shows which MySQL server actually answers.
// server_id 1 = master, 2 = replica-1, 3 = replica-2.
@RestController
@RequestMapping("/debug")
@RequiredArgsConstructor
public class DebugController {

    private final DebugService debugService;

    // GET /debug/read  -> read-only transaction -> should alternate 2, 3, 2, 3 ...
    @GetMapping("/read")
    public Map<String, Object> read() {
        return Map.of("transaction", "readOnly", "serverId", debugService.serverIdInReadTransaction());
    }

    // GET /debug/write -> read-write transaction -> should always be 1
    @GetMapping("/write")
    public Map<String, Object> write() {
        return Map.of("transaction", "readWrite", "serverId", debugService.serverIdInWriteTransaction());
    }
}
