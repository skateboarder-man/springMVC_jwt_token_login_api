package co.spring.mvc.role.service;


import java.sql.Timestamp;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Data
public class RoleVO {
	
	private int authorId;
	private String authorNm;
	private String authorDc;
	private Timestamp authorCreatDt;
	private int userId;
	private int memberId;
	private String roles[];

}
