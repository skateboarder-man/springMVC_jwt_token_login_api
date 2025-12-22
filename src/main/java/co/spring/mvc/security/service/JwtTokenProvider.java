package co.spring.mvc.security.service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

public class JwtTokenProvider {
	private static final Logger LOGGER = LoggerFactory.getLogger(JwtTokenProvider.class);
	
	private final String SECRET_KEY = "6pivu9n2cvxKv72VQbPLvDjCju8KXkY3cPz_IV-mD2cUbDUYNc0abB_VJAdGKCK3RNKhwytZA8NHoMsATpA8iw"; // 💡 안전한 키로 변경 필수
	private Key key;
	
	// 토큰 유효 시간 (예: 30분)
	private final long EXPIRATION_TIME = 3600000;
	
	// 권한 정보를 담을 KEY
	private static final String AUTHORITIES_KEY = "auth";
	
	
	@PostConstruct
    protected void init() {
        // Base64 인코딩된 문자열 대신 직접 바이트 배열로 키를 생성 (512비트 이상 권장)
        this.key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }
	
	// 토큰 생성
    public String createToken(Authentication authentication) throws Exception {
    	
    	String username = authentication.getName();
    	LOGGER.info(username);
    	
    	String authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
    	
    	LOGGER.info(authorities);
    	
        Date now = new Date();
        Date validity = new Date(now.getTime() + EXPIRATION_TIME);
        
        String jwtss = Jwts.builder()
        		.setSubject(username) // 토큰 주체 (사용자 ID)
        		.claim(AUTHORITIES_KEY, authorities) // 권한 정보
                .setIssuedAt(now) // 발행 시간
                .setExpiration(validity) // 만료 시간
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();

        LOGGER.info("만들어 진거여"+jwtss);
        return jwtss;
    }
    
 // 토큰에서 인증 정보 조회 (사용자 ID 및 권한)
    public Authentication getAuthentication(String token) {
        Claims claims = Jwts.parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(token)
            .getBody();

        // 권한 문자열을 GrantedAuthority 객체 리스트로 변환
        String authStr = claims.get(AUTHORITIES_KEY, String.class);
        
        // Spring Security UserDetails를 구현한 객체라고 가정 (사용자 ID만 사용하여 임시 객체 생성)
        UserDetails principal = new User(
            claims.getSubject(), 
            "", // JWT에서는 비밀번호가 필요 없음
            java.util.Arrays.stream(authStr.split(","))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList())
        );

        return new UsernamePasswordAuthenticationToken(principal, token, principal.getAuthorities());
    }
    
 // 토큰 유효성 검증
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (SecurityException | MalformedJwtException e) {
        	LOGGER.info("잘못된 JWT 서명입니다.");
        } catch (ExpiredJwtException e) {
        	LOGGER.info("만료된 JWT 토큰입니다.");
        } catch (UnsupportedJwtException e) {
        	LOGGER.info("지원되지 않는 JWT 토큰입니다.");
        } catch (IllegalArgumentException e) {
        	LOGGER.info("JWT 토큰이 잘못되었습니다.");
        }
        return false;
    }
    
    /**
     * 만료된 토큰에서 사용자 ID(Subject) 추출 (Refresh 로직에 사용)
     */
    public String getUserIdFromExpiredToken(String token) {
        try {
            return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
        } catch (ExpiredJwtException e) {
            return e.getClaims().getSubject(); // ExpiredJwtException 발생해도 Claims 접근 가능
        } catch (Exception e) {
            return null;
        }
    }
    
    
 // Request Header에서 JWT 토큰 정보 추출 (Bearer Type)
    public String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
    

}
