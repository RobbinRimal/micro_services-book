package multiplication.service;

import java.util.Random;

public class RandomGeneratorServiceImpl implements  RandomGeneratorService{
     final static int origin_FACTOR = 11;
     final static int bound_FACTOR = 100;
    @Override
    public Integer generateRandomFactor() {

        Random random = new Random();
        return random.nextInt(11,100);
    }
}
