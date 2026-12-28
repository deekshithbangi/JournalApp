package com.deekshith.journal.service;

import static org.mockito.Mockito.*;
import com.deekshith.journal.entity.User;
import com.deekshith.journal.respository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;

@Disabled
@ActiveProfiles("dev")
public class UserServiceDetailsImpTest {

    @InjectMocks                                        // mocks the dependency injection as actual service
    private UserServiceDetailsImp userDetailsService;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);   // considers the above defined userDetailService object.
    }

    @Disabled
    @Test
    void loadUserByUserNameTest() {
        when(userRepository.findByUserName(ArgumentMatchers.anyString()))
                .thenReturn(User.builder().userName("ram").password("jfhaj").roles(new ArrayList<>()).build());
        UserDetails user = userDetailsService.loadUserByUsername("ram");
        Assertions.assertNotNull(user);
    }
}