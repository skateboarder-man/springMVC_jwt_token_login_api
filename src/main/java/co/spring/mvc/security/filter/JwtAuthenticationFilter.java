package co.spring.mvc.security.filter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.filter.OncePerRequestFilter;

import co.spring.mvc.security.service.JwtTokenProvider;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	private static final Logger LOGGER = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
	
	private final JwtTokenProvider jwtTokenProvider;
    
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		
		
		String token = jwtTokenProvider.resolveToken(request); // 헤더에서 추출
		
		if (token != null) {
			try {
                if (jwtTokenProvider.validateToken(token)) {
                    // 토큰이 유효하면 Security Context에 인증 정보 저장
                    Authentication authentication = jwtTokenProvider.getAuthentication(token);
                    // SecurityContext에 인증 정보 설정
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (io.jsonwebtoken.ExpiredJwtException e) {
                // Access Token이 만료된 경우 (401 처리는 EntryPoint에서 일괄 처리됨)
                // 단순히 Context에 인증 정보를 넣지 않고 다음 필터로 진행
            	LOGGER.info("Access Token 만료 감지.");
            }
		}
		
		filterChain.doFilter(request, response);
	}

}
