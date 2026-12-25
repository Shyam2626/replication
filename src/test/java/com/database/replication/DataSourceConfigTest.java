package com.database.replication;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

import static org.assertj.core.api.Assertions.assertThat;

// Needs the docker-compose MySQL containers running.
@SpringBootTest
class DataSourceConfigTest {

    @Autowired @Qualifier("masterDataSource")   DataSource master;
    @Autowired @Qualifier("replica1DataSource") DataSource replica1;
    @Autowired @Qualifier("replica2DataSource") DataSource replica2;

    private int serverId(DataSource ds) {
        return new JdbcTemplate(ds).queryForObject("SELECT @@server_id", Integer.class);
    }

    @Test
    void eachDataSourcePointsToTheRightServer() {
        assertThat(serverId(master)).isEqualTo(1);
        assertThat(serverId(replica1)).isEqualTo(2);
        assertThat(serverId(replica2)).isEqualTo(3);
    }
}
