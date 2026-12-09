package com.badmaganth.planner.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class StudyCoachService {
    // A predictable offline coach so the app works without an API key.
    public String createPlan(String subject, int hours, int days) {
        int safeHours = Math.max(1, Math.min(hours, 12));
        int safeDays = Math.max(1, Math.min(days, 30));
        int total = safeHours * safeDays;
        return "Your " + subject + " plan (" + total + " focused hours):\n"
            + "Day 1: Review the fundamentals and write short notes.\n"
            + "Daily: Spend " + safeHours + " hour(s) studying; use 40-minute focus blocks with 10-minute breaks.\n"
            + "Practice: Reserve half your time for coding exercises and dry runs.\n"
            + "Final day: Revise weak areas and complete a timed mini-test.";
    }
}
