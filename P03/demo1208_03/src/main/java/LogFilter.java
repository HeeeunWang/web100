import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LogFilter implements Filter{
    @Override 
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException{
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        long start = System.currentTimeMillis();
        System.out.println("[log] --> "+request.getMethod()+" "+ request.getRequestURI());
        try {
            chain.doFilter(request, response);
        } finally {
            long ms = System.currentTimeMillis()-start;
            System.out.println("[log] <-- "+response.getStatus()+" " + request.getRequestURI()+ " ("+ ms +" )");
        }
    }
}
