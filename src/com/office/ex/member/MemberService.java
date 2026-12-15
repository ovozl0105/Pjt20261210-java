package com.office.ex.member;

public class MemberService {

	public int signup(MemberDto memberDto, MemberDao memberDao) {
		
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
		
	}

	public int signIn(MemberDto memberDto2, MemberDao memberDao) {
		
		int result = memberDao.searchMemberByMemIdAndMemPw(memberDto2);
		
		return result;
		
	}
	
	public int modify(MemberDto memberDto4, MemberDao memberDao) {
		
		int result = memberDao.modiMemberByMemPwandMemMailandMemPhone(memberDto4);
		
		return result;
		
	}

}