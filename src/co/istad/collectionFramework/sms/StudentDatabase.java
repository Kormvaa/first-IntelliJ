package co.istad.collectionFramework.sms;

import java.util.ArrayList;
import java.util.List;

public class StudentDatabase {

    private List<Student> students;
    public StudentDatabase(){
        students = new ArrayList<>();
        Student student1 = new Student();
        student1.setId(1);
        student1.setName("Chhay Davin");
        student1.setGender("Male");
        student1.setScore(99.9);
        Student student2 = new Student();
        student2.setId(2);
        student2.setName("Arthur Davin");
        student2.setGender("Male");
        student2.setScore(99.3);
        Student student3 = new Student();
        student3.setId(3);
        student3.setName("Arthur Leyvin");
        student3.setGender("Female");
        student3.setScore(99.5);
        students.add(student1);
        students.add(student2);
        students.add(student3);
    }
    public List<Student> getStudents(){
        return students;
    }
    public List<Student> getStudentDesc(){
        return students.reversed();
    }
    public Integer autoId(){
        int maxId = 0;
        for (Student s : students) {
            if (s.getId() > maxId) {
                maxId = s.getId();
            }
        }
        return maxId + 1;
    }
    public void addStudent(Student student){
        student.setId(autoId());
        students.add(student);
    }
    public Student findById(int id){
        for(Student s:students){
            if(s.getId()==id) return s;
        }
        return null;
    }
    public boolean updateStudent(Student updateStudent){
        Student exist = findById(updateStudent.getId());
        if (exist == null) return false;
        exist.setName(updateStudent.getName());
        exist.setGender(updateStudent.getGender());
        exist.setScore(updateStudent.getScore());
        return true;
    }
    public boolean deleteStudent(int id){
        Student exist = findById(id);
        if (exist == null) return false;
        students.remove(exist);
        return true;
    }
    public List<Student> searchByScore(double min,double max){
        List<Student> result = new ArrayList<>();
        for(Student s:students){
            if(s.getScore()>=min&&s.getScore()<=max){
                result.add(s);
            }
        }
        return result;
    }
    public List<Student> searchByName(String keyword) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }
    public List<Student> searchByGender(String gender) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }
        return result;
    }

}
