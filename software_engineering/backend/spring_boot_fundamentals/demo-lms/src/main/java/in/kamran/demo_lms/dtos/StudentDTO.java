package in.kamran.demo_lms.dtos;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class StudentDTO {
    private Long id;

    @NotBlank(message = "Name field cannot be blank")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    @NotBlank(message = "Email field cannot be blank")
    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Age field cannot be blank")
    @Min(value = 3, message = "Age must be at least 3 years")
    @Max(value = 18, message = "Age cannot be greater than 18 years")
    private Integer age;

    @PastOrPresent(message = "Date of joining cannot be in the future")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Student should be active")
    @JsonProperty("isActive")
    private Boolean isActive;
}
