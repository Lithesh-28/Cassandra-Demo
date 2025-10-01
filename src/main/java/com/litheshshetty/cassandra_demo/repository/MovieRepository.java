package com.litheshshetty.cassandra_demo.repository;

import com.litheshshetty.cassandra_demo.entity.Movie;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MovieRepository extends CassandraRepository<Movie, UUID> {
}
