package co.spring.mvc.security.filter;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import co.spring.mvc.user.service.UserVO;


public class JsonAuthenticationFilter extends AbstractAuthenticationProcessingFilter{

	public JsonAuthenticationFilter(AuthenticationManager authenticationManager) {
        // 🚨 필터가 처리할 URL을 명시합니다.
        super(new AntPathRequestMatcher("/auth/signIn", "POST")); 
        setAuthenticationManager(authenticationManager);
    }

	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
			throws AuthenticationException, IOException, ServletException {
		ObjectMapper objectMapper = new ObjectMapper();
		UserVO userVO = objectMapper.readValue(request.getInputStream(), UserVO.class);
		request.setAttribute("username", userVO.getUserId());
		 UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(
	        		userVO.getUserId()
	        		,userVO.getPassword()
	        );
		// TODO Auto-generated method stub
		 return this.getAuthenticationManager().authenticate(authRequest);
	}

}
