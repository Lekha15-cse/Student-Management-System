package com.studentmanagement.model;

public class Course {
    private String code;
    private String name;

    public Course() {}

    public Course(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() { return code; }
    public String getName() { return name; }

    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Course) {
            return code != null && code.equalsIgnoreCase(((Course) obj).code);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return code == null ? 0 : code.toLowerCase().hashCode();
    }
}
