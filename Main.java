package ProjectReview;

import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientLinkedList list = new PatientLinkedList();
        AppointmentQueue queue = new AppointmentQueue();
        EmergencyPriorityQueue emergency = new EmergencyPriorityQueue();
        HashTable table = new HashTable();

        int choice = 0;

        do {

            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Display All Patients");
            System.out.println("4. Treat Emergency Patient");
            System.out.println("5. Exit");

            try 
            {

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

            }

            catch(Exception e) 
            {

                System.out.println("Invalid input. Enter a number.");
                sc.nextLine();
                choice = 0;

            }

            switch(choice) 
            {
            
                case 1:

                    try 
                    {

                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();

                        System.out.println("Visit Type");
                        System.out.println("1. Normal Checkup");
                        System.out.println("2. Room Allocation");

                        int visit = sc.nextInt();

                        Patient p;

                        if(visit == 1) 
                        {

                            p = new Patient(id, name, age, 1);

                            queue.enqueue(p);
                            System.out.println("Added to appointment queue");

                        }

                        else 
                        {

                            System.out.println("Room Type");
                            System.out.println("1. Emergency");
                            System.out.println("2. Non Emergency");

                            int roomType = sc.nextInt();

                            if(roomType == 1) 
                            {

                                p = new Patient(id, name, age, 5);
                                emergency.insert(p);

                                System.out.println("Emergency patient added");

                            }

                            else {

                                p = new Patient(id, name, age, 2);
                                queue.enqueue(p);

                                System.out.println("Added to normal room queue");

                            }

                        }

                        list.addPatient(id, name, age, visit);
                        table.insert(p);

                        System.out.println("Patient Registered Successfully");

                    }

                    catch(Exception e) 
                    {

                        System.out.println("Invalid input during registration.");
                        sc.nextLine();

                    }

                    break;

                case 2:

                    System.out.print("Enter Patient ID: ");
                    int sid = sc.nextInt();

                    Patient found = table.search(sid);

                    if(found != null)
                        found.display();
                    else
                        System.out.println("Patient not found");

                    break;
                    
                case 3:

                    list.displayPatients();
                    break;
                    
                case 4:

                    Patient ep = emergency.remove();

                    if(ep != null) 
                    {
                        System.out.println("Treating emergency patient:");
                        ep.display();
                    }

                    else
                    {
                    	System.out.println("No emergency patients");
                    }
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice");

            }

        } while(choice != 5);
    }
}
