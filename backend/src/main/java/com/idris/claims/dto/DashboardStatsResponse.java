package com.idris.claims.dto;

public class DashboardStatsResponse {

    private long submitted;
    private long underReview;
    private long approved;
    private long rejected;

    public DashboardStatsResponse(
            long submitted,
            long underReview,
            long approved,
            long rejected) {

        this.submitted = submitted;
        this.underReview = underReview;
        this.approved = approved;
        this.rejected = rejected;
    }

    public long getSubmitted() {
        return submitted;
    }

    public long getUnderReview() {
        return underReview;
    }

    public long getApproved() {
        return approved;
    }

    public long getRejected() {
        return rejected;
    }
}