package com.keyin.golfclub.tournament;

import com.keyin.golfclub.tournament.dto.TournamentRequestDto;
import com.keyin.golfclub.tournament.dto.TournamentResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tournament")
public class TournamentController {

    @Autowired
    TournamentService tournamentService;

    @PostMapping("/add")
    public ResponseEntity<TournamentResponseDto> addTournament(
            @RequestBody TournamentRequestDto tournamentRequestDto) {
        Tournament tournament = new Tournament(
                tournamentRequestDto.startDate(),
                tournamentRequestDto.endDate(),
                tournamentRequestDto.location(),
                tournamentRequestDto.entryFee(),
                tournamentRequestDto.cashPrizeAmount()
        );
        Tournament savedTournament = tournamentService.saveTournament(tournament);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(TournamentResponseDto.from(savedTournament));
    }

    @GetMapping("/getAllTournaments")
    public ResponseEntity<List<TournamentResponseDto>> getAllTournaments() {
        List<TournamentResponseDto> tournaments = tournamentService.getAllTournaments().stream()
                .map(TournamentResponseDto::from)
                .toList();
        return ResponseEntity.ok(tournaments);
    }

    @GetMapping("/getTournamentById/{id}")
    public ResponseEntity<TournamentResponseDto> getTournamentById(@PathVariable long id) {
        Optional<Tournament> tournament = tournamentService.getTournamentById(id);
        return tournament.map(value -> ResponseEntity.ok(TournamentResponseDto.from(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{tournamentId}/addMemberToTournament/{memberId}")
    public ResponseEntity<String> addMemberToTournament(@PathVariable Long tournamentId,
                                                        @PathVariable Long memberId) {
        return new ResponseEntity<>(
                tournamentService.addMemberToTournament(tournamentId, memberId),
                HttpStatus.OK
        );
    }

    @GetMapping("/searchByStartDate")
    public ResponseEntity<List<TournamentResponseDto>> searchByStartDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        return ResponseEntity.ok(tournamentService.searchTournamentsByStartDate(startDate).stream()
                .map(TournamentResponseDto::from)
                .toList());
    }

    @GetMapping("/searchByLocation")
    public ResponseEntity<List<TournamentResponseDto>> searchByLocation(
            @RequestParam String location) {
        return ResponseEntity.ok(tournamentService.searchTournamentsByLocation(location).stream()
                .map(TournamentResponseDto::from)
                .toList());
    }
}
