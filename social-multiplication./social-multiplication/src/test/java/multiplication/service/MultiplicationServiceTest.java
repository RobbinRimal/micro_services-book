package multiplication.service;

import multiplication.domain.Multiplication;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

@SpringBootTest
@RunWith(SpringRunner.class)
class MultiplicationServiceTest {
    @MockitoBean
    RandomGeneratorService randomGeneratorService;

    @Autowired
    MultiplicationService multiplicationService;



    @Test
    public void createRandomMultiplicationTest() {


        //given
        given(randomGeneratorService.generateRandomFactor()).
                willReturn(50, 30);

        //when
        Multiplication multiplication= multiplicationService.createRandomMultiplication();

        //than

        assertThat(multiplication.getFactorA()).isEqualTo(50);
        assertThat(multiplication.getFactorB()).isEqualTo(30);
        assertThat(multiplication.getResult()).isEqualTo(1500);


    }
}