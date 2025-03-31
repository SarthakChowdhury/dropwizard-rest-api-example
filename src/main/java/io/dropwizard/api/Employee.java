package io.dropwizard.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Employee {

    @NotNull
    private Integer id;

    @NotBlank
    @Length(min = 2, max = 50)
    private String firstName;

    @NotEmpty
    @Length(min = 2, max = 50)
    private String lastName;

    @Pattern(regexp = ".+@.+\\\\.[a-z]+")
    private String email;
}
