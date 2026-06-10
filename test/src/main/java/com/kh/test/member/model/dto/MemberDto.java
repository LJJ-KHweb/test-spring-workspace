package com.kh.test.member.model.dto;

import java.sql.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberDto {
	private Long memberNo;
	@Pattern(regexp = "^[a-zA-Z0-9]*$", message="아이디 값은 영어. 숫자만 사용가능합니다.")
	@Size(min =4, max = 20, message="아이디는 4글자 이상 20글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="아이디 값은 비어있을 수 없습니다.")
	private String memberId;
	@Pattern(regexp = "^[a-zA-Z0-9!@]*$", message="	 값은 영어. 숫자, !,@만 사용가능합니다.")
	@Size(min =4, max = 20, message="비밀번호는 4글자 이상 20글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="비밀전호 값은 비어있을 수 없습니다.")
	private String memberPwd;
	@Pattern(regexp = "^[가-힣]*$", message="	이름은 한글만 가능합니다.")
	@Size(min =2, max = 20, message="이름은 2글자 이상 20글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="이름은 비어있을 수 없습니다.")
	private String memberName;
	private Date createDate;
	private String status;
}
