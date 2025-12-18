package multiplication.service;

import multiplication.domain.Multiplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MultiplicationServiceImpl implements  MultiplicationService {

    RandomGeneratorService randomGeneratorService;

    public MultiplicationServiceImpl(RandomGeneratorService randomGeneratorService) {
        this.randomGeneratorService = randomGeneratorService;
    }

    @Override
    public Multiplication createRandomMultiplication() {
         Integer factorA=randomGeneratorService.generateRandomFactor();
         Integer factorB=randomGeneratorService.generateRandomFactor();
        return new Multiplication(factorA,factorB);
    }
}
