package co.spring.mvc.token.service.impl;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import co.spring.mvc.token.service.RefreshTokenVO;


@Mapper
public interface RefreshTokenMapper {

	RefreshTokenVO findByToken(String token) throws Exception;

	int insertRefreshToken(RefreshTokenVO refreshTokenVO) throws Exception;

	int deleteByToken(String token) throws Exception;

	int deleteByTokenToUser(int memberId) throws Exception;

}
