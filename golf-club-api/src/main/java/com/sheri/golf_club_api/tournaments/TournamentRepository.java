package com.sheri.golf_club_api.tournaments;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {
	List<Tournament> findByStartDate(LocalDate startDate);

	List<Tournament> findByLocationContainingIgnoreCase(String location);
}