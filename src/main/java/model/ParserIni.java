package model;

import java.io.File;
import java.io.IOException;

import org.ini4j.*;

public class ParserIni {
    private Wini ini;
    
    public ParserIni() {
        try {
            ini = new Wini(new File("src/main/resources/config/config.ini"));
            
        }catch(IOException e){
            System.err.println(e.getMessage());
        }
    }
    
    public Wini getIni() {
        return this.ini;
    }

}
