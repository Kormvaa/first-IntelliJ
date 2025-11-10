package co.istad.collectionFramework.sms;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

public class DisplayUtil {
    public final static String MENU ="""
            Student Management System
            1. List Students
            2. Search student by (ID, Name, Gender, Score)
            3. Add new Student
            4. Update Student by ID
            5. Delete Student by ID
            0. Exit application
            """;
    public static void showSuccessMsg(String prefix){
        System.out.println(prefix +" successfully");
    }
    public static void print(String text){
        System.out.println(text);
    }

    public final static String Choice = """
            1. By ID
            2. By Name
            3. By Gender
            4. By Score Range
            """;

}
