package multiplication.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Getter
@RequiredArgsConstructor
@ToString
@EqualsAndHashCode
public class MultiplicationResultAttempt {

    private  final User user;
    private final  Multiplication multiplication;
    private final Integer resultAttempts;


     MultiplicationResultAttempt(){
         user=null;
         multiplication=null;
         resultAttempts=-1;
     }
}
