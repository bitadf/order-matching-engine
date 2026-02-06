package org.exchange.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GeneralErrorWriter {
    private final Path MARKET_ERROR_FILE = Paths.get("market_error.txt");

    public void writeMarketError(String error){
        try(FileWriter fw = new FileWriter(MARKET_ERROR_FILE.toFile() , true);
            BufferedWriter writer = new BufferedWriter(fw ,32764)){
            writer.write(error);
            writer.newLine();
            writer.flush();
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
