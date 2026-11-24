package com.sheri.golf_club_api.member;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
	List<Member> findByMemberNameContainingIgnoreCase(String name);

	List<Member> findByMembershipType(Member.MembershipType membershipType);

	List<Member> findByMemberPhone(String phone);
}