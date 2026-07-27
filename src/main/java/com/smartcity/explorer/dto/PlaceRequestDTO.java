package com.smartcity.explorer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceRequestDTO {
    private String name;
    private String category;
    private Double latitude;
    private Double longitude;
}
