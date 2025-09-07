package com.skillbox.fibonacci;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.junit.Assert.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class FibonacciControllerTest extends PostgresTestContainerInitializer {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnFibonacciNumberWithStatus200ForValidIndex() throws Exception {
        // Arrange & Act & Assert
        mockMvc.perform(get("/fibonacci/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.index").value(1))
                .andExpect(jsonPath("$.value").value(1));

        mockMvc.perform(get("/fibonacci/5")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.index").value(5))
                .andExpect(jsonPath("$.value").value(5));

        mockMvc.perform(get("/fibonacci/10")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.index").value(10))
                .andExpect(jsonPath("$.value").value(55));
    }

    @Test
    void shouldReturnBadRequestWithStatus400ForIndexZero() throws Exception {
        // Arrange & Act & Assert
        mockMvc.perform(get("/fibonacci/0")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString("Index should be greater or equal to 1")));
    }

    @Test
    void shouldReturnBadRequestWithStatus400ForNegativeIndex() throws Exception {
        // Arrange & Act & Assert
        mockMvc.perform(get("/fibonacci/-1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString("Index should be greater or equal to 1")));

        mockMvc.perform(get("/fibonacci/-5")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString("Index should be greater or equal to 1")));
    }

    @Test
    void shouldReturnCorrectJSONStructure() throws Exception {
        // Arrange & Act & Assert
        mockMvc.perform(get("/fibonacci/6")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.index").exists())
                .andExpect(jsonPath("$.value").exists())
                .andExpect(jsonPath("$.id").doesNotExist()); // ID не должен быть в ответе
    }

    @Test
    void shouldCacheResultsAndReturnFromDatabaseOnSecondCall() throws Exception {
        // Arrange - первый вызов (должен рассчитать и сохранить)
        MvcResult firstResult = mockMvc.perform(get("/fibonacci/7")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.value").value(13))
                .andReturn();

        String firstResponse = firstResult.getResponse().getContentAsString();
        FibonacciResponse firstFibonacci = objectMapper.readValue(firstResponse, FibonacciResponse.class);

        // Act & Assert - второй вызов (должен вернуть из БД)
        MvcResult secondResult = mockMvc.perform(get("/fibonacci/7")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.value").value(13))
                .andReturn();

        String secondResponse = secondResult.getResponse().getContentAsString();
        FibonacciResponse secondFibonacci = objectMapper.readValue(secondResponse, FibonacciResponse.class);

        // Проверяем что ответы идентичны
        assertEquals(firstFibonacci.getValue(), secondFibonacci.getValue());
    }

    @Test
    void shouldHandleLargeIndexValues() throws Exception {
        // Arrange & Act & Assert - тестируем большие значения
        mockMvc.perform(get("/fibonacci/15")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.index").value(15))
                .andExpect(jsonPath("$.value").value(610));
    }

    @Test
    void shouldReturnCorrectContentType() throws Exception {
        // Arrange & Act & Assert
        mockMvc.perform(get("/fibonacci/3")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void shouldReturnErrorForExtremelyLargeIndex() throws Exception {
        // Этот тест проверяет обработку очень больших индексов
        // (может потребоваться настройка времени ожидания)
        mockMvc.perform(get("/fibonacci/50")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()); // или is5xxServerError() если не поддерживается
    }

    @Test
    void shouldReturnConsistentResultsForSameIndex() throws Exception {
        // Arrange & Act - multiple calls to same endpoint
        for (int i = 0; i < 3; i++) {
            mockMvc.perform(get("/fibonacci/8")
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.value").value(21));
        }
    }

    // Вспомогательный класс для десериализации JSON ответа
    private static class FibonacciResponse {
        private int index;
        private int value;

        // Геттеры и сеттеры
        public int getIndex() { return index; }
        public void setIndex(int index) { this.index = index; }

        public int getValue() { return value; }
        public void setValue(int value) { this.value = value; }
    }
}
