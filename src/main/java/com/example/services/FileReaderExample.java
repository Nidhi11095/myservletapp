package com.example.services;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class FileReaderExample {
	
    public static String[] getLines() {
    	
    	 List<String> lines;
    	
        try {
             lines = Files.readAllLines(Paths.get("/Users/nidhisharma/Downloads/codeOutput.txt"));
           
        } catch (IOException e) {
            e.printStackTrace();
            return new String[0];
        }
        String[] res = new String[lines.size()];
        int i = 0;
        for(String line : lines) {
        	res[i++] = line;
        }
        return res;
    }
}
