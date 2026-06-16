package oop_p;

public class Student extends Person {

    private String major;
    private Course course;

    public Student(String id, String name, String major, Course course) {
        super(id, name);
        this.major = major;
        this.course = course;
    }

    public String getMajor() {
        return major;
    }

    public Course getCourse() {
        return course;
    }

    public String toFileRecord() {
        return getId() + "|"
                + getName() + "|"
                + major + "|"
                + course.getCourseName() + "|"
                + course.getCreditHours();
    }

    @Override
    public String getInfo() {
        return String.format(
                "ID: %-12s  Name: %-20s  Major: %-20s  Course: %-18s  Credits: %d",
                getId(), getName(), major,
                course.getCourseName(), course.getCreditHours()
        );
    }
}