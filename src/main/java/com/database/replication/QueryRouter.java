package com.database.replication;

import com.database.replication.dto.DataSourceType;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.concurrent.atomic.AtomicInteger;

public class QueryRouter extends AbstractRoutingDataSource {

    private static final Logger log = LoggerFactory.getLogger(QueryRouter.class);

    private final AtomicInteger counter = new AtomicInteger(0);

    @Override
    protected @Nullable Object determineCurrentLookupKey() {
        boolean isReadOnly = TransactionSynchronizationManager.isCurrentTransactionReadOnly();

        DataSourceType key;
        if (isReadOnly) {
            // getAndIncrement: read + increment in one atomic step (thread-safe round-robin)
            // floorMod: never negative, even after the counter overflows past Integer.MAX_VALUE
            key = Math.floorMod(counter.getAndIncrement(), 2) == 0
                    ? DataSourceType.REPLICA_1
                    : DataSourceType.REPLICA_2;
        } else {
            key = DataSourceType.MASTER;
        }

        // Step 16: one line per real connection fetch, e.g.
        // "Routing -> REPLICA_2 (readOnly=true, tx=...ProductService.getAllProducts)"
        log.info("Routing -> {} (readOnly={}, tx={})",
                key, isReadOnly, TransactionSynchronizationManager.getCurrentTransactionName());
        return key;
    }
}
