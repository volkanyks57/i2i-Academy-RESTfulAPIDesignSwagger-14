package com.i2i.academy.customerapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response payload representing a customer")
public class CustomerResponseDTO {

    @Schema(description = "Unique identifier of the customer", example = "1")
    private Long id;

    @Schema(description = "First name of the customer", example = "Volkan")
    private String firstName;

    @Schema(description = "Last name of the customer", example = "Yuksel")
    private String lastName;

    @Schema(description = "Email address of the customer", example = "volkan@example.com")
    private String email;

    @Schema(description = "Phone number of the customer", example = "+905551112233")
    private String phone;
}