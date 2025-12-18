package multiplication.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

class RandomGeneratorServiceTest {


    RandomGeneratorService randomGeneratorService;

    @BeforeEach
    public  void setUp(){
        randomGeneratorService=new RandomGeneratorServiceImpl() ;


    }


    @Test
    void generateRandomFactor() {

        List<Integer> randomFactor= IntStream.range(0,1000)
                .map(x->randomGeneratorService.generateRandomFactor())
                .boxed().collect(Collectors.toList());

        assertThat(randomFactor)
                .containsOnlyElementsOf(IntStream.range(11, 100).boxed().collect(Collectors.toList()));




    }
}