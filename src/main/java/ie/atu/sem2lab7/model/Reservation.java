package ie.atu.sem2lab7.model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Reservation {

    @Id
    private Long id;
    private Long reservationID;

    @NotBlank(message = "equipmentTag is required")
    private String equipmentTag;

    @NotBlank(message = "StudentEmail is required")
    @Email(message = "studentEmail must be a valid email address")
    private String studentEmail;

    @NotNull(message = "studentEmail is required")
    private LocalDate reservationDate;

    @Min(value = 0, message = "startHour must be between 0 and 23")
    @Max(value = 23, message = "startHour must between 0 and 23")
    private int startHour;

    @Min(value = 1, message = "durationHours must be betwwen 1 and 24")
    @Max(value = 24, message = "durationHours must be between 1 and 24")
    private int durationHours;


}
