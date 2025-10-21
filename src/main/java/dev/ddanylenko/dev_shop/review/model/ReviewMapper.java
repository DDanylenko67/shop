package dev.ddanylenko.dev_shop.review.model;

public class ReviewMapper {
    public static ReviewEntity ReviewDtoToReviewEntity(ReviewDto dto) {
        return new ReviewEntity(dto.getId(), dto.getContent(), dto.getUserEntity(), dto.getGood(), dto.getStars());
    }

    public static ReviewDto ReviewEntityToReviewDto(ReviewEntity entity) {
        return new ReviewDto(entity.getId(), entity.getContent(), entity.getUserEntity(), entity.getGood(), entity.getStars());
    }
}
