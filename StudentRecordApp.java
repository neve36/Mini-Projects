import java.io.*;
import java.util.Scanner;

public class StudentRecordApp 
{
    static final String FILE_NAME = "student.txt";
    public static void main(String[] args) 
    {
        createFileIfNotExists();
        Scanner sc = new Scanner(System.in);
        int choice;

        do 
	{
            System.out.println("\n===== STUDENT RECORD MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student by ID");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) 
	    {
                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewAllStudents();
                    break;

                case 3:
                    searchStudent(sc);
                    break;

                case 4:
                    deleteStudent(sc);
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } 
        while (choice != 5);
        sc.close();
    }

    static void createFileIfNotExists() 
    {
        try 
        {
            File file = new File(FILE_NAME);
            if (file.createNewFile()) 
	    {
                System.out.println("File created: " + FILE_NAME);
            }
        }
	 catch (IOException e) 
	{
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    static void addStudent(Scanner sc) 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) 
       {
            System.out.print("Enter ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Year: ");
            String year = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            String record = id + "," + name + "," + dept + "," + year + "," + email;

            bw.write(record);
            bw.newLine();

            System.out.println("Student added successfully!");

        } 
	catch (IOException e) 
	{
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    static void viewAllStudents() 
    {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) 
       {
            String line;
            boolean isEmpty = true;
            System.out.println("\n--- Student Records ---");

            while ((line = br.readLine()) != null)
	    {
                isEmpty = false;
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] +
                        " | Name: " + data[1] +
                        " | Dept: " + data[2] +
                        " | Year: " + data[3] +
                        " | Email: " + data[4]);
            }

            if (isEmpty) 
	    {
                System.out.println("No records found.");
            }

        } 
	catch (IOException e) 
	{
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    static void searchStudent(Scanner sc) 
    {
        System.out.print("Enter ID to search: ");
        String searchId = sc.nextLine();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) 
	{
            String line;
            while ((line = br.readLine()) != null) 
	    {
                String[] data = line.split(",");
                if (data[0].equals(searchId)) 
		{
                    System.out.println("Student Found:");
                    System.out.println("ID: " + data[0] +
                            " | Name: " + data[1] +
                            " | Dept: " + data[2] +
                            " | Year: " + data[3] +
                            " | Email: " + data[4]);

                    found = true;
                    break;
                }
            }

            if (!found) 
	   {
                System.out.println("Student not found.");
            }

        } 

	catch (IOException e) 
	{
            System.out.println("Error searching file: " + e.getMessage());
        }
    }

    static void deleteStudent(Scanner sc) 
    {
        System.out.print("Enter ID to delete: ");
        String deleteId = sc.nextLine();

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        boolean deleted = false;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) 
	{
            String line;
            while ((line = br.readLine()) != null)
            {
                String[] data = line.split(",");

                if (data[0].equals(deleteId)) 
		{
                    deleted = true;
                    continue;
                }

                bw.write(line);
                bw.newLine();
            }

        } 
	catch (IOException e) 
	{
            System.out.println("Error deleting record: " + e.getMessage());
            return;
        }

        if (inputFile.delete()) 
	{
            tempFile.renameTo(inputFile);
        }

        if (deleted) 
	{
            System.out.println("Student deleted successfully!");
        } 
	else 
	{
            System.out.println("Student ID not found.");
        }
    }
}