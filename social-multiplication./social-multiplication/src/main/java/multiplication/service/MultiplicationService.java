package multiplication.service;

import multiplication.domain.Multiplication;
import org.springframework.stereotype.Service;

@Service
public interface MultiplicationService {

    /** create multiplication object with two factors.
     *
     * @return Multiplication
     */

    Multiplication createRandomMultiplication();
}
