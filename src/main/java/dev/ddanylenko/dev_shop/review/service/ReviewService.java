package dev.ddanylenko.dev_shop.review.service;

import dev.ddanylenko.dev_shop.good.model.GoodEntity;
import dev.ddanylenko.dev_shop.order.model.OrderEntity;
import dev.ddanylenko.dev_shop.review.model.ReviewDto;
import dev.ddanylenko.dev_shop.review.model.ReviewEntity;
import dev.ddanylenko.dev_shop.review.model.ReviewMapper;
import dev.ddanylenko.dev_shop.review.model.Stars;
import dev.ddanylenko.dev_shop.review.repository.ReviewRepository;
import dev.ddanylenko.dev_shop.user.model.UserEntity;
import jakarta.persistence.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    private final Logger logger = LoggerFactory.getLogger(ReviewService.class);

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<ReviewEntity> getAll(){
        logger.info("Getting all reviews");
        return reviewRepository.findAll();
    }

    public ReviewEntity getById(long id){
        logger.info("Getting review by id: {}", id);
        return findById(id);
    }

    public ReviewEntity createReview(ReviewDto dto){
        logger.info("Creating new review: {}", dto);
        if(dto.getId() != null){
            throw new IllegalArgumentException("Review id should be null");
        }
        ReviewEntity reviewEntity = ReviewMapper.ReviewDtoToReviewEntity(dto);
        return reviewRepository.save(reviewEntity);
    }

    public ReviewEntity updateReview(ReviewDto dto){
        logger.info("Updating review: {}", dto);
        ReviewEntity reviewEntity = findById(dto.getId());
        reviewEntity = ReviewMapper.ReviewDtoToReviewEntity(dto);
        return reviewRepository.save(reviewEntity);
    }


    public ReviewEntity findById(long id){
        return reviewRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Wasn't founded review with id: " + id));
    }

}
