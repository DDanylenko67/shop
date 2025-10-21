package dev.ddanylenko.dev_shop.review.model;

import dev.ddanylenko.dev_shop.good.model.GoodEntity;
import dev.ddanylenko.dev_shop.user.model.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ReviewDto {

    private Long id;

    @NotNull
    private String content;

    @NotNull
    private UserEntity userEntity;

    @NotNull
    private GoodEntity good;

    @NotNull
    private Stars stars;
}
