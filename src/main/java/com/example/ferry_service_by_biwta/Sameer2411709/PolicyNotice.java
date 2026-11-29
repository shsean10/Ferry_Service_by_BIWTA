package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class PolicyNotice implements Serializable {
    private String noticeId;
    private String title;
    private String category;
    private String description;
    private LocalDate publishDate;

    public PolicyNotice(String noticeId, String title, String category,
                        String description, LocalDate publishDate) {
        this.noticeId = noticeId;
        this.title = title;
        this.category = category;
        this.description = description;
        this.publishDate = publishDate;
    }

    public String getNoticeId() { return noticeId; }
    public void setNoticeId(String noticeId) { this.noticeId = noticeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getPublishDate() { return publishDate; }
    public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }
}