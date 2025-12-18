package multiplication.service;

import org.springframework.stereotype.Service;

@Service
public interface RandomGeneratorService {
    /**
     * generate random number between 11 AND 99 and return
     * @return Integer
     */

    Integer generateRandomFactor();
}
