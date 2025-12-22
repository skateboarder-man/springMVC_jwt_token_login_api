package co.spring.mvc.role.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import co.spring.mvc.role.service.RoleVO;
import co.spring.mvc.user.service.UserVO;

@Mapper
public interface RoleMapper {

	List<RoleVO> getRoleList() throws Exception;

	List<UserVO> getUserRoleList() throws Exception;

	int insertUserRoles(RoleVO roleVO) throws Exception;

	List<String> getUserRoles(RoleVO roleVO) throws Exception;

	int deleteUserRoles(RoleVO roleVO) throws Exception;

}
