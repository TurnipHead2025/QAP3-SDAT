package com.sheri.golf_club_api.member;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;



@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member addMember(Member member) {
        return memberRepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Optional<Member> getMemberById(Long id) {
        return memberRepository.findById(id);
    }

    public List<Member> searchByName(String name) {
        return memberRepository.findByMemberNameContainingIgnoreCase(name);
    }

    public List<Member> searchByMembershipType(Member.MembershipType membershipType) {
        return memberRepository.findByMembershipType(membershipType);
    }

    public List<Member> searchByPhone(String phone) {
        return memberRepository.findByMemberPhone(phone);
    }
}
