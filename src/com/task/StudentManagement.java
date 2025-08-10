
package com.task;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Student> students = new ArrayList<>();
		boolean running = true;

		while (running) {
			System.out.println("\n--- Student Record Management System ---");
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
			System.out.println("3. Update Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				// Add
				System.out.print("Enter ID: ");
				int id = sc.nextInt();
				sc.nextLine(); // clear newline
				System.out.print("Enter Name: ");
				String name = sc.nextLine();
				System.out.print("Enter Marks: ");
				double marks = sc.nextDouble();
				students.add(new Student(id, name, marks));
				System.out.println("Student added successfully!");
				break;

			case 2:
				// View
				if (students.isEmpty()) {
					System.out.println("No students found.");
				} else {
					System.out.println("\nStudent Records:");
					for (Student s : students) {
						System.out.println(s);
					}
				}
				break;

			case 3:
				// Update
				System.out.print("Enter Student ID to update: ");
				int updateId = sc.nextInt();
				boolean found = false;
				for (Student s : students) {
					if (s.getId() == updateId) {
						sc.nextLine(); // clear newline
						System.out.print("Enter New Name: ");
						s.setName(sc.nextLine());
						System.out.print("Enter New Marks: ");
						s.setMarks(sc.nextDouble());
						System.out.println("Student updated successfully!");
						found = true;
						break;
					}
				}
				if (!found) {
					System.out.println("Student not found.");
				}
				break;

			case 4:
				// Delete
				System.out.print("Enter Student ID to delete: ");
				int deleteId = sc.nextInt();
				Student toRemove = null;
				for (Student s : students) {
					if (s.getId() == deleteId) {
						toRemove = s;
						break;
					}
				}
				if (toRemove != null) {
					students.remove(toRemove);
					System.out.println("Student deleted successfully!");
				} else {
					System.out.println("Student not found.");
				}
				break;

			case 5:
				running = false;
				System.out.println("Exiting program. Goodbye!");
				break;

			default:
				System.out.println("Invalid choice. Try again.");
			}
		}

		sc.close();
	}
}
