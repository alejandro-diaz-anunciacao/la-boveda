package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Release {
    private int id;
    private String name;
    private LocalDate releaseDate;
    private String genre;
    private String isrc;
    private String coverArtPath;
    private double duration;
    private BigDecimal earnings;
}
