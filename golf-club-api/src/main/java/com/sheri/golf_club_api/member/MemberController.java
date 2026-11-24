package com.sheri.golf_club_api.member;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return memberService.addMember(member);
    }

    @GetMapping
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @GetMapping("/search/name")
    public List<Member> searchByName(@RequestParam("name") String name) {
        return memberService.searchByName(name);
    }

    @GetMapping("/search/membership-type")
    public List<Member> searchByMembershipType(
            @RequestParam("membershipType") Member.MembershipType membershipType) {
        return memberService.searchByMembershipType(membershipType);
    }

    @GetMapping("/search/phone")
    public List<Member> searchByPhone(@RequestParam("phone") String phone) {
        return memberService.searchByPhone(phone);
    }
}