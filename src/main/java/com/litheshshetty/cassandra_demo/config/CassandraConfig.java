package com.litheshshetty.cassandra_demo.config;

import com.datastax.oss.driver.api.core.CqlSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.InetSocketAddress;

@Configuration
public class CassandraConfig {

    @Bean
    public CqlSession session() {
        return CqlSession.builder()
                .addContactPoint(new InetSocketAddress("127.0.0.1", 9042)) // Cassandra host + port
                .withLocalDatacenter("datacenter1") // 👈 must match your cluster's datacenter
                .withKeyspace("movie_db") // 👈 make sure this keyspace exists
                .build();
    }
}
