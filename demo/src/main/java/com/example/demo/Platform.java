package com.example.demo;
import java.util.ArrayList;
import java.util.Scanner;

public class Platform {
	// These are static so they can be accessed throughout the class
	static Scanner sc = new Scanner(System.in);
	static ArrayList<User> users = new ArrayList<>();
	static ArrayList<Course> courses = new ArrayList<>();

	public static void main(String[] args) {
		// Main loop for the application
		while (true) {
			System.out.println("\n--- Welcome to the Learning Platform ---");
			System.out.println("1. Create New User");
			System.out.println("2. Login");
			System.out.println("3. Exit");
			System.out.print("Choose an option: ");

			int choice = sc.nextInt();
			sc.nextLine(); // Consume the newline character left by nextInt()

			switch (choice) {
				case 1:
					createUser();
					break;
				case 2:
					loginUser();
					break;
				case 3:
					System.out.println("Exiting the platform. Goodbye!");
					return; // Exit the main method and the program
				default:
					System.out.println("Invalid option. Please try again.");
			}
		}
	}

	public static void createUser() {
		System.out.println("\n--- Create New User ---");
		System.out.print("Enter your name: ");
		String name = sc.nextLine();
		System.out.print("Enter your password: ");
		String password = sc.nextLine();

		System.out.print("Enter your role (Student/Instructor): ");
		String roleInput = sc.nextLine();

		Role role;
		if (roleInput.equalsIgnoreCase("Instructor")) {
			role = Role.INSTRUCTOR;
		} else if (roleInput.equalsIgnoreCase("Student")) {
			role = Role.STUDENT;
		} else {
			System.out.println("Invalid role. User not created.");
			return;
		}

		User newUser = new User(name, password, role);
		users.add(newUser);
		System.out.println("User '" + name + "' created successfully as a " + role + "!");
	}

	public static void loginUser() {
		System.out.println("\n--- User Login ---");
		System.out.print("Enter your name: ");
		String name = sc.nextLine();
		System.out.print("Enter your password: ");
		String password = sc.nextLine();

		// Find the user
		for (User user : users) {
			if (user.getName().equals(name) && user.getPassword().equals(password)) {
				System.out.println("Login successful! Welcome, " + name);
				if (user.getRole() == Role.INSTRUCTOR) {
					showInstructorMenu(user);
				} else {
					showStudentMenu(user);
				}
				return; // Exit login method after successful session
			}
			else {
				System.out.println("Invalid name or password.");
			}
		}

	}

	public static void showInstructorMenu(User instructor) {
		while (true) {
			System.out.println("\n--- Instructor Menu ---");
			System.out.println("1. Add a new Course");
			System.out.println("2. Add a new Lesson to a Course");
			System.out.println("3. Logout");
			System.out.print("Choose an option: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
				case 1:
					addCourse(instructor);
					break;
				case 2:
					addLesson();
					break;
				case 3:
					System.out.println("Logging out...");
					return; // Return to the main menu
				default:
					System.out.println("Invalid option.");
			}
		}
	}

	public static void showStudentMenu(User student) {
		while (true) {
			System.out.println("\n--- Student Menu ---");
			System.out.println("1. Enroll in a Course");
			System.out.println("2. View My Enrolled Courses");
			System.out.println("3. Logout");
			System.out.print("Choose an option: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
				case 1:
					enrollInCourse(student);
					break;
				case 2:
					viewEnrolledCourses(student);
					break;
				case 3:
					System.out.println("Logging out...");
					return; // Return to the main menu
				default:
					System.out.println("Invalid option.");
			}
		}
	}

	public static void addCourse(User instructor) {
		System.out.println("\n--- Add New Course ---");
		System.out.print("Enter Course Title: ");
		String title = sc.nextLine();
		System.out.print("Enter Course Description: ");
		String description = sc.nextLine();

		Course newCourse = new Course(instructor.getName(), title, description);
		courses.add(newCourse);
		System.out.println("Course '" + title + "' added successfully!");
	}

	public static void addLesson() {
		System.out.println("\n--- Add New Lesson ---");
		if (courses.isEmpty()) {
			System.out.println("No courses exist. Please add a course first.");
			return;
		}

		System.out.println("Available Courses:");
		for (int i = 0; i < courses.size(); i++) {
			System.out.println((i + 1) + ". " + courses.get(i).getTitle());
		}

		System.out.print("Select a course to add a lesson to (enter number): ");
		int courseIndex = sc.nextInt() - 1;
		sc.nextLine();

		if (courseIndex < 0 || courseIndex >= courses.size()) {
			System.out.println("Invalid selection.");
			return;
		}

		Course selectedCourse = courses.get(courseIndex);

		System.out.print("Enter Lesson Title: ");
		String title = sc.nextLine();
		System.out.println("Enter Description ");
		String des =sc.nextLine();
		System.out.print("Enter Video URL: ");
		String videoUrl = sc.nextLine();

		Lesson newLesson = new Lesson(title,des, videoUrl);
		selectedCourse.addLesson(newLesson);
		System.out.println("Lesson '" + title + "' added to course '" + selectedCourse.getTitle() + "'.");
	}

	public static void enrollInCourse(User student) {
		System.out.println("\n--- Enroll in a Course ---");
		if (courses.isEmpty()) {
			System.out.println("No courses available to enroll in.");
			return;
		}

		System.out.println("Available Courses:");
		for (int i = 0; i < courses.size(); i++) {
			System.out.println((i + 1) + ". " + courses.get(i).getTitle() + " (by " + courses.get(i).getInstructorName() + ")");
		}

		System.out.print("Select a course to enroll in (enter number): ");
		int courseIndex = sc.nextInt() - 1;
		sc.nextLine();

		if (courseIndex < 0 || courseIndex >= courses.size()) {
			System.out.println("Invalid selection.");
			return;
		}

		Course selectedCourse = courses.get(courseIndex);
		student.enrollInCourse(selectedCourse);
		System.out.println("Successfully enrolled in '" + selectedCourse.getTitle() + "'!");
	}

	public static void viewEnrolledCourses(User student) {
		System.out.println("\n--- My Enrolled Courses ---");
		ArrayList<Course> enrolledCourses = student.getEnrolledCourses();
		if (enrolledCourses.isEmpty()) {
			System.out.println("You are not enrolled in any courses.");
			return;
		}
		for (Course course : enrolledCourses) {
			System.out.println("- " + course.getTitle());
			for (Lesson lesson : course.getLessons()) {
				System.out.println("  - Lesson: " + lesson.getTitle() + " | Video: " + lesson.getVideoUrl());
			}
		}
	}
}
