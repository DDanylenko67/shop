package dev.ddanylenko.dev_shop.good.model;

public class GoodMapper {
    public static GoodEntity GoodDtoToGoodEntity(GoodDto dto) {
        return new GoodEntity(dto.getId(), dto.getName(), dto.getDescription(), dto.getPrice(),
                dto.getIsDiscount(), dto.getNewPrice(), dto.getImages(), dto.getReviewEntities(), dto.getCategories());
    }

    public static GoodDto GoodEntityToGoodDto(GoodEntity entity) {
        return new GoodDto(entity.getId(), entity.getName(), entity.getDescription(), entity.getPrice(),
                entity.getIsDiscount(), entity.getNewPrice(), entity.getImages(), entity.getReviewEntities(), entity.getCategories());
    }
}
