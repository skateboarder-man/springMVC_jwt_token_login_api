package co.spring.mvc.role.service;

import java.util.Map;

public interface RoleService {
	
	Map<String, Object> getRoleList() throws Exception;

	Map<String, Object> getUserRoleList() throws Exception;

	Map<String, Object> insertUserRoles(RoleVO roleVO) throws Exception;

	Map<String, Object> getUserRoles(RoleVO roleVO) throws Exception;

}
