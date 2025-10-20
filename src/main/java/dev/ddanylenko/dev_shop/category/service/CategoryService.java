package dev.ddanylenko.dev_shop.category.service;

import dev.ddanylenko.dev_shop.category.model.CategoryDTO;
import dev.ddanylenko.dev_shop.category.model.CategoryEntity;
import dev.ddanylenko.dev_shop.category.model.CategoryMapper;
import dev.ddanylenko.dev_shop.category.repository.CategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final Logger logger = LoggerFactory.getLogger(CategoryService.class);

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryEntity> getAll(){
        logger.info("Getting all categories");
        return categoryRepository.findAll();
    }

    public CategoryEntity getCategoryById(long id){
        logger.info("Getting category by id {}", id);
        return findById(id);
    }

    public CategoryEntity createCategory(CategoryDTO category){
        logger.info("Creating category {}", category.getName());
        CategoryEntity categoryEntity = CategoryMapper.CategoryDtoToCategoryEntity(category);
        if(categoryEntity.getId() != null){
            throw new IllegalArgumentException("Id should be null. But has been found id = " + categoryEntity.getId());
        }
        return categoryRepository.save(categoryEntity);
    }

    public CategoryEntity updateCategory(CategoryDTO categoryDTO){
        logger.info("Updating category {}", categoryDTO.getName());
        if(categoryDTO.getName() == null){
            throw new IllegalArgumentException("Name should not be null");
        }
        CategoryEntity categoryEntity = findById(categoryDTO.getId());
        categoryEntity.setName(categoryDTO.getName());
        categoryEntity.setMainCategory(categoryDTO.isMainCategory());
        return categoryRepository.save(categoryEntity);
    }

    public CategoryEntity findById(long id){
        return categoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Wasn't  founded category with id: " + id));
    }

}
