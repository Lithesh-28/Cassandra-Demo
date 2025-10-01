package com.litheshshetty.cassandra_demo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("movies")
public class Movie {
    @PrimaryKey
    private UUID id;
    private String title;
    private String director;
    private int releaseYear;
    private double rating;
}