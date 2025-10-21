package dev.ddanylenko.dev_shop.review.model;

import dev.ddanylenko.dev_shop.good.model.GoodEntity;
import dev.ddanylenko.dev_shop.user.model.UserEntity;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@ToString
@Table(name = "review")
public class ReviewEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity userEntity;

    @ManyToOne
    @JoinColumn(name = "goods_id", nullable = false)
    private GoodEntity good;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Stars stars;

}
