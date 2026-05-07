package School_management;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (!LoginService.login(username, password)) {

            System.out.println("❌ Login Failed");
            return;
        }

        while (true) {

        	System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");

        	System.out.println("1. Register Student");
        	System.out.println("2. View Students");
        	System.out.println("3. Mark Attendance");
        	System.out.println("4. Manage Fee");
        	System.out.println("5. Exit");

        	System.out.print("Choose Option: ");

        	int choice = Integer.parseInt(sc.nextLine());
        	switch (choice) {

        	case 1 ->
        	    StudentService.registerStudent(sc);

        	case 2 ->
        	    StudentService.viewStudents();

        	case 3 ->
        	    AttendanceServicve.markAttendance(sc);

        	case 4 ->
        	    FeesService.manageFee(sc);

        	case 5 -> {
        	    System.out.println("✅ Thank You");
        	    return;
        	}

        	default ->
        	    System.out.println("❌ Invalid Choice");
        	}
            }
        }
    
}