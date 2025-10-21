package dev.ddanylenko.dev_shop.user.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;

    @NotNull
    private String fullName;

    @NotNull
    private String password;

    @NotNull
    @Email
    private String email;

    private String phoneNumber;

    private String oblast;

    private String city;
}
