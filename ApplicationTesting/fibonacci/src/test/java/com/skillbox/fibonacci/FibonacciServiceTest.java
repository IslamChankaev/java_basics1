package com.skillbox.fibonacci;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FibonacciServiceTest {

    @Mock
    private FibonacciRepository fibonacciRepository;

    @Mock
    private FibonacciCalculator fibonacciCalculator;

    @InjectMocks
    private FibonacciService fibonacciService;

    @Test
    @DisplayName("Должен бросить IllegalArgumentException при index < 0")
    void shouldThrowExceptionWhenIndexLessThanZero() {
        assertThrows(IllegalArgumentException.class, () -> fibonacciService.fibonacciNumber(-1));
        assertThrows(IllegalArgumentException.class, () -> fibonacciService.fibonacciNumber(-5));

        verifyNoInteractions(fibonacciRepository);
        verifyNoInteractions(fibonacciCalculator);
    }

    @Test
    @DisplayName("Должен вернуть число из БД, если оно существует, без вызова калькулятора")
    void shouldReturnNumberFromDatabaseWhenExists() {
        int index = 5;
        FibonacciNumber existingNumber = new FibonacciNumber(index, 5);

        when(fibonacciRepository.findByIndex(index))
                .thenReturn(Optional.of(existingNumber));

        FibonacciNumber result = fibonacciService.fibonacciNumber(index);

        assertNotNull(result);
        assertEquals(index, result.getIndex());
        assertEquals(5, result.getValue());

        verify(fibonacciRepository).findByIndex(index);
        verifyNoMoreInteractions(fibonacciRepository);
        verifyNoInteractions(fibonacciCalculator); // Калькулятор не вызывался
    }

    @Test
    @DisplayName("Должен рассчитать, сохранить и вернуть число, если его нет в БД")
    void shouldCalculateAndSaveNumberWhenNotInDatabase() {
        int index = 6;
        int calculatedValue = 8;

        when(fibonacciRepository.findByIndex(index))
                .thenReturn(Optional.empty()); // Числа нет в БД
        when(fibonacciCalculator.getFibonacciNumber(index))
                .thenReturn(calculatedValue); // Калькулятор возвращает значение

        FibonacciNumber result = fibonacciService.fibonacciNumber(index);

        assertNotNull(result);
        assertEquals(index, result.getIndex());
        assertEquals(calculatedValue, result.getValue());

        verify(fibonacciRepository).findByIndex(index); // Поиск в БД
        verify(fibonacciCalculator).getFibonacciNumber(index); // Расчет числа
        verify(fibonacciRepository).save(argThat(fibNumber ->
                fibNumber.getIndex() == index && fibNumber.getValue() == calculatedValue
        ));
    }

    @Test
    @DisplayName("Должен корректно обрабатывать индекс 0")
    void shouldHandleIndexZero() {
        int index = 0;
        FibonacciNumber existingNumber = new FibonacciNumber(index, 0);

        when(fibonacciRepository.findByIndex(index))
                .thenReturn(Optional.of(existingNumber));

        FibonacciNumber result = fibonacciService.fibonacciNumber(index);

        assertNotNull(result);
        assertEquals(0, result.getIndex());
        assertEquals(0, result.getValue());

        verify(fibonacciRepository).findByIndex(index);
        verifyNoMoreInteractions(fibonacciRepository);
        verifyNoInteractions(fibonacciCalculator);
    }

    @Test
    @DisplayName("Должен корректно обрабатывать граничные случаи (индексы 1 и 2)")
    void shouldHandleBoundaryCases() {
        FibonacciNumber number1 = new FibonacciNumber(1, 1);
        when(fibonacciRepository.findByIndex(1))
                .thenReturn(Optional.of(number1));

        FibonacciNumber result1 = fibonacciService.fibonacciNumber(1);
        assertEquals(1, result1.getValue());
        verify(fibonacciRepository).findByIndex(1);
        verifyNoInteractions(fibonacciCalculator);

        reset(fibonacciRepository, fibonacciCalculator);

        when(fibonacciRepository.findByIndex(2))
                .thenReturn(Optional.empty());
        when(fibonacciCalculator.getFibonacciNumber(2))
                .thenReturn(1);

        FibonacciNumber result2 = fibonacciService.fibonacciNumber(2);
        assertEquals(1, result2.getValue());
        verify(fibonacciRepository).findByIndex(2);
        verify(fibonacciCalculator).getFibonacciNumber(2);
        verify(fibonacciRepository).save(argThat(fibNumber ->
                fibNumber.getIndex() == 2 && fibNumber.getValue() == 1
        ));
    }

    @Test
    @DisplayName("Должен проверять корректность параметров при сохранении в БД")
    void shouldVerifyCorrectParametersWhenSaving() {
        int index = 10;
        int calculatedValue = 55;

        when(fibonacciRepository.findByIndex(index))
                .thenReturn(Optional.empty());
        when(fibonacciCalculator.getFibonacciNumber(index))
                .thenReturn(calculatedValue);

        FibonacciNumber result = fibonacciService.fibonacciNumber(index);

        verify(fibonacciRepository).save(argThat(fibNumber ->
                fibNumber.getIndex() == index && fibNumber.getValue() == calculatedValue
        ));
    }

    @Test
    @DisplayName("Должен проверять, что методы не вызываются лишний раз при наличии числа в БД")
    void shouldVerifyNoUnnecessaryCallsWhenNumberInDatabase() {
        int index = 7;
        FibonacciNumber existingNumber = new FibonacciNumber(index, 13);

        when(fibonacciRepository.findByIndex(index))
                .thenReturn(Optional.of(existingNumber));


        FibonacciNumber result = fibonacciService.fibonacciNumber(index);

        assertEquals(13, result.getValue());

        verify(fibonacciRepository).findByIndex(index);
        verifyNoMoreInteractions(fibonacciRepository);
        verifyNoInteractions(fibonacciCalculator);
    }

    @Test
    @DisplayName("Должен проверять полную последовательность вызовов при отсутствии числа в БД")
    void shouldVerifyCompleteCallSequenceWhenNumberNotInDatabase() {
        int index = 8;
        int calculatedValue = 21;

        when(fibonacciRepository.findByIndex(index))
                .thenReturn(Optional.empty());
        when(fibonacciCalculator.getFibonacciNumber(index))
                .thenReturn(calculatedValue);

        FibonacciNumber result = fibonacciService.fibonacciNumber(index);

        assertEquals(calculatedValue, result.getValue());

        InOrder inOrder = inOrder(fibonacciRepository, fibonacciCalculator);
        inOrder.verify(fibonacciRepository).findByIndex(index);
        inOrder.verify(fibonacciCalculator).getFibonacciNumber(index);
        inOrder.verify(fibonacciRepository).save(any(FibonacciNumber.class));
    }

    @Test
    @DisplayName("Должен проверять сообщение исключения при отрицательном индексе")
    void shouldCheckExceptionMessageForNegativeIndex() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> fibonacciService.fibonacciNumber(-1));

        assertTrue(exception.getMessage().contains("Index should be greater or equal to 1") ||
                exception.getMessage().contains("greater or equal to 1"));
    }
}