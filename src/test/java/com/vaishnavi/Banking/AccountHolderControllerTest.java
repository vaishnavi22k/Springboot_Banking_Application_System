package com.vaishnavi.Banking;
import com.vaishnavi.Banking.account.controller.AccountHolderController;
import com.vaishnavi.Banking.account.service.AccountHolderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest(AccountHolderController.class)

class AccountHolderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountHolderService service;

    @Test
    void shouldCreateAccount() throws Exception {
        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Vaish\",\"email\":\"v@gmail.com\",\"balance\":1000}"))
                .andExpect(status().isOk());
    }
}


