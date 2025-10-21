package dev.ddanylenko.dev_shop.good.service;

import dev.ddanylenko.dev_shop.category.model.CategoryEntity;
import dev.ddanylenko.dev_shop.good.model.GoodDto;
import dev.ddanylenko.dev_shop.good.model.GoodEntity;
import dev.ddanylenko.dev_shop.good.model.GoodMapper;
import dev.ddanylenko.dev_shop.good.repository.GoodRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoodService {

    private final GoodRepository goodRepository;
    private final Logger logger = LoggerFactory.getLogger(GoodService.class);

    public GoodService(GoodRepository goodRepository) {
        this.goodRepository = goodRepository;
    }

    public List<GoodEntity> getAll() {
        logger.info("Getting all goods");
        return goodRepository.findAll();
    }

    public GoodEntity getById(Long id) {
        logger.info("Getting good by id: {}", id);
        return findById(id);
    }

    public GoodEntity createGoodEntity(GoodDto goodDto) {
        logger.info("Creating good: {}", goodDto);
        checkValues(goodDto);
        GoodEntity entity = GoodMapper.GoodDtoToGoodEntity(goodDto);
        return goodRepository.save(entity);
    }

    public GoodEntity updateGoodEntity(GoodDto goodDto) {
        logger.info("Updating good: {}", goodDto);
        checkValues(goodDto);
        GoodEntity entity = findById(goodDto.getId());
        entity = GoodMapper.GoodDtoToGoodEntity(goodDto);
        return goodRepository.save(entity);
    }

    public void checkValues(GoodDto goodDto) {
        logger.info("Checking if good with id {} is valid", goodDto.getId());
        if(goodDto.getId() != null){
            throw new EntityNotFoundException("Id should be null!");
        }
        if(goodDto.getPrice() < 0){
            throw new IllegalArgumentException("Price should be greater than zero!");
        }
        if(goodDto.getIsDiscount()){
            if(goodDto.getNewPrice() < 0){
                throw new IllegalArgumentException("New price with discount should be greater than zero!");
            }
        }
        if(goodDto.getCategories().size() < 2){
            throw new IllegalArgumentException("Good should have at least two categories!");
        }
    }

    public GoodEntity findById(long id){
        return goodRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Wasn't  founded good with id: " + id));
    }

}
