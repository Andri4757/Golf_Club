package com.keyin.golfclub.tournament.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TournamentRequestDto(LocalDate startDate, LocalDate endDate,
                                   String location, BigDecimal entryFee,
                                   BigDecimal cashPrizeAmount) {
}
