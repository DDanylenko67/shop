package dev.ddanylenko.dev_shop.category.model;



import jakarta.validation.constraints.NotNull;
import lombok.*;

@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {
    private Long id;

    @NotNull
    private String name;

    private boolean mainCategory = false;
}
