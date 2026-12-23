
interface Registerable {
    void register();
}

interface Assessable {
    void conductExam();
}

interface PrerequisiteCheckable {
    boolean checkPrerequisite();
}

abstract class Course {
    String name;

    Course(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Course: " + name);
    }
}

class RegularCourse extends Course implements Registerable, Assessable {
    RegularCourse(String name) {
        super(name);
    }

    public void register() {
        System.out.println(name + " registered");
    }

    public void conductExam() {
        System.out.println(name + " exam conducted");
    }
}

class LabCourse extends Course implements Registerable, Assessable {
    LabCourse(String name) {
        super(name);
    }

    public void register() {
        System.out.println(name + " registered");
    }

    public void conductExam() {
        System.out.println(name + " practical exam conducted");
    }
}

class ResearchCourse extends Course implements PrerequisiteCheckable {
    ResearchCourse(String name) {
        super(name);
    }

    public boolean checkPrerequisite() {
        System.out.println("Research prerequisite checked");
        return true;
    }
}

// Sealed hierarchy
sealed abstract class SealedCourse
        permits TheoryCourse, LabTheoryCourse {
    abstract void details();
}

final class TheoryCourse extends SealedCourse {
    void details() {
        System.out.println("Theory Course");
    }
}

final class LabTheoryCourse extends SealedCourse {
    void details() {
        System.out.println("Lab and Theory Course");
    }
}

public class CourseRegistration {
    public static void main(String[] args) {
        RegularCourse regular = new RegularCourse("Java");
        regular.display();
        regular.register();
        regular.conductExam();

        LabCourse lab = new LabCourse("Computer Networks");
        lab.register();
        lab.conductExam();

        ResearchCourse research = new ResearchCourse("AI Research");
        research.display();
        System.out.println(research.checkPrerequisite());

        SealedCourse c1 = new TheoryCourse();
        SealedCourse c2 = new LabTheoryCourse();

        c1.details();
        c2.details();
    }
}
