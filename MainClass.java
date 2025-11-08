import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        ResultOperation ro = new ResultOperation();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n🎓 STUDENT RESULT PORTAL");
            System.out.println("1. View All Results");
            System.out.println("2. Insert New Result");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Result");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    ro.viewResults();
                    break;
                case 2:
                    System.out.print("Enter Roll No: ");
                    String rollNo = sc.next();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Subject: ");
                    String subject = sc.next();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    ro.insertResult(rollNo, name, subject, marks);
                    break;
                case 3:
                    System.out.print("Enter Roll No to update: ");
                    String rollToUpdate = sc.next();
                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();
                    ro.updateMarks(rollToUpdate, newMarks);
                    break;
                case 4:
                    System.out.print("Enter Roll No to delete: ");
                    String rollToDelete = sc.next();
                    ro.deleteResult(rollToDelete);
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    break;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
