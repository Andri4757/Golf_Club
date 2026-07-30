package com.keyin.golfclub.member.dto;

import com.keyin.golfclub.member.MembershipType;

import java.time.LocalDate;

public record MemberRequestDto(String memberName, String memberAddress,
                               String memberEmailAddress, String memberPhoneNumber,
                               LocalDate membershipStartDate,
                               MembershipType membershipType) {
}
