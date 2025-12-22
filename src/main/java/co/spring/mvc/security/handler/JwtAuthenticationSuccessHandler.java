package co.spring.mvc.security.handler;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import co.spring.mvc.security.service.JwtTokenProvider;
import co.spring.mvc.token.service.RefreshTokenService;
import co.spring.mvc.token.service.RefreshTokenVO;
import co.spring.mvc.user.service.UserVO;
import co.spring.mvc.user.service.impl.UserMapper;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthenticationSuccessHandler implements AuthenticationSuccessHandler{
	
	private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final UserMapper userDAO;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		// 일단 test 해보고 변경할건 변경하자
		ObjectMapper objectMapper = new ObjectMapper();
		
		try {
			String accessToken = jwtTokenProvider.createToken(authentication);
			String userId = authentication.getName();
			
			// 1. Principal(사용자 정보)에서 권한 목록 추출
	        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
	        
	        // 권한 문자열 목록 생성 (예: "ROLE_USER", "ROLE_ADMIN")
			List<String> roles = authorities.stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());
			
			UserVO userVO = userDAO.findByUser(userId); // 사용자 정보 가져오기
			refreshTokenService.deleteByTokenToUser(userVO.getMemberId()); // memberId를 이용하여 token삭제
			// 비밀번호 실패횟수 초기화
			userDAO.resetFailCount(userId); 
			
			RefreshTokenVO refreshTokenVO = refreshTokenService.createRefreshToken(userId); // 새로 만들어진 token 저장
			
			// 3. Refresh Token을 HttpOnly 쿠키에 설정
	        Cookie cookie = new Cookie("refresh_token", refreshTokenVO.getRefreshToken());
	        cookie.setHttpOnly(true);
	        cookie.setSecure(true); // HTTPS 환경 필수
	        cookie.setMaxAge((int) (refreshTokenVO.getExpirationTime() / 1000));
	        cookie.setPath("/"); 
	        
	        response.addCookie(cookie);
	        response.setContentType("application/json");
	        response.setCharacterEncoding("UTF-8");
	        
	        Map<String, Object> responseBody = new HashMap<>();
	        responseBody.put("accessToken", accessToken);
	        responseBody.put("message", "로그인 성공");
	        responseBody.put("userId", userId );
	        responseBody.put("roles",  roles);
	        
	        

	        response.getWriter().write(objectMapper.writeValueAsString(responseBody));
	        
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
