package com.library.service;

import com.library.dao.MemberDao;
import com.library.dao.impl.MemberDaoImpl;
import com.library.enums.MembershipType;
import com.library.model.Member;

import java.util.List;

public class MemberService {

    private final MemberDao memberDao = new MemberDaoImpl();

    public Member save(Member member) {
        return memberDao.save(member);
    }

    public Member findById(int id) {
        return memberDao.findById(id);
    }

    public List<Member> findAll() {
        return memberDao.findAll();
    }

    public void delete(int id) {
        memberDao.delete(id);
    }

    public Member update(Member member, String name, String email, String membershipType) {
        member.setName(name);
        member.setEmail(email);
        member.setMembershipType(MembershipType.valueOf(membershipType));
        return memberDao.update(member);
    }

}
