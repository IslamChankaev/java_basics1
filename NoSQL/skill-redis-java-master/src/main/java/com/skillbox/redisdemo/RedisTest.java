package com.skillbox.redisdemo;
import java.util.concurrent.TimeUnit;

public class RedisTest {

    public static void main(String[] args) throws InterruptedException {
        RedisManager redisManager = new RedisManager();
        RedisStorage redisStorage = new RedisStorage();

        try {
            redisStorage.initializeUsers(redisManager.getRedissonClient());

            System.out.println("Запуск сервиса отображения пользователей");
            System.out.println("Всего пользователей в базе: " + redisStorage.getTotalUsers());
            int cycleCount = 0;
            while (true) {
                cycleCount++;
                System.out.println("\nЦикл отображения №" + cycleCount);

                redisStorage.displayUsersCycle(redisManager.getRedissonClient());

                TimeUnit.SECONDS.sleep(1);
            }

        } catch (Exception e) {
            System.err.println(" Ошибка в работе приложения: " + e.getMessage());
            e.printStackTrace();
        } finally {
            redisManager.shutdown();
            System.out.println("\nПриложение завершило работу");
        }
    }
}
