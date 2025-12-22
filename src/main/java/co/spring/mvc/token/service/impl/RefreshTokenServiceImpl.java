package co.spring.mvc.token.service.impl;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import co.spring.mvc.token.service.RefreshTokenService;
import co.spring.mvc.token.service.RefreshTokenVO;
import co.spring.mvc.user.service.UserVO;
import co.spring.mvc.user.service.impl.UserMapper;
import lombok.RequiredArgsConstructor;
 
@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl extends EgovAbstractServiceImpl implements RefreshTokenService {
	private static final Logger LOGGER = LoggerFactory.getLogger(RefreshTokenServiceImpl.class);
	
	private final long RT_EXPIRATION_TIME = 1000L * 60 * 60 * 24 * 7; // 7일
	private final RefreshTokenMapper RefreshTokenDAO;
	private final UserMapper UserDAO;
	
	
	@Override
	public RefreshTokenVO createRefreshToken(String userId) throws Exception {
		//LOGGER.info("RefreshTokenServiceImpl 시작");
		String token = UUID.randomUUID().toString(); // 고유한 토큰 값 생성
		Date expiryDate = new Date(System.currentTimeMillis() + RT_EXPIRATION_TIME);
		// 사용자 ID 에서 사용자 member_id를 조회하기 위함.
		//LOGGER.info("tokentokentokentokentokentoken : " + token);
		UserVO userVo = UserDAO.findByUser(userId);
		
		RefreshTokenVO refreshTokenVO = new RefreshTokenVO();
		refreshTokenVO.setRefreshToken(token);
		refreshTokenVO.setMemberId(userVo.getMemberId());
        refreshTokenVO.setExpiryDate(expiryDate);
        refreshTokenVO.setExpirationTime(RT_EXPIRATION_TIME);
		
        RefreshTokenDAO.insertRefreshToken(refreshTokenVO);
        
		
		return refreshTokenVO;
	}
	@Override
	public Optional<RefreshTokenVO> findByToken(String token) throws Exception {
		// TODO Auto-generated method stub
		return Optional.ofNullable(RefreshTokenDAO.findByToken(token));
	}
	@Override
	public int deleteByToken(String token) throws Exception {
		// TODO Auto-generated method stub
		return RefreshTokenDAO.deleteByToken(token);
	}
	@Override
	public int deleteByTokenToUser(int memberId) throws Exception {
		
		return RefreshTokenDAO.deleteByTokenToUser(memberId);
	}
	
	

}
