package com.vetta.careers.domain;

import java.util.List;

public class JobPosting {
    private final Long id;
    private final String title;
    private final String location;
    private final String seniority;
    private final List<String> stack;
    private final String summary;

    public JobPosting(Long id, String title, String location, String seniority, List<String> stack, String summary) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.seniority = seniority;
        this.stack = stack;
        this.summary = summary;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public String getSeniority() {
        return seniority;
    }

    public List<String> getStack() {
        return stack;
    }

    public String getSummary() {
        return summary;
    }
}
