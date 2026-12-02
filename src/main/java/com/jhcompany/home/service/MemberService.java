package com.jhcompany.home.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jhcompany.home.entity.Member;
import com.jhcompany.home.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

	private final MemberRepository memberRepository;
	
	//모든 회원 리스트 출력
	public List<Member> getList() {
		return memberRepository.findAll();
	}
	
	//id를 통해 회원 조회 -> 해당 회원이 없을 시 null 반환
	public Member getMember(Long id) {
		return memberRepository.findById(id).orElse(null); 	
	}
	
	public Member create(Member member) {
		return memberRepository.save(member);
	}
	
	//회원정보 수정
	public Member update(Long id, Member member) {
		Member oldMember = memberRepository.findById(id).orElse(null);
		if(oldMember == null) {
			return null;
		}
		oldMember.setName(member.getName());
		oldMember.setAge(member.getAge());
		oldMember.setEmail(member.getEmail());
		
		return memberRepository.save(oldMember);
	}
	
	//회원정보 삭제
	public void delete(Long id) {
		memberRepository.deleteById(id);
	}
}
