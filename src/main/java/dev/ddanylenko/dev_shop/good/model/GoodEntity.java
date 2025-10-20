package dev.ddanylenko.dev_shop.good.model;

import dev.ddanylenko.dev_shop.category.model.CategoriesEntity;
import dev.ddanylenko.dev_shop.review.model.ReviewEntity;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "goods")
public class GoodEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name ="description", nullable = false)
    private String description;

    @Column(name = "price", nullable = false)
    private double price;

    private boolean IsDiscount = false;

    private double newPrice;

    @Embedded
    private Images images;

    @OneToMany(mappedBy = "good", cascade = CascadeType.ALL)
    private List<ReviewEntity> reviewEntities = new ArrayList<>();

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "goods_categories",
            joinColumns = @JoinColumn(name = "goods_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<CategoriesEntity> categories = new ArrayList<>();
}

