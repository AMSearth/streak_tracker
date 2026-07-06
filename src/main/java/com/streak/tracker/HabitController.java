package com.streak.tracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HabitController {

    private final HabitRepository habitRepository;

    public HabitController(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    @GetMapping("/")
    public String showHabits(Model model) {
        model.addAttribute("habits", habitRepository.findAll());
        return "index"; 
    }

    // --- NEW CODE BELOW ---

    // This listens for the form submission from the HTML page
    @PostMapping("/add")
    public String addHabit(@RequestParam String habitName) {
        
        // 1. Create a new Java object using the custom constructor we built earlier
        Habit newHabit = new Habit(habitName);
        
        // 2. Use our Repository bridge to permanently save it to the H2 database
        habitRepository.save(newHabit);
        
        // 3. Tell the browser to refresh the main page so the user sees the new habit
        return "redirect:/";
    }
    // This listens for the "Mark Complete" button clicks
    @PostMapping("/complete")
    public String markComplete(@RequestParam Long id) {
        
        // 1. Ask the database to find the habit with this exact ID
        // (.orElseThrow() is a safety net in case a hacker sends a fake ID)
        Habit habit = habitRepository.findById(id).orElseThrow();
        
        // 2. Get the current streak, add 1 to it, and update the object
        habit.setStreakCount(habit.getStreakCount() + 1);
        
        // 3. Save the updated habit back into the database
        habitRepository.save(habit);
        
        // 4. Refresh the page so the user sees the new number
        return "redirect:/";
    }
    // This listens for the Delete button clicks
    @PostMapping("/delete")
    public String deleteHabit(@RequestParam Long id) {
        
        // Tell the database to completely remove the row with this ID
        habitRepository.deleteById(id);
        
        // Refresh the page so the deleted habit disappears from the screen
        return "redirect:/";
    }
}