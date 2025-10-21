package dev.ddanylenko.dev_shop.category.model;

import jakarta.persistence.Column;

public class CategoryMapper {
    public static CategoryEntity CategoryDtoToCategoryEntity(CategoryDTO categoryDTO) {
        return new CategoryEntity(categoryDTO.getId(), categoryDTO.getName(), categoryDTO.isMainCategory());
    }

    public static CategoryDTO CategoryEntityToCategoryDto(CategoryEntity categoryEntity) {
        return new CategoryDTO(categoryEntity.getId(), categoryEntity.getName(), categoryEntity.getMainCategory());
    }
}
