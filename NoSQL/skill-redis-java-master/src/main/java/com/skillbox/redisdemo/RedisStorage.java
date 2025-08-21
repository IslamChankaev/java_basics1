package com.skillbox.redisdemo;

import org.redisson.api.*;

import java.util.Random;

public class RedisStorage {

    private static final Random random = new Random();

    private static final int USERS = 20;

    public final static String KEY = "ONLINE_USERS";

    public void initializeUsers(RedissonClient redisson) {
        RList<String> usersList = redisson.getList(KEY);
        usersList.clear();

        for (int i = 1; i <= USERS; i++) {
            usersList.add("Пользователь_" + i);
        }

        System.out.println("В Redis добавлено " + USERS + " пользователей");
    }

    public void displayUsersCycle(RedissonClient redisson) throws InterruptedException {
        RList<String> usersList = redisson.getList(KEY);

        for (int i = 0; i < usersList.size(); i++) {
            String user = usersList.get(i);
            int userNumber = i + 1;

            System.out.println("Отображаем пользователя №" + userNumber + ": " + user);

            if (random.nextInt(10) == 0) {
                displayRandomUser(usersList);
            }

            Thread.sleep(300);
        }
    }

    private void displayRandomUser(RList<String> usersList) {
        int randomIndex = random.nextInt(usersList.size());
        String randomUser = usersList.get(randomIndex);
        int randomUserNumber = randomIndex + 1;

        System.out.println("СЛУЧАЙНЫЙ ПОЛЬЗОВАТЕЛЬ (1 из 10 случаев):");
        System.out.println("Пользователь №" + randomUserNumber + " оплатил услугу: " + randomUser);
        System.out.println("Особое уведомление!");
    }

    public int getTotalUsers() {
        return USERS;
    }

}
