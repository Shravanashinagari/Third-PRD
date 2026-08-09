
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================================");
        System.out.println("                    CAMPUSTRACK");
        System.out.println("========================================================");
        System.out.println("       Student Academic Management System");
        System.out.println("--------------------------------------------------------");

        int choice;

        do {

            // Read student ID
            System.out.print("\nEnter student ID: ");
            String studentId = scanner.next();

            // Read full name
            scanner.nextLine();
            System.out.print("Enter full name: ");
            String fullName = scanner.nextLine();

            // Read and validate age
            int age;

            while (true) {
                System.out.print("Enter age: ");
                age = scanner.nextInt();

                if (age >= 15 && age <= 35) {
                    break;
                }

                System.out.println(
                        "Invalid age. Enter a value between 15 and 35.");
            }

            // Read email
            System.out.print("Enter email: ");
            String email = scanner.next();

            // Course selection
            int courseChoice;
            String courseName = "";
            double baseFee = 0;

            while (true) {

                System.out.println("\nSelect course:");
                System.out.println("1. BCA");
                System.out.println("2. B.Sc Computer Science");
                System.out.println("3. B.E/B.Tech");
                System.out.println("4. MCA");
                System.out.println("5. Other");

                System.out.print("Enter course choice: ");
                courseChoice = scanner.nextInt();

                switch (courseChoice) {

                    case 1:
                        courseName = "BCA";
                        baseFee = 35000;
                        break;

                    case 2:
                        courseName = "B.Sc Computer Science";
                        baseFee = 30000;
                        break;

                    case 3:
                        courseName = "B.E/B.Tech";
                        baseFee = 50000;
                        break;

                    case 4:
                        courseName = "MCA";
                        baseFee = 45000;
                        break;

                    case 5:
                        courseName = "Other";
                        baseFee = 25000;
                        break;

                    default:
                        System.out.println(
                                "Invalid course choice. Select a value from 1 to 5.");
                        continue;
                }

                break;
            }

            // Semester
            int semester;

            while (true) {

                System.out.print("Enter semester (1-8): ");
                semester = scanner.nextInt();

                if (semester >= 1 && semester <= 8) {
                    break;
                }

                System.out.println(
                        "Invalid semester. Enter a value between 1 and 8.");
            }

            // Consume pending newline
            scanner.nextLine();

            // Career goal
            System.out.print("Enter career goal: ");
            String careerGoal = scanner.nextLine();

            // Five subject marks
            int javaMarks;
            int sqlMarks;
            int webTechnologyMarks;
            int aptitudeMarks;
            int communicationMarks;

            while (true) {
                System.out.print("Enter Java marks: ");
                javaMarks = scanner.nextInt();

                if (javaMarks >= 0 && javaMarks <= 100) {
                    break;
                }

                System.out.println(
                        "Invalid marks. Enter a value between 0 and 100.");
            }

            while (true) {
                System.out.print("Enter SQL marks: ");
                sqlMarks = scanner.nextInt();

                if (sqlMarks >= 0 && sqlMarks <= 100) {
                    break;
                }

                System.out.println(
                        "Invalid marks. Enter a value between 0 and 100.");
            }

            while (true) {
                System.out.print("Enter Web Technology marks: ");
                webTechnologyMarks = scanner.nextInt();

                if (webTechnologyMarks >= 0 && webTechnologyMarks <= 100) {
                    break;
                }

                System.out.println(
                        "Invalid marks. Enter a value between 0 and 100.");
            }

            while (true) {
                System.out.print("Enter Aptitude marks: ");
                aptitudeMarks = scanner.nextInt();

                if (aptitudeMarks >= 0 && aptitudeMarks <= 100) {
                    break;
                }

                System.out.println(
                        "Invalid marks. Enter a value between 0 and 100.");
            }

            while (true) {
                System.out.print("Enter Communication marks: ");
                communicationMarks = scanner.nextInt();

                if (communicationMarks >= 0
                        && communicationMarks <= 100) {
                    break;
                }

                System.out.println(
                        "Invalid marks. Enter a value between 0 and 100.");
            }

            // Calculate total marks
            int totalMarks = javaMarks
                    + sqlMarks
                    + webTechnologyMarks
                    + aptitudeMarks
                    + communicationMarks;

            // Calculate percentage using explicit casting
            double percentage = (double) totalMarks / 5;

            // Check every subject pass condition
            boolean javaPassed = javaMarks >= 35;
            boolean sqlPassed = sqlMarks >= 35;
            boolean webTechnologyPassed = webTechnologyMarks >= 35;
            boolean aptitudePassed = aptitudeMarks >= 35;
            boolean communicationPassed = communicationMarks >= 35;

            // Check overall academic criteria
            boolean academicPassed = javaPassed
                    && sqlPassed
                    && webTechnologyPassed
                    && aptitudePassed
                    && communicationPassed
                    && percentage >= 40;

            String academicResult;
            String grade;

            // Determine grade
            if (academicPassed) {

                academicResult = "PASSED";

                if (percentage >= 85) {
                    grade = "A+";
                } else if (percentage >= 75) {
                    grade = "A";
                } else if (percentage >= 65) {
                    grade = "B";
                } else if (percentage >= 50) {
                    grade = "C";
                } else {
                    grade = "D";
                }

            } else {

                academicResult = "FAILED";
                grade = "F";
            }

            // Attendance
            int totalClasses;

            while (true) {

                System.out.print("Enter total classes conducted: ");
                totalClasses = scanner.nextInt();

                if (totalClasses >= 1 && totalClasses <= 300) {
                    break;
                }

                System.out.println(
                        "Invalid value. Total classes must be between 1 and 300.");
            }

            int attendedClasses;

            while (true) {

                System.out.print("Enter classes attended: ");
                attendedClasses = scanner.nextInt();

                if (attendedClasses >= 0
                        && attendedClasses <= totalClasses) {
                    break;
                }

                System.out.println(
                        "Invalid attendance. Attended classes cannot exceed "
                        + totalClasses + ".");
            }

            double attendancePercentage
                    = ((double) attendedClasses / totalClasses) * 100;

            String attendanceStatus
                    = attendancePercentage >= 75 ? "REGULAR" : "SHORTAGE";

            // Assignment entries
            int numberOfAssignments;

            while (true) {

                System.out.print(
                        "How many assignment scores do you want to enter? ");

                numberOfAssignments = scanner.nextInt();

                if (numberOfAssignments >= 1
                        && numberOfAssignments <= 10) {
                    break;
                }

                System.out.println(
                        "Invalid value. Enter a number between 1 and 10.");
            }

            int assignmentTotal = 0;
            int validAssignmentCount = 0;

            // Process assignments
            for (int i = 1; i <= numberOfAssignments; i++) {

                System.out.print(
                        "Enter score for assignment "
                        + i + " (0-10, -1 to finish): ");

                int assignmentScore = scanner.nextInt();

                if (assignmentScore == -1) {

                    System.out.println(
                            "Assignment entry completed early.");

                    break;
                }

                if (assignmentScore < -1
                        || assignmentScore > 10) {

                    System.out.println(
                            "Invalid score. Assignment "
                            + i + " skipped.");

                    continue;
                }

                assignmentTotal += assignmentScore;
                validAssignmentCount++;

                System.out.println("Assignment score accepted.");
            }

            // Calculate assignment average
            double assignmentAverage;

            if (validAssignmentCount > 0) {

                assignmentAverage
                        = (double) assignmentTotal / validAssignmentCount;

            } else {

                assignmentAverage = 0;
            }

            // Assignment criteria and status
            boolean assignmentPassed
                    = validAssignmentCount > 0
                    && assignmentAverage >= 5;

            String assignmentStatus
                    = assignmentPassed
                            ? "SATISFACTORY"
                            : "NEEDS IMPROVEMENT";

            // Scholarship
            double scholarshipPercentage;

            if (academicPassed
                    && percentage >= 85
                    && attendancePercentage >= 85) {

                scholarshipPercentage = 10;

            } else if (academicPassed
                    && percentage >= 75
                    && attendancePercentage >= 75) {

                scholarshipPercentage = 5;

            } else {

                scholarshipPercentage = 0;
            }

            double scholarshipAmount
                    = baseFee * scholarshipPercentage / 100;

            double finalPayableFee
                    = baseFee - scholarshipAmount;

            // Fee payment
            double amountPaid;

            while (true) {

                System.out.printf(
                        "Final payable fee: ₹%.2f%n",
                        finalPayableFee);

                System.out.print("Enter amount paid: ");
                amountPaid = scanner.nextDouble();

                if (amountPaid >= 0
                        && amountPaid <= finalPayableFee) {
                    break;
                }

                System.out.printf(
                        "Invalid amount. Enter a value between ₹0 and ₹%.2f%n",
                        finalPayableFee);
            }

            double feeBalance
                    = finalPayableFee - amountPaid;

            String feeStatus
                    = feeBalance == 0 ? "PAID" : "PENDING";

            // Final clearance
            boolean finalClearance
                    = academicPassed
                    && attendancePercentage >= 75
                    && assignmentPassed
                    && feeBalance == 0;

            String finalStatus
                    = finalClearance
                            ? "CLEARED FOR NEXT SEMESTER"
                            : "ACTION REQUIRED";

            // Display report
            System.out.println();
            System.out.println("========================================================");
            System.out.println("                 STUDENT SEMESTER REPORT");
            System.out.println("========================================================");

            System.out.printf("%-28s: %s%n", "Student ID", studentId);
            System.out.printf("%-28s: %s%n", "Student Name", fullName);
            System.out.printf("%-28s: %d%n", "Age", age);
            System.out.printf("%-28s: %s%n", "Email", email);
            System.out.printf("%-28s: %s%n", "Course", courseName);
            System.out.printf("%-28s: %d%n", "Semester", semester);
            System.out.printf("%-28s: %s%n", "Career Goal", careerGoal);

            System.out.println();
            System.out.println(
                    "---------------- ACADEMIC SUMMARY --------------------");

            System.out.printf("%-28s: %d%n",
                    "Java Marks", javaMarks);
            System.out.printf("%-28s: %d%n",
                    "SQL Marks", sqlMarks);
            System.out.printf("%-28s: %d%n",
                    "Web Technology Marks", webTechnologyMarks);
            System.out.printf("%-28s: %d%n",
                    "Aptitude Marks", aptitudeMarks);
            System.out.printf("%-28s: %d%n",
                    "Communication Marks", communicationMarks);
            System.out.printf("%-28s: %d/500%n",
                    "Total Marks", totalMarks);
            System.out.printf("%-28s: %.2f%%%n",
                    "Percentage", percentage);
            System.out.printf("%-28s: %s%n",
                    "Academic Result", academicResult);
            System.out.printf("%-28s: %s%n",
                    "Grade", grade);

            System.out.println();
            System.out.println(
                    "---------------- ATTENDANCE SUMMARY ------------------");

            System.out.printf("%-28s: %d%n",
                    "Classes Conducted", totalClasses);
            System.out.printf("%-28s: %d%n",
                    "Classes Attended", attendedClasses);
            System.out.printf("%-28s: %.2f%%%n",
                    "Attendance Percentage", attendancePercentage);
            System.out.printf("%-28s: %s%n",
                    "Attendance Status", attendanceStatus);

            System.out.println();
            System.out.println(
                    "---------------- ASSIGNMENT SUMMARY ------------------");

            System.out.printf("%-28s: %d%n",
                    "Valid Assignments", validAssignmentCount);
            System.out.printf("%-28s: %d%n",
                    "Assignment Total", assignmentTotal);
            System.out.printf("%-28s: %.2f%n",
                    "Assignment Average", assignmentAverage);
            System.out.printf("%-28s: %s%n",
                    "Assignment Status", assignmentStatus);

            System.out.println();
            System.out.println(
                    "---------------- FEE SUMMARY -------------------------");

            System.out.printf("%-28s: ₹%.2f%n",
                    "Base Semester Fee", baseFee);
            System.out.printf("%-28s: %.0f%%%n",
                    "Scholarship Percentage",
                    scholarshipPercentage);
            System.out.printf("%-28s: ₹%.2f%n",
                    "Scholarship Amount",
                    scholarshipAmount);
            System.out.printf("%-28s: ₹%.2f%n",
                    "Final Payable Fee",
                    finalPayableFee);
            System.out.printf("%-28s: ₹%.2f%n",
                    "Amount Paid",
                    amountPaid);
            System.out.printf("%-28s: ₹%.2f%n",
                    "Fee Balance",
                    feeBalance);
            System.out.printf("%-28s: %s%n",
                    "Fee Status", feeStatus);

            System.out.println();
            System.out.println(
                    "---------------- FINAL STATUS ------------------------");

            System.out.printf("%-28s: %s%n",
                    "Semester Clearance",
                    finalStatus);

            // Failed conditions
            System.out.println();
            System.out.println(
                    "---------------- FAILED CONDITIONS -------------------");

            boolean anyFailure = false;

            if (!javaPassed) {
                System.out.println("- Java marks are below 35.");
                anyFailure = true;
            }

            if (!sqlPassed) {
                System.out.println("- SQL marks are below 35.");
                anyFailure = true;
            }

            if (!webTechnologyPassed) {
                System.out.println(
                        "- Web Technology marks are below 35.");
                anyFailure = true;
            }

            if (!aptitudePassed) {
                System.out.println("- Aptitude marks are below 35.");
                anyFailure = true;
            }

            if (!communicationPassed) {
                System.out.println(
                        "- Communication marks are below 35.");
                anyFailure = true;
            }

            if (percentage < 40) {
                System.out.println(
                        "- Overall percentage is below 40%.");
                anyFailure = true;
            }

            if (attendancePercentage < 75) {
                System.out.println(
                        "- Attendance is below 75%.");
                anyFailure = true;
            }

            if (validAssignmentCount == 0) {

                System.out.println(
                        "- No valid assignment score was entered.");
                anyFailure = true;

            } else if (assignmentAverage < 5) {

                System.out.println(
                        "- Assignment average is below 5.00.");
                anyFailure = true;
            }

            if (feeBalance > 0) {
                System.out.println(
                        "- Semester fee is pending.");
                anyFailure = true;
            }

            if (!anyFailure) {
                System.out.println("None");
            }

            // Recommendations
            System.out.println();
            System.out.println(
                    "---------------- RECOMMENDATIONS ---------------------");

            if (!anyFailure) {

                System.out.println(
                        "Maintain the current performance in the next semester.");

            } else {

                if (!javaPassed
                        || !sqlPassed
                        || !webTechnologyPassed
                        || !aptitudePassed
                        || !communicationPassed) {

                    System.out.println(
                            "Revisit the failed subject and complete "
                            + "additional practice.");
                }

                if (percentage < 40) {

                    System.out.println(
                            "Improve overall academic performance.");
                }

                if (attendancePercentage < 75) {

                    System.out.println(
                            "Attend classes regularly and clear "
                            + "the attendance shortage.");
                }

                if (!assignmentPassed) {

                    System.out.println(
                            "Complete assignments consistently and "
                            + "maintain an average of at least 5.00.");
                }

                if (feeBalance > 0) {

                    System.out.println(
                            "Pay the pending semester fee before clearance.");
                }
            }

            System.out.println(
                    "========================================================");

            // Ask for another student
            while (true) {

                System.out.println(
                        "\nDo you want to process another student?");
                System.out.println("1. Yes");
                System.out.println("0. No");

                System.out.print("Enter choice: ");
                choice = scanner.nextInt();

                if (choice == 1 || choice == 0) {
                    break;
                }

                System.out.println(
                        "Invalid choice. Enter 1 or 0.");
            }

        } while (choice == 1);

        System.out.println(
                "\nThank you for using CampusTrack.");

        scanner.close();
    }
}
