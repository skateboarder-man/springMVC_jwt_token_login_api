package co.spring.mvc.token.service;

import java.util.Optional;

public interface RefreshTokenService {
	
	RefreshTokenVO createRefreshToken(String userId) throws Exception;
	
	Optional<RefreshTokenVO> findByToken(String token) throws Exception;

	int deleteByToken(String token) throws Exception;

	int deleteByTokenToUser(int memberId) throws Exception;

}
