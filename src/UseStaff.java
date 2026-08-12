import java.util.Scanner;

public class UseStaff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter the current staff number: ");
        int staffNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the staff hiring location: ");
        String staffLocation = scanner.nextLine();


        StaffHiring staffHiring = new StaffHiring(staffNumber, staffLocation);
        staffHiring.printStaffHiring();

        scanner.close();
    }
}