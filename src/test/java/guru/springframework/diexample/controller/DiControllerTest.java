package guru.springframework.diexample.controller;

import guru.springframework.diexample.database.DIDataStore;
import guru.springframework.diexample.database.DataStore;
import guru.springframework.diexample.repositories.DiRepoImpl;
import guru.springframework.diexample.repositories.Repo;
import guru.springframework.diexample.service.DiService;
import guru.springframework.diexample.service.DiServiceImpl;
import guru.springframework.diexample.service.EmailService;
import guru.springframework.diexample.service.SmsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DiControllerTest {

    private DiController diController;

    @BeforeEach
    void setUp() {
        DataStore diDataStore = new DIDataStore("testUser", "testPassword", "testUrl");
        Repo diRepo = new DiRepoImpl(diDataStore);
        DiService diService = new DiServiceImpl(diRepo, new EmailService(), new SmsService());
        diController = new DiController(diService);
    }

    @Test
    void getGreeting() {
        // Given
        String expectedGreeting = "hello world";

        // When
        String actualGreeting = diController.getGreeting();

        // Then
        assertEquals(expectedGreeting, actualGreeting);

        System.out.println(actualGreeting);
    }
}
