package com.example.demo1211_02;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

public class Post {
    private int id;
    private String title;
    private String writer;
    private String content;
    private int views;
    private boolean notice;
    private LocalDateTime createdAt;

    public Post(){}

    public Post(int id, String title, String writer, String content, int views, boolean notice, LocalDateTime createdAt){
        this.id = id;
        this.title = title;
        this.writer = writer;
        this.content = content;
        this.views = views;
        this.notice = notice;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getWriter() {
        return writer;
    }

    public void setWriter(String writer) {
        this.writer = writer;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public boolean isNotice() {
        return notice;
    }

    public void setNotice(boolean notice) {
        this.notice = notice;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public Date getCreatedDate(){
        return createdAt == null ? null : Timestamp.valueOf(createdAt);
    }
}
