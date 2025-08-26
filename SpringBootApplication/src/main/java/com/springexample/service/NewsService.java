package com.springexample.service;

import com.springexample.News;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class NewsService {

    private final Map<Long, News> newsStorage = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public News getById(Long id) {
        News news = newsStorage.get(id);
        if (news == null) {
            throw new RuntimeException("Новость с id " + id + " не найдена");
        }
        return news;
    }

    public List<News> getAll() {
        return new ArrayList<>(newsStorage.values());
    }

    public News create(News news) {
        Long newId = idCounter.getAndIncrement();
        news.setId(newId);

        // Если дата не установлена, устанавливаем текущее время
        if (news.getDate() == null) {
            news.setDate(Instant.now());
        }

        newsStorage.put(newId, news);
        return news;
    }

    public News update(News news) {
        Long id = news.getId();
        if (id == null) {
            throw new RuntimeException("ID новости не может быть null");
        }

        if (!newsStorage.containsKey(id)) {
            throw new RuntimeException("Новость с id " + id + " не найдена");
        }

        // Сохраняем оригинальную дату создания
        News existingNews = newsStorage.get(id);
        news.setDate(existingNews.getDate());

        newsStorage.put(id, news);
        return news;
    }

    public void deleteById(Long id) {
        if (!newsStorage.containsKey(id)) {
            throw new RuntimeException("Новость с id " + id + " не найдена");
        }
        newsStorage.remove(id);
    }

    public void clearStorage() {
        newsStorage.clear();
        idCounter.set(1);
    }

    public int getNewsCount() {
        return newsStorage.size();
    }
}
