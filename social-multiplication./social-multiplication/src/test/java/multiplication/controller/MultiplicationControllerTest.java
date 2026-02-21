package multiplication.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import multiplication.domain.Multiplication;
import multiplication.service.MultiplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(MultiplicationController.class) // Focus only on the web layer
@AutoConfigureJsonTesters // Automatically initializes JacksonTester fields
class MultiplicationControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean // Replacement for @MockBean in Spring Boot 3.4+
    private MultiplicationService multiplicationService;

    @Autowired
    private JacksonTester<Multiplication> json;

    @Test
    void getRandomMultiplicationTest() throws Exception {
        // given
        given(multiplicationService.createRandomMultiplication())
                .willReturn(new Multiplication(30, 40));

        // when
        MockHttpServletResponse response = mvc.perform(
                        get("/multiplications/random")
                                .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // then
        assertThat(response.getStatus()).isEqualTo(HttpStatus.OK.value());
        // Note: Compare with the same values mocked (30, 40)
        assertThat(response.getContentAsString())
                .isEqualTo(json.write(new Multiplication(30, 40)).getJson());
    }
}
