package multiplication.practice;

import java.io.BufferedReader;
import java.io.IOException;

@FunctionalInterface
public interface BufferReaderProcesser {
    public String Processfile(BufferedReader br) throws IOException;

}
