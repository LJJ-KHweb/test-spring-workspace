package com.kh.test.member.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Member {
	private Long memberNo;
	private String memberId;
	private String memberPwd;
	private String memberName;
	private Date createDate;
	private String status;
	
}
