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
        if(goodDto.getId() != null){
            throw new EntityNotFoundException("Id should be null!");
        }
        GoodEntity entity = GoodMapper.GoodDtoToGoodEntity(goodDto);
        return goodRepository.save(entity);
    }

    public GoodEntity updateGoodEntity(GoodDto goodDto) {
        logger.info("Updating good: {}", goodDto);
        GoodEntity entity = findById(goodDto.getId());
        if(entity.getName() == null){
            throw new EntityNotFoundException("Name should not be null!");
        }
        if(entity.getDescription() == null){
            throw new EntityNotFoundException("Description should not be null!");
        }
        if(entity.getPrice() == null){
            throw new EntityNotFoundException("Price should not be null!");
        }
        if(entity.getCategories() == null){
            throw new EntityNotFoundException("Categories should not be null!");
        }
        entity.setName(goodDto.getName());
        entity.setDescription(goodDto.getDescription());
        entity.setPrice(goodDto.getPrice());
        entity.setNewPrice(goodDto.getNewPrice());
        entity.setIsDiscount(goodDto.getIsDiscount());
        entity.setReviewEntities(goodDto.getReviewEntities());
        entity.setCategories(goodDto.getCategories());
        entity.setImages(goodDto.getImages());
        return goodRepository.save(entity);
    }


    public GoodEntity findById(long id){
        return goodRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Wasn't  founded good with id: " + id));
    }
}
