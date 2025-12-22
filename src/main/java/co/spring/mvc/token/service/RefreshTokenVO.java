package co.spring.mvc.token.service;

import java.util.Date;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Data
public class RefreshTokenVO {
	
	private String refreshToken;
    private int memberId; // 사용자의 고유 식별자
    private Date expiryDate; // 만료 날짜
    private Long expirationTime; // 만료 시간

}
