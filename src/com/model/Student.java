package com.model;

public class Student {

    private int id;
    private String name;
    private int javaMarks;
    private int pythonMarks;
    private int dbmsMarks;

    public Student() {
    }

    public Student(int id, String name,
                   int javaMarks,
                   int pythonMarks,
                   int dbmsMarks) {
        this.id = id;
        this.name = name;
        this.javaMarks = javaMarks;
        this.pythonMarks = pythonMarks;
        this.dbmsMarks = dbmsMarks;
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

	public int getJavaMarks() {
		return javaMarks;
	}

	public void setJavaMarks(int javaMarks) {
		this.javaMarks = javaMarks;
	}

	public int getPythonMarks() {
		return pythonMarks;
	}

	public void setPythonMarks(int pythonMarks) {
		this.pythonMarks = pythonMarks;
	}

	public int getDbmsMarks() {
		return dbmsMarks;
	}

	public void setDbmsMarks(int dbmsMarks) {
		this.dbmsMarks = dbmsMarks;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", javaMarks=" + javaMarks + ", pythonMarks=" + pythonMarks
				+ ", dbmsMarks=" + dbmsMarks + "]";
	}

	

    // Getters and Setters
}