package multiplication.service;

import multiplication.domain.Multiplication;
import multiplication.domain.MultiplicationResultAttempt;
import multiplication.domain.User;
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
       // assertThat(multiplication.getResult()).isEqualTo(1500);


    }


    @Test
    void checkCorrectAttempt() {

        //given
        User user=new User("ross");
        Multiplication multiplication=new Multiplication(30,40);
        MultiplicationResultAttempt multiplicationResultAttempt=
                new MultiplicationResultAttempt(user,multiplication,1200);




        //when
     Boolean result=   multiplicationService.checkAttempt(multiplicationResultAttempt);


        //then
assertThat(result).isEqualTo(true);


    }

    @Test
    void checkWrongAttempt() {

        //given
        User user=new User("ross");
        Multiplication multiplication=new Multiplication(30,40);
        MultiplicationResultAttempt multiplicationResultAttempt=
                new MultiplicationResultAttempt(user,multiplication,1210);




        //when
        Boolean result=   multiplicationService.checkAttempt(multiplicationResultAttempt);


        //then
        assertThat(result).isEqualTo(false);


    }
}