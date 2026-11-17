package com.example.ForgeX.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTO {
    private Long addressId;
    @NotBlank
    @Size(min = 5, max = 100)
    private String street;
    @NotBlank
    @Size(min = 5, max = 100)
    private String buildingName;
    @NotBlank
    @Size(min = 4, max = 60)
    private String city;
    @NotBlank
    @Size(min = 4, max = 60)
    private String state;
    @NotBlank
    @Size(min = 4, max = 60)
    private String country;
    @NotBlank
    @Size(min = 5, max = 12)
    @Pattern(regexp = "^[A-Za-z\\d\\s-]+$")
    private String pincode;
    @NotBlank
    @Size(min = 10, max = 15)
    @Pattern(regexp = "^\\+?[\\d\\s-]+$")
    private String phoneNumber;
}
