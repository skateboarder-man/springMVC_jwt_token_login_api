package co.spring.mvc.security.handler;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import com.fasterxml.jackson.databind.ObjectMapper;

import co.spring.mvc.user.service.impl.UserMapper;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthenticationFailureHandler implements AuthenticationFailureHandler {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(JwtAuthenticationFailureHandler.class);
	private final UserMapper userDAO;
	private final ObjectMapper objectMapper = new ObjectMapper();

	@Override
	public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException exception) throws IOException, ServletException {
		
		LOGGER.info("로그인 실패했어 나오는거지?");
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		
		
		String errorMessage = "로그인에 실패하였습니다. 아이디와 비밀번호를 다시 확인해주세요."; 
		String exceptionMessage = exception.getMessage();
		
		//사용자 가져오는지 확인하자.
		String username = (String) request.getAttribute("username");
		
		LOGGER.info(exceptionMessage);
		
		
		if (exception.getMessage().contains("Bad credentials")) {
			
			// 사용자 조회 한다.
			boolean userExists = userDAO.checkUserExists(username);
			
			if (userExists) {
				// 사용자 있으면 비밀번호 오류 횟수 등록
				try {
					userDAO.incrementFailureCount(username); // 비밀번호 잘못입력시 fail_cnt 증가
					int failCount = userDAO.getFailureCount(username); // 
					
					if(failCount >= 5) {
						// 계정 락 등록
						userDAO.lockUserAccount(username);
						errorMessage = "비밀번호 5회 오류로 계정이 잠금 처리되었습니다. 관리자에게 문의하세요.";
					}else {
						errorMessage += " (실패 횟수: " + failCount + "회)";
					}
					
					
				}catch(Exception dbException) {
					LOGGER.debug("비밀번호 실패껀수 등록 실패");
				}
			}else {
				LOGGER.info("없는 사용자 로그인");
			}
			
       } else if (exception.getMessage().contains("User is disabled")) {
    	   LOGGER.info("삭제되거나 탈퇴한 회원");
       } else if (exception.getMessage().contains("User account is locked")) {
    	   errorMessage = "비밀번호 5회 오류로 계정이 잠금 처리되었습니다. 관리자에게 문의하세요.";
       } else {
    	   errorMessage = "로그인 처리 중 알 수 없는 오류가 발생했습니다.";
       }
	
		Map<String, Object> data = new HashMap<>();
        data.put("success", false);
        data.put("status", HttpServletResponse.SC_UNAUTHORIZED);
        data.put("message", errorMessage);
        data.put("exceptionMessage", exceptionMessage);
		
		 response.getWriter().write(objectMapper.writeValueAsString(data));
         response.getWriter().flush();
	}

}
