package dev.ddanylenko.dev_shop.good.repository;

import dev.ddanylenko.dev_shop.good.model.GoodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodRepository extends JpaRepository<GoodEntity, Long> {
}
