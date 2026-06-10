package com.kh.test.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kh.test.exception.DuplicateMemberIdException;
import com.kh.test.member.model.dao.MemberMapper;
import com.kh.test.member.model.dto.MemberDto;
import com.kh.test.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class MemberService {

	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	public void signup(MemberDto member) {
		
		int result = findByMemberId(member.getMemberId());
		
		if(result > 0) {
			throw new DuplicateMemberIdException("아이디 중복");
		}
		
		Member memberEntity = Member.builder()
									.memberId(member.getMemberId())
									.memberPwd(passwordEncoder.encode(member.getMemberPwd()))
									.memberName(member.getMemberName())
									.build();
		//log.info("{}",memberEntity);
		memberMapper.signup(memberEntity);
		
	}
	
	public int findByMemberId(String memberId) {
		
		return memberMapper.findByMemberId(memberId);
	}
	
}
