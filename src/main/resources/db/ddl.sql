-- egove_test.DEPARTMENT definition

CREATE TABLE `DEPARTMENT` (
  `department_id` int NOT NULL AUTO_INCREMENT COMMENT '부서 고유 번호',
  `department_name` varchar(100) COLLATE utf8mb4_general_ci NOT NULL COMMENT '부서명',
  PRIMARY KEY (`department_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='회사의 부서 정보를 담는 테이블';

-- egove_test.IDS definition

CREATE TABLE `IDS` (
  `TABLE_NAME` varchar(16) COLLATE utf8mb4_general_ci NOT NULL,
  `NEXT_ID` decimal(30,0) NOT NULL,
  PRIMARY KEY (`TABLE_NAME`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- egove_test.`MEMBER` definition

CREATE TABLE `MEMBER` (
  `member_id` int NOT NULL AUTO_INCREMENT COMMENT '회원 고유 번호',
  `user_id` varchar(50) COLLATE utf8mb4_general_ci NOT NULL COMMENT '회원 아이디',
  `password` varchar(100) COLLATE utf8mb4_general_ci NOT NULL COMMENT '회원 비밀번호',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '회원 이름',
  `email` varchar(100) COLLATE utf8mb4_general_ci NOT NULL COMMENT '회원 이메일 주소',
  `phone_number` varchar(20) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '회원 핸드폰 번호',
  `department_id` int DEFAULT NULL COMMENT '소속 부서 번호',
  `is_deleted` char(1) COLLATE utf8mb4_general_ci DEFAULT 'N' COMMENT '삭제 여부',
  `created_at` timestamp NULL DEFAULT NULL COMMENT '가입일',
  `updated_at` timestamp NULL DEFAULT NULL COMMENT '정보 수정일',
  `user_grade` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '사용자 권한',
  `fail_cnt` int DEFAULT '0' COMMENT '로그인실패횟수',
  `lock_user` char(1) COLLATE utf8mb4_general_ci DEFAULT 'N' COMMENT '사용자 락',
  PRIMARY KEY (`member_id`),
  UNIQUE KEY `user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='회원 정보를 관리하는 테이블';

-- egove_test.MENU definition

CREATE TABLE `MENU` (
  `menu_id` int NOT NULL AUTO_INCREMENT COMMENT '메뉴 고유 ID',
  `menu_name` varchar(100) COLLATE utf8mb4_general_ci NOT NULL COMMENT '메뉴 표시 이름',
  `menu_url` varchar(255) COLLATE utf8mb4_general_ci NOT NULL COMMENT '메뉴 접근 URL 패턴 (예: /admin/**, /mypage)',
  `parent_id` int DEFAULT NULL COMMENT '부모 메뉴 ID (최상위는 NULL)',
  `display_order` int NOT NULL DEFAULT '0' COMMENT '메뉴 표시 순서',
  `is_enabled` tinyint(1) NOT NULL DEFAULT '1' COMMENT '메뉴 활성화 여부',
  PRIMARY KEY (`menu_id`),
  UNIQUE KEY `menu_url` (`menu_url`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- egove_test.MENU_ROLE definition

CREATE TABLE `MENU_ROLE` (
  `menu_id` int NOT NULL COMMENT '메뉴 ID (MENU 테이블 참조)',
  `author_id` int NOT NULL COMMENT '권한 ID (ROLE 테이블 참조)',
  PRIMARY KEY (`menu_id`,`author_id`),
  KEY `author_id` (`author_id`),
  CONSTRAINT `MENU_ROLE_ibfk_1` FOREIGN KEY (`menu_id`) REFERENCES `MENU` (`menu_id`) ON DELETE CASCADE,
  CONSTRAINT `MENU_ROLE_ibfk_2` FOREIGN KEY (`author_id`) REFERENCES `TNAUTHORINFO` (`author_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- egove_test.REFRESH_TOKENS definition

CREATE TABLE `REFRESH_TOKENS` (
  `member_id` int NOT NULL COMMENT '회원 고유 번호',
  `refresh_token` varchar(255) COLLATE utf8mb4_general_ci NOT NULL COMMENT 'Refresh Token 고유 값',
  `expiry_date` datetime NOT NULL COMMENT '토큰 만료 일시',
  PRIMARY KEY (`refresh_token`),
  KEY `REFRESH_TOKENS_MEMBER_FK` (`member_id`),
  CONSTRAINT `REFRESH_TOKENS_MEMBER_FK` FOREIGN KEY (`member_id`) REFERENCES `MEMBER` (`member_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='JWT Refresh Token 관리 테이블';

-- egove_test.SAMPLE definition

CREATE TABLE `SAMPLE` (
  `ID` varchar(16) COLLATE utf8mb4_general_ci NOT NULL,
  `NAME` varchar(50) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `DESCRIPTION` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `USE_YN` char(1) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `REG_USER` varchar(10) COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- egove_test.TNAUTHORINFO definition

CREATE TABLE `TNAUTHORINFO` (
  `author_id` int NOT NULL AUTO_INCREMENT COMMENT '권한코드',
  `author_nm` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '권한명',
  `author_dc` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '권한설명',
  `author_creat_de` timestamp NOT NULL COMMENT '권한생성일',
  PRIMARY KEY (`author_id`),
  UNIQUE KEY `TNAUTHORINFO_PK` (`author_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='권한정보';

-- egove_test.USER_ROLE definition

CREATE TABLE `USER_ROLE` (
  `member_id` int NOT NULL,
  `author_id` int NOT NULL,
  PRIMARY KEY (`member_id`,`author_id`),
  KEY `author_id` (`author_id`),
  CONSTRAINT `USER_ROLE_ibfk_1` FOREIGN KEY (`member_id`) REFERENCES `MEMBER` (`member_id`) ON DELETE CASCADE,
  CONSTRAINT `USER_ROLE_ibfk_2` FOREIGN KEY (`author_id`) REFERENCES `TNAUTHORINFO` (`author_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;