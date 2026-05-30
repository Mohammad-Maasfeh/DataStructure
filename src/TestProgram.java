
import java.io.*;
import java.util.Scanner;

import javax.swing.DefaultBoundedRangeModel;

public class TestProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TreeHashTable table = null;

        try {
            File f = new File("details.dat"); 
            if (f.exists()) {
                FileInputStream file = new FileInputStream(f);
                ObjectInputStream in = new ObjectInputStream(file);
                table = (TreeHashTable) in.readObject();
                System.out.println("Loaded existing TreeHashTable from file.");
                in.close();
                file.close();
                
            } else {
                table = new TreeHashTable(10);
            }
        } catch (Exception e) {
            System.out.println("Failed to load saved data due to: "+e.getMessage());
            table = new TreeHashTable(10);
            
        }
        

        int choice = 0;
        printMenu();

        do {
            System.out.print("Choice: ");
            while (!input.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                System.out.print("Choice: ");
                input.next();
            }
            choice = input.nextInt();

            if (choice < 1 || choice > 8) {
                System.out.println("Please enter a number between 1 and 7.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter course CRN: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter course CRN: ");
                }
                int crn = input.nextInt();
                input.nextLine(); // clear newline as what we did in OOP before ....
                System.out.print("Enter course name: ");
                String courseName = input.nextLine();

                System.out.print("Enter capacity: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter capacity: ");
                }
                int cap = input.nextInt();

                table.addCourse(new Course(crn, courseName, cap));
                
                printMenu();

            } else if (choice == 2) {
                System.out.print("Enter course CRN: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter course CRN: ");
                }
                int crn = input.nextInt();

                System.out.print("Enter student ID: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter student ID: ");
                }
                int studentId = input.nextInt();
                input.nextLine();// clear newline as what we did in OOP before ....

                System.out.print("Enter student name: ");
                String studentName = input.nextLine();
              table.addStudent(crn, new Student(studentId,studentName));
                

               
                printMenu();

            } else if (choice == 3) {
                System.out.print("Enter course CRN: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter course CRN: ");
                }
                int crn = input.nextInt();

                System.out.print("Enter student ID to drop: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter student ID to drop: ");
                }
                int dropId = input.nextInt();

                table.dropStudent(crn, dropId);
                System.out.println("the student was dropped out of the course.");
                printMenu();

            } else if (choice == 4) {
                System.out.print("Enter course CRN: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter course CRN: ");
                }
                int crn = input.nextInt();

                System.out.print("Enter increase in capacity: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter increase in capacity: ");
                }
                int inc = input.nextInt();

                table.raiseCapacity(crn, inc);
                printMenu();

            } else if (choice == 5) {
                System.out.print("Enter course CRN: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter course CRN: ");
                }
                int crn = input.nextInt();
                table.printStudents(crn);
                printMenu();

            } else if (choice == 6) {
                System.out.print("Enter student ID: ");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next();
                    System.out.print("Enter student ID: ");
                }
                int studId = input.nextInt();

                Course[] courses = table.studentEnrolled(studId);
                if (courses.length == 0) {
                    System.out.println("Student is not enrolled in any course.");
                } else {
                    for (Course c : courses) {
                        if (c != null)
                            System.out.println(c.getName() + " CRN: " + c.getCRN());
                    }
                }
                printMenu();
            }
            else if(choice==8) {// THIS START OF MODIFICATIONNNNNNNN!!!!!!!!!!
            	System.out.print("Enter student ID: ");
            	 int studId = input.nextInt();
            	 
            	 System.out.print("Enter student name: ");
                 String studentName = input.nextLine();
            	 Course[] courses = table.studentEnrolled(studId);
            	 for(Course c:courses) {
            		 if(c!=null && c.getCRN()!=-1) {
            			 if(c.getEnrolled().search(studId)!=null) {
            				 String ss = String.format("CRN:% d\nCourse Name:%S\nCpacity:%d\nEnrollment:%d"
            				 		+ "\nstudent positions: %s",c.getCRN(),c.getName(),c.getCapacity(),c.getEnrolledCount(),"Enrolled" );
            				 System.out.println(ss);
            			 }
            		 }
            	 }
               	for(Course c : courses) {// dislpay waitinglist he in
            		if(c!=null && c.getCRN()!=-1) {
            			LinkedQueue<Student> w = (LinkedQueue<Student>) c.getWaitingList();
            			for(int i=0;i<w.size();i++) {
            				Student s = w.dequeue();
            				if(s.getId()==studId) {
            					String ss = String.format("CRN:% d\nCourse Name:%S\nCpacity:%d\nEnrollment:%d"
            							+ "\nstudent positions: %s",c.getCRN(),c.getName(),c.getCapacity(),c.getEnrolledCount(),"WaitingList" );
               				 	System.out.println(ss);
            					w.enqueue(s);
            				}else {
            					w.enqueue(s);
            				}
            			}
            			
            			
            		}
            	}
                for(Course c:courses) {//overrid or no
           		 if(c!=null && c.getCRN()!=-1) {
           			 if(c.getEnrolledCount()>=c.getCapacity()) {
           				System.out.println("Course is full so Would you like to override the registration for this student?"
           						+ " (y/n)");
           				String ans = input.nextLine();
                    	if(ans.equalsIgnoreCase("y")) {
                    		c.enrollStudent(new Student(studId,studentName));
                    		String ss = String.format("CRN:% d\nCourse Name:%S\nCpacity:%d\nEnrollment:%d"
                    				+ "\nstudent positions: %s",c.getCRN(),c.getName(),c.getCapacity(),c.getEnrolledCount(),"Enorlled" );
           				 	System.out.println(ss);
                    	}else {
                    		c.getWaitingList().enqueue(new Student(studId,studentName));
                    	}
           			 }else {
           				table.addStudent(c.getCRN(), new Student(studId,studentName));
           				 
           			 }
           		 }
           	 }
                printMenu();
  
            	
            }// THIS END OF MODIFICATION!!!!!
            

         

            

        }while (choice != 7);

        try {
            FileOutputStream fileOut = new FileOutputStream("details.dat");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(table);
            out.close();
            fileOut.close();
            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving data due to: "+e.getMessage());
       
            
        }

        input.close(); // closing scanner
    }

    public static void printMenu() {
        System.out.println("\nEnter your choice:");
        System.out.println("1- Add a new course.");
        System.out.println("2- Add a student to a course.");
        System.out.println("3- Drop a student from a course.");
        System.out.println("4- Raise course’s capacity.");
        System.out.println("5- Display students in a course.");
        System.out.println("6- Display student’s courses.");
        System.out.println("8- Student Status");
        System.out.println("7- Exit");
    }
}


