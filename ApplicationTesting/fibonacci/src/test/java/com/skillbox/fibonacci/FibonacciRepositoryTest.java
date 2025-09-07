package com.skillbox.fibonacci;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class FibonacciRepositoryTest extends PostgresTestContainerInitializer {

    @Autowired
    FibonacciRepository repository;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    EntityManager entityManager;

    @Test
    void shouldSaveNewFibonacciNumberToDatabase() {
        // Arrange
        FibonacciNumber fibonacciNumber = new FibonacciNumber(5, 5);

        // Act
        FibonacciNumber savedNumber = repository.save(fibonacciNumber);

        // Assert
        assertNotNull(savedNumber.getId());
        assertEquals(5, savedNumber.getIndex());
        assertEquals(5, savedNumber.getValue());

        // Проверяем через прямой SQL запрос, что данные действительно в БД
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM fibonacci_numbers WHERE index = 5", Integer.class);
        assertEquals(1, count);
    }

    @Test
    void shouldFindFibonacciNumberByIndexFromDatabase() {
        // Arrange - сохраняем несколько чисел в БД
        FibonacciNumber number1 = new FibonacciNumber(1, 1);
        FibonacciNumber number2 = new FibonacciNumber(2, 1);
        FibonacciNumber number3 = new FibonacciNumber(3, 2);

        repository.save(number1);
        repository.save(number2);
        repository.save(number3);

        // Очищаем контекст persistence для эмуляции нового запроса
        entityManager.clear();

        // Act
        Optional<FibonacciNumber> foundNumber = repository.findByIndex(3);

        // Assert
        assertTrue(foundNumber.isPresent());
        assertEquals(3, foundNumber.get().getIndex());
        assertEquals(2, foundNumber.get().getValue());

        // Проверяем другие числа
        Optional<FibonacciNumber> foundNumber1 = repository.findByIndex(1);
        assertTrue(foundNumber1.isPresent());
        assertEquals(1, foundNumber1.get().getValue());

        Optional<FibonacciNumber> foundNumber2 = repository.findByIndex(2);
        assertTrue(foundNumber2.isPresent());
        assertEquals(1, foundNumber2.get().getValue());
    }

    @Test
    void shouldReturnEmptyOptionalWhenNumberNotFound() {
        // Act
        Optional<FibonacciNumber> foundNumber = repository.findByIndex(999);

        // Assert
        assertFalse(foundNumber.isPresent());
    }

    @Test
    void shouldNotCreateDuplicatesWhenSavingSameIndex() {
        // Arrange
        FibonacciNumber number1 = new FibonacciNumber(5, 5);
        FibonacciNumber number2 = new FibonacciNumber(5, 8); // Тот же индекс, другое значение

        // Act
        FibonacciNumber saved1 = repository.save(number1);
        FibonacciNumber saved2 = repository.save(number2);

        // Assert - должна быть только одна запись с индексом 5
        Long count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM fibonacci_numbers WHERE index = 5", Long.class);
        assertEquals(1, count);

        // Проверяем что значение обновилось
        Optional<FibonacciNumber> foundNumber = repository.findByIndex(5);
        assertTrue(foundNumber.isPresent());
        assertEquals(8, foundNumber.get().getValue());
    }

    @Test
    void shouldUpdateExistingRecordWhenSameIndex() {
        // Arrange
        FibonacciNumber initialNumber = new FibonacciNumber(5, 5);
        FibonacciNumber updatedNumber = new FibonacciNumber(5, 13); // Тот же индекс

        // Act
        FibonacciNumber savedInitial = repository.save(initialNumber);
        FibonacciNumber savedUpdated = repository.save(updatedNumber);

        // Assert - должен быть тот же ID (обновление, а не вставка)
        assertEquals(savedInitial.getId(), savedUpdated.getId());
        assertEquals(5, savedUpdated.getIndex());
        assertEquals(13, savedUpdated.getValue()); // Значение должно обновиться

        // Проверяем через репозиторий
        Optional<FibonacciNumber> foundNumber = repository.findByIndex(5);
        assertTrue(foundNumber.isPresent());
        assertEquals(13, foundNumber.get().getValue());
    }

    @Test
    void shouldHandleMultipleDifferentIndexes() {
        // Arrange
        FibonacciNumber number1 = new FibonacciNumber(1, 1);
        FibonacciNumber number2 = new FibonacciNumber(2, 1);
        FibonacciNumber number3 = new FibonacciNumber(3, 2);
        FibonacciNumber number4 = new FibonacciNumber(4, 3);

        // Act
        repository.save(number1);
        repository.save(number2);
        repository.save(number3);
        repository.save(number4);

        // Assert
        Long count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM fibonacci_numbers", Long.class);
        assertEquals(4, count);

        // Проверяем все записи
        assertTrue(repository.findByIndex(1).isPresent());
        assertTrue(repository.findByIndex(2).isPresent());
        assertTrue(repository.findByIndex(3).isPresent());
        assertTrue(repository.findByIndex(4).isPresent());
    }

    @Test
    void shouldPersistDataAcrossEntityManagerOperations() {
        // Arrange
        FibonacciNumber number = new FibonacciNumber(6, 8);

        // Act - сохраняем
        FibonacciNumber savedNumber = repository.save(number);
        Integer savedId = savedNumber.getId();

        // Очищаем контекст persistence (эмулируем новый запрос)
        entityManager.flush();
        entityManager.clear();

        // Act - ищем заново
        Optional<FibonacciNumber> foundNumber = repository.findByIndex(6);

        // Assert
        assertTrue(foundNumber.isPresent());
        assertEquals(savedId, foundNumber.get().getId());
        assertEquals(6, foundNumber.get().getIndex());
        assertEquals(8, foundNumber.get().getValue());
    }

    @Test
    void shouldMaintainDataIntegrityWithUniqueIndexConstraint() {
        // Arrange
        FibonacciNumber number1 = new FibonacciNumber(7, 13);
        repository.save(number1);

        // Act & Assert - попытка сохранить запись с тем же индексом
        FibonacciNumber number2 = new FibonacciNumber(7, 21);

        // Это должно обновить существующую запись, а не создать дубликат
        FibonacciNumber result = repository.save(number2);

        // Проверяем что запись только одна
        Long count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM fibonacci_numbers WHERE index = 7", Long.class);
        assertEquals(1, count);

        // Проверяем что значение обновилось
        Optional<FibonacciNumber> foundNumber = repository.findByIndex(7);
        assertTrue(foundNumber.isPresent());
        assertEquals(21, foundNumber.get().getValue());
    }

    @Test
    void shouldWorkWithLargeSequenceOfNumbers() {
        // Arrange - сохраняем последовательность чисел Фибоначчи
        int[] fibonacciSequence = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55};

        // Act
        for (int i = 0; i < fibonacciSequence.length; i++) {
            FibonacciNumber number = new FibonacciNumber(i + 1, fibonacciSequence[i]);
            repository.save(number);
        }

        // Assert
        Long count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM fibonacci_numbers", Long.class);
        assertEquals(fibonacciSequence.length, count);

        // Проверяем несколько значений
        assertEquals(1, repository.findByIndex(1).get().getValue());
        assertEquals(2, repository.findByIndex(3).get().getValue());
        assertEquals(55, repository.findByIndex(10).get().getValue());
    }
}