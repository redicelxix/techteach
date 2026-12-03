package com.techteach.portal.course;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @Column(length = 100)
    private String id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "teacher_name", nullable = false, length = 100)
    private String teacherName;

    @Column(nullable = false, length = 60)
    private String category;

    @Column(nullable = false, length = 30)
    private String level;

    @Column(name = "price_paise", nullable = false)
    private long pricePaise;

    @Column(nullable = false)
    private int lessons;

    @Column(nullable = false)
    private int hours;

    @Column(nullable = false, length = 10)
    private String rating;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private boolean active;

    protected Course() {
    }

    public Course(String id, String title, String teacherName, String category, String level, long pricePaise,
                  int lessons, int hours, String rating, String description, boolean active) {
        this.id = id;
        this.title = title;
        this.teacherName = teacherName;
        this.category = category;
        this.level = level;
        this.pricePaise = pricePaise;
        this.lessons = lessons;
        this.hours = hours;
        this.rating = rating;
        this.description = description;
        this.active = active;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getTeacherName() { return teacherName; }
    public String getCategory() { return category; }
    public String getLevel() { return level; }
    public long getPricePaise() { return pricePaise; }
    public int getLessons() { return lessons; }
    public int getHours() { return hours; }
    public String getRating() { return rating; }
    public String getDescription() { return description; }
    public boolean isActive() { return active; }
}
