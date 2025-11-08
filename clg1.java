import java.util.*;

interface department{
    String depName = "";
    String depHead = "";

    void getDepartementData();
    void printDepartmentData();
}

class Hostel{
    String hostelName;
    String hostelLocation;
    int noOfRooms;

    void getHostelData(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Hostel name");
        hostelName = sc.nextLine();
        System.out.println("Enter Hostel location");
        hostelLocation = sc.nextLine();
        System.out.println("Enter no. of rooms");
        noOfRooms = sc.nextInt();
        sc.close();
    }

    void printHostelData(){
        System.out.println("Hostel name:"+hostelName);
        System.out.println("Hostel Location:"+hostelLocation);
        System.out.println("Number of rooms:"+noOfRooms);
    }
}

class student extends Hostel implements department{
    String StudentName;
    int regNo;
    String electiveSubject;
    int avgMarks;
    String depName;
    String depHead;

    void getData(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the student:");
        StudentName = sc.nextLine();
        System.out.println("Enter the student regNo:");
        regNo = sc.nextInt();
        System.out.println("Enter the elective subject:");
        electiveSubject = sc.nextLine();
        System.out.println("Enter the average marks of the student:");
        avgMarks = sc.nextInt();
        sc.close();
    }

    void printData(){
        System.out.println("Student Name:"+StudentName);
        System.out.println("Registration no."+regNo);
        System.out.println("Elective Subject"+electiveSubject);
        System.out.println("Average marks"+avgMarks);
    }

    public void getDepartementData(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Department Name");
        depName = sc.nextLine();
        System.out.println("Enter Department head");
        depHead = sc.nextLine();
        sc.close();
    }

    public void printDepartmentData(){
        System.out.println("Department Details:");
        System.out.println("Name of the department:"+depName);
        System.out.println("Head of the department"+depHead);
    }
}

public class clg1 {
    public static void main(String[] args) {
        student s = new student();

        s.getData();
        s.getDepartementData();
        s.getHostelData();

        s.printData();
        s.printDepartmentData();
        s.printHostelData();
    }
}
