package com.test;

import java.util.Scanner;

import com.dao.StudentDAO;
import com.model.Student;

public class Tester {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
      
        System.out.print("Username: ");
        String user = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();
       
        if (!dao.login(user, pass)) {
            System.out.println("Invalid Login");
            return;
        }
        
        
        while (true) {

            System.out.println("\n===== STUDENT RESULT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Generate Result");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Java: ");
                    int jm = sc.nextInt();

                    System.out.print("Python: ");
                    int pm = sc.nextInt();

                    System.out.print("DBMS: ");
                    int dm = sc.nextInt();

                    dao.addStudent(new Student(id, name, jm, pm, dm));
                    break;

                case 2:
                    dao.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    dao.searchStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();

                    System.out.print("Java: ");
                    int uj = sc.nextInt();

                    System.out.print("Python: ");
                    int up = sc.nextInt();

                    System.out.print("DBMS: ");
                    int ud = sc.nextInt();

                    dao.updateStudent(uid, uj, up, ud);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    dao.deleteStudent(sc.nextInt());
                    break;

                case 6:
                    System.out.print("Enter ID: ");
                    dao.generateResult(sc.nextInt());
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}