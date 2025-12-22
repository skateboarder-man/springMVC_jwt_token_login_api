package co.spring.mvc.security.web;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.spring.mvc.role.service.impl.RoleServiceImpl;
import co.spring.mvc.security.service.JwtTokenProvider;
import co.spring.mvc.token.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/*")
public class AuthController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(AuthController.class);
	private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;
    
    @PostMapping("/logout")
	public ResponseEntity<Map<String, String>>  logout (@CookieValue(name = "refresh_token", required = false) String refreshToken, HttpServletResponse response) throws Exception {
    	LOGGER.info("돌아나가나나나나");
		if (refreshToken != null) {
            // 1. 서버 DB/Redis에서 Refresh Token 정보 삭제 (무효화)
			refreshTokenService.deleteByToken(refreshToken);
            // refreshTokenService.deleteToken(refreshToken); 
        }
		
		// 2. 클라이언트 브라우저에 Refresh Token 쿠키 삭제 명령 전달
        ResponseCookie cookie = ResponseCookie.from("refresh_token", "")
            .httpOnly(true)
            .secure(true) // HTTPS 환경에서만 true
            .path("/")
            .maxAge(0) // 유효 시간을 0으로 설정하여 즉시 만료
            .build();
        
        Map<String, String> responseBody = new HashMap<>();
       
   	 	return ResponseEntity.ok()
   	            .header(HttpHeaders.SET_COOKIE, cookie.toString()) // 쿠키 삭제 명령
   	            .body(responseBody);

	}
    

}
