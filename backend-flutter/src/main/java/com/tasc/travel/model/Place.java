package com.tasc.travel.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Place {
    private Integer id;
    private String name;
    private String imageUrl;
    private Double rating;
    private Boolean isFavorite;
    private String category;
}
