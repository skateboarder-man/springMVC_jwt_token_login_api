package co.spring.mvc.security.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

public class DebugOriginFilter implements Filter{

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
        String originHeader = req.getHeader("Origin");
        
        System.out.println("first [CORS DEBUG] Incoming Request Origin: " + originHeader); 
        if (originHeader != null) {
            System.out.println("🚨 [CORS DEBUG] Incoming Request Origin: " + originHeader); 
       } else {
            System.out.println("[CORS DEBUG] Incoming Request: No Origin header found.");
       }
       
       chain.doFilter(request, response);
		// TODO Auto-generated method stub
		 
	}

}
