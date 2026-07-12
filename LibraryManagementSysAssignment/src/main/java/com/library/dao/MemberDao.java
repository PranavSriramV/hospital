package com.library.dao;

import com.library.model.Member;

import java.util.List;

public interface MemberDao {

    Member save(Member member);

    Member findById(int id);

    List<Member> findAll();

    Member update(Member member);

    void delete(int id);

}

