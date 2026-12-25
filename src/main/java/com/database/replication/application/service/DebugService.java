package com.database.replication.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DebugService {

    // Uses the @Primary DataSource (lazy proxy -> QueryRouter), same as JPA.
    private final JdbcTemplate jdbcTemplate;

    @Transactional(readOnly = true)
    public Integer serverIdInReadTransaction() {
        return jdbcTemplate.queryForObject("SELECT @@server_id", Integer.class);
    }

    // Doesn't write anything; a normal (read-write) transaction is enough to route to master.
    @Transactional
    public Integer serverIdInWriteTransaction() {
        return jdbcTemplate.queryForObject("SELECT @@server_id", Integer.class);
    }
}
