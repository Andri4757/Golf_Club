package com.keyin.golfclub.member;

import com.keyin.golfclub.member.dto.MemberRequestDto;
import com.keyin.golfclub.member.dto.MemberResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/member")
public class MemberController {

    @Autowired
    MemberService memberService;

    @PostMapping("/add")
    public ResponseEntity<MemberResponseDto> addMember(@RequestBody MemberRequestDto memberRequestDto) {
        Member member = new Member(
                memberRequestDto.memberName(),
                memberRequestDto.memberAddress(),
                memberRequestDto.memberEmailAddress(),
                memberRequestDto.memberPhoneNumber(),
                memberRequestDto.membershipStartDate(),
                memberRequestDto.membershipType()
        );
        Member savedMember = memberService.saveMember(member);
        return ResponseEntity.status(HttpStatus.CREATED).body(MemberResponseDto.from(savedMember));
    }

    @GetMapping("/getAllMembers")
    public ResponseEntity<List<MemberResponseDto>> getAllMembers() {
        List<MemberResponseDto> members = memberService.getAllMembers().stream()
                .map(MemberResponseDto::from)
                .toList();
        return ResponseEntity.ok(members);
    }

    @GetMapping("/getMemberById/{id}")
    public ResponseEntity<MemberResponseDto> getMemberById(@PathVariable long id) {
        Optional<Member> member = memberService.getMemberById(id);
        return member.map(value -> ResponseEntity.ok(MemberResponseDto.from(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/searchByName")
    public ResponseEntity<List<MemberResponseDto>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(memberService.searchMembersByName(name).stream()
                .map(MemberResponseDto::from)
                .toList());
    }

    @GetMapping("/searchByMembershipType")
    public ResponseEntity<List<MemberResponseDto>> searchByMembershipType(
            @RequestParam MembershipType membershipType) {
        return ResponseEntity.ok(memberService.searchMembersByMembershipType(membershipType).stream()
                .map(MemberResponseDto::from)
                .toList());
    }

    @GetMapping("/searchByPhoneNumber")
    public ResponseEntity<List<MemberResponseDto>> searchByPhoneNumber(
            @RequestParam String phoneNumber) {
        return ResponseEntity.ok(memberService.searchMembersByPhoneNumber(phoneNumber).stream()
                .map(MemberResponseDto::from)
                .toList());
    }

    @GetMapping("/searchByTournamentStartDate")
    public ResponseEntity<List<MemberResponseDto>> searchByTournamentStartDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        return ResponseEntity.ok(memberService.searchMembersByTournamentStartDate(startDate).stream()
                .map(MemberResponseDto::from)
                .toList());
    }
}
