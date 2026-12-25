package com.database.replication;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// Needs the docker-compose MySQL containers running.
@SpringBootTest
class RoutingTest {

    @Autowired JdbcTemplate jdbc;                 // uses the @Primary DataSource (lazy proxy -> router)
    @Autowired PlatformTransactionManager txManager;

    private int serverIdInTransaction(boolean readOnly) {
        TransactionTemplate tx = new TransactionTemplate(txManager);
        tx.setReadOnly(readOnly);
        return tx.execute(status -> jdbc.queryForObject("SELECT @@server_id", Integer.class));
    }

    @Test
    void writeTransactionsGoToMaster() {
        assertThat(serverIdInTransaction(false)).isEqualTo(1);
    }

    @Test
    void readOnlyTransactionsAlternateBetweenReplicas() {
        List<Integer> servers = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            servers.add(serverIdInTransaction(true));
        }
        System.out.println("read-only transactions hit server ids: " + servers);
        assertThat(servers).doesNotContain(1);          // never master
        assertThat(servers).contains(2, 3);             // both replicas used
    }
}
