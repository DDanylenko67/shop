package dev.ddanylenko.dev_shop.good.service;

import dev.ddanylenko.dev_shop.good.repository.GoodRepository;
import org.springframework.stereotype.Service;

@Service
public class GoodService {

    private final GoodRepository goodRepository;

    public GoodService(GoodRepository goodRepository) {
        this.goodRepository = goodRepository;
    }
}
