package com.tcs.dto;



import java.time.LocalDate;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter

public class LaptopResponseDTO {

    private Integer assetId;
    private String companyName;
    
    private LocalDate manufactureDate;
  
    private String performance;
    
}
