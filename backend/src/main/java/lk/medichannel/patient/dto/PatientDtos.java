
package lk.medichannel.patient.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/** Request and response models for the authenticated patient's profile. */
public final class PatientDtos {

    private PatientDtos() {
    }

    public record ProfileResponse(
            Long id,
            String fullName,
            String email,
            String nic,
            LocalDate dateOfBirth,
            String gender,
            String phone,
            String address,
            String timeZone
    ) {
    }

    public record ProfileUpdateRequest(

            @NotBlank(message = "Phone number is required")
            @Size(max = 30, message = "Phone number cannot exceed 30 characters")
            @Pattern(
                    regexp = "07[0-9]{8}",
                    message = "Phone number must use the 07XXXXXXXX format"
            )
            String phone,

            @NotBlank(message = "Address is required")
            @Size(
                    min = 5,
                    max = 500,
                    message = "Address must contain between 5 and 500 characters"
            )
            String address,

            @Size(max = 20, message = "Gender cannot exceed 20 characters")
            @Pattern(
                    regexp = "^(MALE|FEMALE|OTHER|PREFER_NOT_TO_SAY)?$",
                    flags = Pattern.Flag.CASE_INSENSITIVE,
                    message = "Gender must be MALE, FEMALE, OTHER or PREFER_NOT_TO_SAY"
            )
            String gender,

            @NotBlank(message = "Timezone is required")
            @Size(max = 64, message = "Timezone cannot exceed 64 characters")
            String timeZone
    ) {
    }
}
