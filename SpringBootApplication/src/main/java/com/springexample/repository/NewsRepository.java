package com.springexample.repository;

import com.springexample.entity.News;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NewsRepository extends JpaRepository<News, Long> {
    List<News> findAllByOrderByDateDesc();
    List<News> findByCategoryIdOrderByDateDesc(Long categoryId);
}