package com.dao;

import java.sql.*;
import com.db.DBConnection;
import com.model.Student;

public class StudentDAO {

    // 🔐 LOGIN METHOD INSIDE DAO
    public boolean login(String username, String password) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // =========================
    // STUDENT METHODS BELOW
    // =========================

    public void addStudent(Student s) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO student VALUES (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getJavaMarks());
            ps.setInt(4, s.getPythonMarks());
            ps.setInt(5, s.getDbmsMarks());

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAllStudents() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM student";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nID\tName\tJava\tPython\tDBMS");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getInt("java_marks") + "\t" +
                    rs.getInt("python_marks") + "\t" +
                    rs.getInt("dbms_marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n--- STUDENT DETAILS ---");
                System.out.println("ID   : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Java : " + rs.getInt("java_marks"));
                System.out.println("Python : " + rs.getInt("python_marks"));
                System.out.println("DBMS : " + rs.getInt("dbms_marks"));

            } else {
                System.out.println("Student Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(int id, int jm, int pm, int dm) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE student SET java_marks=?, python_marks=?, dbms_marks=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, jm);
            ps.setInt(2, pm);
            ps.setInt(3, dm);
            ps.setInt(4, id);

            ps.executeUpdate();

            System.out.println("Student Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void generateResult(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int total =
                        rs.getInt("java_marks") +
                        rs.getInt("python_marks") +
                        rs.getInt("dbms_marks");

                double per = total / 3.0;

                String grade;

                if (per >= 80) grade = "A";
                else if (per >= 60) grade = "B";
                else if (per >= 40) grade = "C";
                else grade = "F";

                System.out.println("\n===== RESULT CARD =====");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Total: " + total);
                System.out.println("Percentage: " + per);
                System.out.println("Grade: " + grade);

            } else {
                System.out.println("Student Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}