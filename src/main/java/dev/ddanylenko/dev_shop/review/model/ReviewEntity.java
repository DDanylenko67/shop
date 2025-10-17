package dev.ddanylenko.dev_shop.review.model;

import dev.ddanylenko.dev_shop.category.model.CategoryEntity;
import dev.ddanylenko.dev_shop.good.model.GoodEntity;
import dev.ddanylenko.dev_shop.user.model.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "review")
public class ReviewEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "content")
    private String content;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity userEntity;

    @ManyToOne
    @JoinTable(name ="good_id")
    private GoodEntity good;

    @Enumerated(EnumType.STRING)
    private Stars stars;

}
