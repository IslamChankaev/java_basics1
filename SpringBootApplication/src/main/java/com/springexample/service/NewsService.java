package com.springexample.service;

import com.springexample.entity.News;
import org.springframework.stereotype.Service;

import com.springexample.entity.Category;
import com.springexample.repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.Instant;
import java.util.List;

@Service
public class NewsService {

    private final NewsRepository newsRepository;
    private final CategoryService categoryService;

    @Autowired
    public NewsService(NewsRepository newsRepository, CategoryService categoryService) {
        this.newsRepository = newsRepository;
        this.categoryService = categoryService;
    }

    public List<News> getAllNews() {
        return newsRepository.findAllByOrderByDateDesc();
    }

    public News getNewsById(Long id) {
        return newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Новость с id " + id + " не найдена"));
    }

    public News createNews(News news) {
        // Проверяем существование категории
        Category category = categoryService.getCategoryById(news.getCategory().getId());
        news.setCategory(category);

        if (news.getDate() == null) {
            news.setDate(Instant.now());
        }

        return newsRepository.save(news);
    }

    public News updateNews(News news) {
        News existingNews = getNewsById(news.getId());

        // Проверяем существование новой категории
        Category category = categoryService.getCategoryById(news.getCategory().getId());

        existingNews.setTitle(news.getTitle());
        existingNews.setText(news.getText());
        existingNews.setCategory(category);

        return newsRepository.save(existingNews);
    }

    public void deleteNews(Long id) {
        News news = getNewsById(id);
        newsRepository.delete(news);
    }

    public List<News> getNewsByCategory(Long categoryId) {
        return newsRepository.findByCategoryIdOrderByDateDesc(categoryId);
    }
}