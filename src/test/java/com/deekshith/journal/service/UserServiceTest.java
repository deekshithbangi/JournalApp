package com.deekshith.journal.service;

import com.deekshith.journal.entity.User;
import com.deekshith.journal.respository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.deekshith.journal.respository.UserRepository;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {
    @Autowired
    private UserRepository userRepository;

    @Disabled
    @Test
    public void testAdd() {                        // 1 method equals to 1 test, even though we write 2 tests inside
        assertEquals(4, 2 + 1);   // checks weather expected(1st argument) is equal to actual(2nd argument)

        assertNotEquals(4, 4);  // checks weather argument1 not equal to arguments

        assertTrue(5 > 3);               // checks weather the condition is true or not
    }

    @Disabled                                      // can disable a test while executing
    @Test
    public void testFindByUserName() {
        assertNotNull(userRepository.findByUserName("ram")); // returns true if ram exists in the database
    }

    @Disabled
    @Test
    public void testIsJournalEntriesEmpty() {
        User user = userRepository.findByUserName("ram");
        assertTrue(!user.getJournalEntries().isEmpty());
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1, 1, 2",
            "5, 12, 17",
            "3,3,12"
    })
    public void testParameterized(int a, int b, int expected) {
        assertEquals(expected, a + b);
    }

    @Disabled
    @ParameterizedTest
    @ValueSource(strings = {
            "ram",
            "shyam",
            "admin"
    })
    public void testFindByUserNames(String name) {
        assertNotNull(userRepository.findByUserName(name), "failed for: " + name);
    }

    @Autowired
    private UserService userService;

    @Disabled
    @ParameterizedTest
    @ArgumentsSource(UserArgumentsProvider.class)
    public void testSaveNewUser(User user) {
        assertTrue(userService.saveNewUser(user));
    }
}