package co.spring.mvc.role.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import co.spring.mvc.role.service.RoleService;
import co.spring.mvc.role.service.RoleVO;
import co.spring.mvc.user.service.UserVO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl extends EgovAbstractServiceImpl implements RoleService{

	private static final Logger LOGGER = LoggerFactory.getLogger(RoleServiceImpl.class);
	private final RoleMapper roleDAO;
	
	@Override
	public Map<String, Object> getRoleList() throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		
		List <RoleVO> roleList = roleDAO.getRoleList();
		resultMap.put("data", roleList);
		
		return resultMap;
	}

	@Override
	public Map<String, Object> getUserRoleList() throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<UserVO> userRoleList = roleDAO.getUserRoleList();
		resultMap.put("data", userRoleList);
		resultMap.put("totalElements", userRoleList.size());
		return resultMap;
	}


	@Override
	public Map<String, Object> insertUserRoles(RoleVO roleVO) throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		roleDAO.deleteUserRoles(roleVO);
		
		int check = roleDAO.insertUserRoles(roleVO);
		if(check < 0) {
			resultMap.put("msg","권한변경 실패");
			resultMap.put("code","500"); 
		}else {                                                                                                                                                                                                                                                   
			resultMap.put("msg","권한변경 완료되었습니다.");
			resultMap.put("code","200");
		}
		return resultMap;
	}

	@Override
	public Map<String, Object> getUserRoles(RoleVO roleVO) throws Exception {
		LOGGER.info(roleVO.toString());
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<String> userRoles = roleDAO.getUserRoles(roleVO);
		resultMap.put("code","200");
		resultMap.put("data",userRoles);
		return resultMap;
	}

}
