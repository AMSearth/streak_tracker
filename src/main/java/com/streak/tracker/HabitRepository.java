package com.streak.tracker; // Make sure this matches your folder structure

import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitRepository extends JpaRepository<Habit, Long> {
}