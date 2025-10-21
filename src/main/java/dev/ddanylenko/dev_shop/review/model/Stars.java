package dev.ddanylenko.dev_shop.review.model;

import lombok.Getter;

@Getter
public enum Stars {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5);

    private final double starValue;

    Stars(double starValue) {
        this.starValue = starValue;
    }
}
