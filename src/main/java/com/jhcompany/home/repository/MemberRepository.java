package com.jhcompany.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jhcompany.home.entity.Member;

public interface MemberRepository extends JpaRepository <Member, Long> {

}
