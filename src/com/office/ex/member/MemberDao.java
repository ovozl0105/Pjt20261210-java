package com.office.ex.member;

import java.util.ArrayList;
import java.util.List;

public class MemberDao {

	List<MemberDto> members = new ArrayList<MemberDto>();
	
	public int insertNewMember(MemberDto memberDto) {
		
		members.add(memberDto);
		
		for (int i = 0; i < members.size(); i++) {
			if (members.get(i).getMemId().equals(memberDto.getMemId())) {
				return 1;	// 성공
			}
		}
		
		return 0;			// 실패
		
	}

	public int searchMemberByMemIdAndMemPw(MemberDto memberDto2) {
		
		for(int i = 0; i < members.size(); i++) {
			
			if (
				members.get(i).getMemId().equals(memberDto2.getMemId()) 
				&&
				members.get(i).getMemPw().equals(memberDto2.getMemPw())
				) {
				return 1;
			}
			
		}
		
		return 0;
		
	}

}