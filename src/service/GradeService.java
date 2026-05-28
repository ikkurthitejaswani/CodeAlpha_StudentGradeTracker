package service;

import model.Student;
import java.util.List;

public class GradeService {

    public double calculateAverage(List<Student> students) {
        if (students == null || students.isEmpty()) return 0.0;
        
        double total = 0;
        for (Student s : students) {
            total += s.getScore();
        }
        return total / students.size();
    }

    public Student findHighest(List<Student> students) {
        if (students == null || students.isEmpty()) return null;
        
        Student highest = students.get(0);
        for (Student s : students) {
            if (s.getScore() > highest.getScore()) {
                highest = s;
            }
        }
        return highest;
    }

    public Student findLowest(List<Student> students) {
        if (students == null || students.isEmpty()) return null;
        
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.getScore() < lowest.getScore()) {
                lowest = s;
            }
        }
        return lowest;
    }
}
