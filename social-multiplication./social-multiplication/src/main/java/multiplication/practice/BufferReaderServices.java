package multiplication.practice;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class BufferReaderServices {


    public String getBufferReader(BufferReaderProcesser bufferReaderProcesser) throws FileNotFoundException {
        try (
                BufferedReader bufferedReader = new BufferedReader(new FileReader("social-multiplication./social-multiplication/src/main/resources/hello.txt"));

        ) {
            return bufferReaderProcesser.Processfile(bufferedReader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

}
