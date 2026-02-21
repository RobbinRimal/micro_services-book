package templet;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class OnlineBanking {

    public static void main(String[] args) {
        OnlineBanking onlineBanking=new OnlineBanking();
        onlineBanking.processTransaction(13,(Costomer c)-> System.out.println(c.getName()+" welcome back!"));
        onlineBanking.processTransaction(13,(Costomer c)-> System.out.println(c.getName()+" welcome back! you got a deal "));
    }


    public  void processTransaction(Integer id, Consumer<Costomer> costomerConsumer){


        Supplier<Costomer> costomer =()->{
            var cos=new Costomer();
            cos.setId(id);
            cos.setName("ross");
            cos.setBalance(1000D);
            return cos;

        };
       costomerConsumer.accept(costomer.get());

    }

}
