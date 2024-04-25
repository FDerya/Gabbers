package dt23.gabbers.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dt23.gabbers.model.LoginDTO;
import dt23.gabbers.repository.PersonRepository;
import dt23.gabbers.service.HashService;
import dt23.gabbers.service.JwtTokenService;
import dt23.gabbers.service.LoginService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;


import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.http.ResponseEntity.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(LoginController.class)
class LoginControllerTest {
    private final MockMvc mockMvc;

    @MockBean
    private LoginService loginService;
    @MockBean
    private PersonRepository personRepository;
    @MockBean
    private JwtTokenService jwtTokenService;
    @MockBean
    private HashService hashService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    public LoginControllerTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    private LoginDTO nonExistingUser;
    private LoginDTO existingUser;

    @BeforeEach
    public void init() {
        existingUser = new LoginDTO("Dennis", "hoi");
        nonExistingUser = new LoginDTO("Gabriel", "hoi");
    }

    @Test
    public void loginExistingUser() {
        String jwtToken = "mockedJWTToken";
        Mockito.when(personRepository.getSalt(Mockito.anyString())).thenReturn("mockedSalt");
        Mockito.when(personRepository.getHash(Mockito.anyString())).thenReturn("mockedHash");
        Mockito.when(loginService.login(existingUser)).thenReturn(jwtToken);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.post("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(existingUser.toString());
        try {
            mockMvc.perform(request)
                    .andExpect(status().isOk());
        } catch (Exception exception) {
            assert(false);
        }
    }



    @Test
    public void loginNonExistingUser() throws Exception {

    }

}