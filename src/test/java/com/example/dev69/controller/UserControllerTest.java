package com.example.dev69.controller;

import com.example.dev69.user.UserController;
import com.example.dev69.user.UserService;
import com.example.dev69.user.dto.CreateUserRequest;
import com.example.dev69.user.dto.UserResponse;
import com.example.dev69.user.exception.UsernameAlreadyExistsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.mockito.Mockito.when;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
public class UserControllerTest {

    private static final Logger log = LoggerFactory.getLogger(UserControllerTest.class);

    @Autowired MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @MockitoBean
    UserService userService;

    @Test
    void create_shouldReturn201_andUserResponse() throws Exception {
        log.info("GIVEN: a valid user registration request");
        // Given: given a SoftwareEngineer to create
        var request = new CreateUserRequest(
                "sher", "123456"
            );
        var saved = new UserResponse(
                1L, "sher"
            );
        // When
        when(userService.create(ArgumentMatchers.any()))
                .thenReturn(saved);
        log.info("WHEN: POST /api/v1/users is called");

        // Then
        mockMvc.perform(post("/api/v1/users")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
            .andDo(result -> log.info(
                "THEN: response status={}, body={}",
                result.getResponse().getStatus(),
                result.getResponse().getContentAsString()
            ))
            .andExpect(status().isCreated())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.username").value("sher"));

    }

    @Test
    void create_shouldReturn400_whenPasswordIsBlank() throws Exception {
        var request = new CreateUserRequest("sher", "");
        log.info("Given Request: body {}", objectMapper.writeValueAsString(request));

        mockMvc.perform(post("/api/v1/users")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
//            .andDo(result -> log.info(
//                "THEN: response status={}, body={}",
//                result.getResponse().getStatus(),
//                result.getResponse().getContentAsString()
//            ))
            .andDo(result -> {
                log.info("THEN: status={}", result.getResponse().getStatus());
                log.info("THEN: errorMessage={}", result.getResponse().getErrorMessage());
            })
            .andExpect(status().isBadRequest());
    }

    @Test
    void create_shouldReturn409_whenUsernameExists() throws Exception {

        when(userService.create(any())).thenThrow(new UsernameAlreadyExistsException());

        var request = new CreateUserRequest("sher", "Password123!");

        mockMvc.perform(post("/api/v1/users")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isConflict());
    }
}
