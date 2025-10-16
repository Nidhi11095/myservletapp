package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.example.services.FileReaderExample;

@WebServlet(urlPatterns = {"/readFile", "/getTotalLines"})
public class ReadFileServlet extends HttpServlet {
	
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	
    	if(req.getRequestURI().contains("readFile")) {
    		System.out.println(req.getParameter("f"));
            List<String> lines = new ArrayList<>();

            try (InputStream inputStream = req.getInputStream();
            	     BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {

            	    StringBuilder str = new StringBuilder();
            	    int ch;

            	    while ((ch = reader.read()) != -1) {
            	        char c = (char) ch;

            	        if (c == '.') {
            	            lines.add(str.toString().trim());
            	            str.setLength(0); // clear StringBuilder
            	        } else {
            	            str.append(c);
            	        }
            	    }

       
            	    if (str.length() > 0) {
            	        lines.add(str.toString().trim());
            	    }
            	}

            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            StringBuilder json = new StringBuilder();
            json.append("{ \"data\": [");

            for (int i = 0; i < lines.size(); i++) {
                json.append("\"").append(lines.get(i).replace("\"", "\\\"")).append("\"");
                if (i < lines.size() - 1) {
                    json.append(", ");
                }
            }

            json.append("] }");

            response.getWriter().write(json.toString());
            
        } else if (req.getRequestURI().contains("getTotalLines")) {
        	
        	int total = 0;
        	
        	try (InputStream inputStream = req.getInputStream();
           	     BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {

           	    StringBuilder str = new StringBuilder();
           	    
           	    int ch;

           	    while ((ch = reader.read()) != -1) {
           	        char c = (char) ch;

           	        if (c == '.') {
           	            total++;
           	        }
           	    }
           	    
           	 StringBuilder json = new StringBuilder();
           	 json.append(total);

           	    
           	 response.getWriter().write(json.toString());
           	    
           	    
           	    

      
  
           	}
        	
        	
        	
    		
    	} 
    	
    	

    
	

    }
}
