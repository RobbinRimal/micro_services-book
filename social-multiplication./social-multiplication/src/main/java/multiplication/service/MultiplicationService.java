package multiplication.service;

import multiplication.domain.Multiplication;
import multiplication.domain.MultiplicationResultAttempt;
import org.springframework.stereotype.Service;

@Service
public interface MultiplicationService {

    /** create multiplication object with two factors.
     *
     * @return Multiplication
     */

    Multiplication createRandomMultiplication();

    /** create check if the attempt has beeb mad by user.
     *
     * @return boolean
     */
    boolean checkAttempt(final MultiplicationResultAttempt
                                 resultAttempt);
}
