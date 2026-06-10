package com.kh.test.member.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.test.member.model.vo.Member;

@Mapper
public interface MemberMapper {
	
	@Insert("INSERT INTO TEST_MEMBER VALUES( SEQ_MNO.NEXTVAL, #{memberId}, #{memberPwd}, #{memberName}, SYSDATE, 'Y')")
	void signup(Member member);

	@Select("SELECT COUNT(*) FROM TEST_MEMBER WHERE MEMBER_ID = #{memberId}")
	int findByMemberId(String memberId);
}
