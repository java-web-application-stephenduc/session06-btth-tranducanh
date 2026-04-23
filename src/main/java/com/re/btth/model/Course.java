package com.re.btth.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

public class Course {
    private int id;
    private String code;
    private String name;
    private String level;
    private long tuitionFee;
    private String instructor;
    private String duration;
    private String description;
    private boolean full;
    private int studentCount;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;
    private boolean archived;

    public Course(int id,
            String code,
            String name,
            String level,
            long tuitionFee,
            String instructor,
            String duration,
            String description,
            boolean full,
            int studentCount,
            LocalDate startDate,
            boolean archived) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.level = level;
        this.tuitionFee = tuitionFee;
        this.instructor = instructor;
        this.duration = duration;
        this.description = description;
        this.full = full;
        this.studentCount = studentCount;
        this.startDate = startDate;
        this.archived = archived;
    }

    public Course() {
    }

    public boolean isArchived() {
        return archived;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public boolean isFull() {
        return full;
    }

    public void setFull(boolean full) {
        this.full = full;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(long tuitionFee) {
        this.tuitionFee = tuitionFee;
    }
}
