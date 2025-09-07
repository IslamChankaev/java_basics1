package com.skillbox.fibonacci;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

    class FibonacciCalculatorTest {

        private FibonacciCalculator calculator;

        @BeforeEach
        void setUp() {
            calculator = new FibonacciCalculator();
        }

        @Test
        @DisplayName("Должен возвращать исключение при передаче порядкового номера меньше 1")
        void shouldThrowExceptionWhenPositionLessThanOne() {
            // Проверяем все некорректные значения
            assertThrows(IllegalArgumentException.class, () -> calculator.getFibonacciNumber(0));
            assertThrows(IllegalArgumentException.class, () -> calculator.getFibonacciNumber(-1));
            assertThrows(IllegalArgumentException.class, () -> calculator.getFibonacciNumber(-100));
        }

        @Test
        @DisplayName("Должен возвращать 1 для порядкового номера 1")
        void shouldReturnOneForPositionOne() {
            assertEquals(1, calculator.getFibonacciNumber(1));
        }

        @Test
        @DisplayName("Должен возвращать 1 для порядкового номера 2")
        void shouldReturnOneForPositionTwo() {
            assertEquals(1, calculator.getFibonacciNumber(2));
        }

        @Test
        @DisplayName("Должен корректно вычислять числа Фибоначчи для различных позиций")
        void shouldCalculateFibonacciNumbersCorrectly() {
            // Тестируем несколько известных значений последовательности Фибоначчи
            assertEquals(2, calculator.getFibonacciNumber(3));
            assertEquals(3, calculator.getFibonacciNumber(4));
            assertEquals(5, calculator.getFibonacciNumber(5));
            assertEquals(8, calculator.getFibonacciNumber(6));
            assertEquals(13, calculator.getFibonacciNumber(7));
            assertEquals(21, calculator.getFibonacciNumber(8));
            assertEquals(34, calculator.getFibonacciNumber(9));
            assertEquals(55, calculator.getFibonacciNumber(10));
        }

        @Test
        @DisplayName("Должен корректно работать с большими числами")
        void shouldHandleLargeNumbers() {
            // Тестируем несколько больших значений (если реализация это поддерживает)
            assertEquals(89, calculator.getFibonacciNumber(11));
            assertEquals(144, calculator.getFibonacciNumber(12));
        }
    }

