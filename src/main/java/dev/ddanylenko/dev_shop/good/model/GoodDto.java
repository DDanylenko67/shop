package dev.ddanylenko.dev_shop.good.model;

import dev.ddanylenko.dev_shop.category.model.CategoryEntity;
import dev.ddanylenko.dev_shop.review.model.ReviewEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodDto {

    private Long id;

    @NotNull
    private String name;

    @NotNull
    private String description;

    @NotNull
    private Double price;

    private Boolean IsDiscount = false;

    private Double newPrice;

    private Images images;

    private List<ReviewEntity> reviewEntities = new ArrayList<>();

    @NotNull
    private List<CategoryEntity> categories = new ArrayList<>();

}
