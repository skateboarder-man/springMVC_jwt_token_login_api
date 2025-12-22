package co.spring.mvc.role.web;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import co.spring.mvc.role.service.RoleService;
import co.spring.mvc.role.service.RoleVO;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/role/*")
public class RoleController {
	
	private final RoleService roleService;
	
	@PostMapping("/getRoleList")
	@ResponseBody
	public Map<String, Object>  getRoleList () throws Exception {
		return roleService.getRoleList();
	}
	
	@PostMapping("/getUserRoleList")
	@ResponseBody
	public Map<String, Object>  getUserRoleList () throws Exception {
		return roleService.getUserRoleList();
	}
	
	@PostMapping("/insertUserRoles")
	@ResponseBody
	public Map<String, Object>  insertUserRoles (@RequestBody RoleVO roleVO) throws Exception {
		return roleService.insertUserRoles(roleVO);
	}
	
	@PostMapping("/getUserRoles")
	@ResponseBody
	public Map<String, Object>  getUserRoles (@RequestBody RoleVO roleVO) throws Exception {
		return roleService.getUserRoles(roleVO);
	}
	
	
	

}
