package multiplication.service;

import multiplication.domain.Multiplication;
import multiplication.domain.MultiplicationResultAttempt;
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

    @Override
    public boolean checkAttempt(MultiplicationResultAttempt resultAttempt) {
        return resultAttempt.getResultAttempts() == resultAttempt.getMultiplication().getFactorA() *
                                                    resultAttempt.getMultiplication().getFactorB();
    }
}
