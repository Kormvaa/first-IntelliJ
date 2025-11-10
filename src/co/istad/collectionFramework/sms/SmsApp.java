package co.istad.collectionFramework.sms;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class SmsApp {
    public static void main(String[] args) {
        StudentDatabase studentDb = new StudentDatabase();
        do {
            System.out.println("=========================");
            System.out.println(DisplayUtil.MENU);
            Integer menuNo = InputUtil.getInteger("Enter menu no: ");

            switch (menuNo) {

                case 1 -> {
                    DisplayUtil.print("Student List");
                    Table table = new Table(4, BorderStyle.UNICODE_DOUBLE_BOX);
                    table.addCell("ID");
                    table.addCell("Name");
                    table.addCell("Gender");
                    table.addCell("Score");

                    for (Student student : studentDb.getStudentDesc()) {
                        table.addCell(student.getId().toString());
                        table.addCell(student.getName());
                        table.addCell(student.getGender());
                        table.addCell(student.getScore().toString());
                    }
                    DisplayUtil.print(table.render());
                }

                case 2 -> {
                    DisplayUtil.print("Search student by ID, Name, Gender, Score");
                    System.out.println(DisplayUtil.Choice);
                    int searchOption = InputUtil.getInteger("Choose option: ");

                    switch (searchOption) {

                        // Search by ID
                        case 1 -> {
                            int id = InputUtil.getInteger("Enter ID: ");
                            Student found = studentDb.findById(id);
                            if (found == null) {
                                DisplayUtil.print("Student not found!");
                            } else {
                                DisplayUtil.print("Student Found:");
                                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX);
                                table.addCell("ID");
                                table.addCell("Name");
                                table.addCell("Gender");
                                table.addCell("Score");
                                table.addCell(found.getId().toString());
                                table.addCell(found.getName());
                                table.addCell(found.getGender());
                                table.addCell(found.getScore().toString());
                                DisplayUtil.print(table.render());
                            }
                        }

                        // Search by Name
                        case 2 -> {
                            String name = InputUtil.getText("Enter name: ");
                            var results = studentDb.searchByName(name);

                            if (results.isEmpty()) {
                                DisplayUtil.print("No student found!");
                            } else {
                                DisplayUtil.print("Search Result:");

                                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX);
                                table.addCell("ID");
                                table.addCell("Name");
                                table.addCell("Gender");
                                table.addCell("Score");

                                for (Student s : results) {
                                    table.addCell(String.valueOf(s.getId()));
                                    table.addCell(s.getName());
                                    table.addCell(s.getGender());
                                    table.addCell(String.valueOf(s.getScore()));
                                }

                                System.out.println(table.render());
                            }
                        }


                        // Search by Gender
                        case 3 -> {  // Search by gender
                            System.out.println("1. Male");
                            System.out.println("2. Female");
                            int choice = InputUtil.getInteger("Choose gender: ");

                            String gender;

                            if (choice == 1) {
                                gender = "Male";
                            } else if (choice == 2) {
                                gender = "Female";
                            } else {
                                DisplayUtil.print("Invalid choice!");
                                break;
                            }

                            var results = studentDb.searchByGender(gender);

                            if (results.isEmpty()) {
                                DisplayUtil.print("No student found!");
                            } else {
                                DisplayUtil.print("Search Result:");

                                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX);
                                table.addCell("ID");
                                table.addCell("Name");
                                table.addCell("Gender");
                                table.addCell("Score");

                                for (Student s : results) {
                                    table.addCell(String.valueOf(s.getId()));
                                    table.addCell(s.getName());
                                    table.addCell(s.getGender());
                                    table.addCell(String.valueOf(s.getScore()));
                                }

                                System.out.println(table.render());
                            }
                        }


                        // Search by Score Range
                        case 4 -> {
                            double min = InputUtil.getDouble("Enter min score: ");
                            double max = InputUtil.getDouble("Enter max score: ");

                            List<Student> results = studentDb.searchByScore(min, max);

                            if (results.isEmpty()) {
                                DisplayUtil.print("No student found!");
                            } else {
                                DisplayUtil.print("Search Result");
                                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX);
                                table.addCell("ID");
                                table.addCell("Name");
                                table.addCell("Gender");
                                table.addCell("Score");

                                for (Student s : results) {
                                    table.addCell(s.getId().toString());
                                    table.addCell(s.getName());
                                    table.addCell(s.getGender());
                                    table.addCell(s.getScore().toString());
                                }

                                DisplayUtil.print(table.render());
                            }
                        }

                        default -> DisplayUtil.print("Invalid search option!");
                    }
                }

                case 3 -> {
                    DisplayUtil.print("Add new student: ");
                    String name = InputUtil.getText("Enter name: ");
                    String gender = InputUtil.getText("Enter gender: ");
                    Double score = InputUtil.getDouble("Enter score: ");
                    Student newStudent = new Student(name, gender, score);
                    studentDb.addStudent(newStudent);
                    DisplayUtil.showSuccessMsg("Student added");
                }

                case 4 -> {
                    DisplayUtil.print("Update student by ID: ");
                    int id = InputUtil.getInteger("Enter ID to update: ");
                    Student exist = studentDb.findById(id);

                    if (exist == null) {
                        DisplayUtil.print("Student not found!");
                    } else {
                        String name = InputUtil.getText("Enter new name: ");
                        String gender = InputUtil.getText("Enter new gender: ");
                        double score = InputUtil.getDouble("Enter new score: ");

                        Student updated = new Student(name, gender, score);
                        updated.setId(id);

                        if (studentDb.updateStudent(updated))
                            DisplayUtil.showSuccessMsg("Student updated!");
                    }
                }

                case 5 -> {
                    DisplayUtil.print("Delete student by ID: ");
                    int id = InputUtil.getInteger("Enter ID to delete: ");

                    if (studentDb.deleteStudent(id)) {
                        DisplayUtil.showSuccessMsg("Student deleted!");
                    } else {
                        DisplayUtil.print("Student not found!");
                    }
                }
                case 0 -> System.exit(0);

                default -> throw new IllegalStateException();
            }
        } while (true);
    }
}
