
package lk.medichannel.doctor.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DoctorRequest(

        @NotNull(message = "User ID is required")
        @Positive(message = "User ID must be positive")
        Long userId,

        @NotNull(message = "Specialisation ID is required")
        @Positive(message = "Specialisation ID must be positive")
        Long specialisationId,

        @NotBlank(message = "SLMC number is required")
        @Size(max = 30, message = "SLMC number cannot exceed 30 characters")
        String slmcNumber,

        @NotBlank(message = "Qualifications are required")
        @Size(max = 10000, message = "Qualifications cannot exceed 10000 characters")
        String qualifications,

        @NotNull(message = "Experience years is required")
        @Min(value = 0, message = "Experience cannot be negative")
        Integer experienceYears,

        @NotNull(message = "Consultation fee is required")
        @DecimalMin(value = "0.00", message = "Fee cannot be negative")
        @Digits(integer = 10, fraction = 2,
                message = "Fee must have maximum 10 integer digits and 2 decimals")
        BigDecimal consultationFee,

        @Size(max = 10000, message = "Biography cannot exceed 10000 characters")
        String bio

) {
}
