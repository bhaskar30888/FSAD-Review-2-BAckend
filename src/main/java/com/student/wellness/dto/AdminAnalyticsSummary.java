package com.student.wellness.dto;

public class AdminAnalyticsSummary {

    private long totalUsers;
    private long totalResources;
    private long totalPrograms;
    private long activeGoalsCount;
    private long totalJournalEntries;

    public AdminAnalyticsSummary() {
    }

    public AdminAnalyticsSummary(long totalUsers, long totalResources, long totalPrograms, long activeGoalsCount, long totalJournalEntries) {
        this.totalUsers = totalUsers;
        this.totalResources = totalResources;
        this.totalPrograms = totalPrograms;
        this.activeGoalsCount = activeGoalsCount;
        this.totalJournalEntries = totalJournalEntries;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalResources() {
        return totalResources;
    }

    public void setTotalResources(long totalResources) {
        this.totalResources = totalResources;
    }

    public long getTotalPrograms() {
        return totalPrograms;
    }

    public void setTotalPrograms(long totalPrograms) {
        this.totalPrograms = totalPrograms;
    }

    public long getActiveGoalsCount() {
        return activeGoalsCount;
    }

    public void setActiveGoalsCount(long activeGoalsCount) {
        this.activeGoalsCount = activeGoalsCount;
    }

    public long getTotalJournalEntries() {
        return totalJournalEntries;
    }

    public void setTotalJournalEntries(long totalJournalEntries) {
        this.totalJournalEntries = totalJournalEntries;
    }
}

