package com.offce.ex.memo.member;

import java.util.HashMap;

public class MemberDao {
	HashMap<String, MemberDto> members = new HashMap<String, MemberDto>();

	public int insertNewMember(MemberDto memberDto) {

		members.put(memberDto.getMemId(), memberDto);
		return 1;

	}

	public int selectMember(String memId, String memPw) {
		MemberDto memberDto = members.get(memId);
		if (memberDto != null && memberDto.getMemPw().equals(memPw)) {
			return 1;

		}
		return -1;
	}

	public int updateMember(String memId, String memPw, String memMail, String memPhone) {
		MemberDto memberDto = members.get(memId);

		if (memberDto != null) {
			memberDto.setMemPw(memPw);
			memberDto.setMemMail(memMail);
			memberDto.setMemPhone(memPhone);
			return 1;

		}
		return -1;
	}

	public int deleteMember(String memId) {
		MemberDto memberDto = members.remove(memId);

		if (memberDto != null) {

		return 1;

		}
		return -1;
	}
}
