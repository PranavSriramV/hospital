package com.library.controller;

import com.library.model.Member;
import com.library.service.MemberService;

import java.util.List;

public class MemberController {

    private final MemberService memberService = new MemberService();

    public Member save(Member member) {
        return memberService.save(member);
    }

    public Member findById(int id) {
        return memberService.findById(id);
    }

    public List<Member> findAll() {
        return memberService.findAll();
    }

    public void delete(int id) {
        memberService.delete(id);
    }

    public Member update(Member member, String name, String email, String membershipType) {
        return memberService.update(member, name, email, membershipType);
    }

}