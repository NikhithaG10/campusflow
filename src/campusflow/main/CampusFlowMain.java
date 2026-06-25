package campusflow.main;

import java.util.Scanner;

import campusflow.co1.FacilityBST;
import campusflow.co2.FacilitySegmentTree;
import campusflow.co2.FacilityFenwickTree;
import campusflow.co3.CampusBFS;
import campusflow.co3.CampusDFS;
import campusflow.co3.CampusPrims;
import campusflow.co4.CampusDijkstra;
import campusflow.co4.CampusBellmanFord;
import campusflow.co4.CampusFloydWarshall;
import campusflow.co4.CampusTopologicalSort;
import campusflow.co5.FacilityMergeSort;
import campusflow.co5.FacilityQuickSort;
import campusflow.co5.FacilityHeapSort;
import campusflow.co5.FacilityCountingSort;
import campusflow.co6.ClassroomActivitySelection;
import campusflow.co6.CampusKnapsack;
import campusflow.co6.FacilityDemandLIS;

public class CampusFlowMain {

    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);

        // LOGIN SECTION
        System.out.println("==================================");
        System.out.println("      CAMPUSFLOW LOGIN");
        System.out.println("==================================");

        System.out.println("1. Admin");
        System.out.println("2. Faculty");
        System.out.println("3. Student");

        System.out.print("Select Role: ");
        int role = s.nextInt();
        s.nextLine();

        System.out.print("Enter Username: ");
        String username = s.nextLine();

        System.out.print("Enter Password: ");
        String password = s.nextLine();

        boolean loginSuccess = false;

        // Hardcoded Credentials
        if(role == 1 && username.equals("admin") && password.equals("admin123"))
        {
            loginSuccess = true;
            System.out.println("\nWelcome Admin!");
        }
        else if(role == 2 && username.equals("faculty") && password.equals("faculty123"))
        {
            loginSuccess = true;
            System.out.println("\nWelcome Faculty!");
        }
        else if(role == 3 && username.equals("student") && password.equals("student123"))
        {
            loginSuccess = true;
            System.out.println("\nWelcome Student!");
        }
        else
        {
            System.out.println("\nInvalid Login Credentials!");
            System.exit(0);
        }

        int choice;

        while(loginSuccess)
        {
            System.out.println("\n==================================");
            System.out.println("          CAMPUSFLOW");
            System.out.println("==================================");

            System.out.println("1. Manage Facilities");
            System.out.println("2. Classroom Analytics");
            System.out.println("3. Campus Connectivity");
            System.out.println("4. Campus Navigation");
            System.out.println("5. Facility Usage Ranking");
            System.out.println("6. Resource Optimization");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");
            choice = s.nextInt();

            switch(choice)
            {

                case 1:
                    FacilityBST.menu();
                    break;

                case 2:

                    System.out.println("\n----- CLASSROOM ANALYTICS -----");
                    System.out.println("1. Total Room Usage");
                    System.out.println("2. Booking Statistics");
                    System.out.println("3. Back");

                    int analyticsChoice = s.nextInt();

                    switch(analyticsChoice)
                    {
                        case 1:
                            FacilitySegmentTree.run();
                            break;

                        case 2:
                            FacilityFenwickTree.run();
                            break;
                    }
                    break;

                case 3:

                    System.out.println("\n----- CAMPUS CONNECTIVITY -----");
                    System.out.println("1. Find Nearby Facilities");
                    System.out.println("2. Check Campus Connectivity");
                    System.out.println("3. Design Campus Network");
                    System.out.println("4. Back");

                    int connectivityChoice = s.nextInt();

                    switch(connectivityChoice)
                    {
                        case 1:
                            CampusBFS.run();
                            break;

                        case 2:
                            CampusDFS.run();
                            break;

                        case 3:
                            CampusPrims.run();
                            break;
                    }
                    break;

                case 4:

                    System.out.println("\n----- CAMPUS NAVIGATION -----");
                    System.out.println("1. Shortest Walking Path");
                    System.out.println("2. Advanced Route Analysis");
                    System.out.println("3. All Building Paths");
                    System.out.println("4. Maintenance Scheduling");
                    System.out.println("5. Back");

                    int navigationChoice = s.nextInt();

                    switch(navigationChoice)
                    {
                        case 1:
                            CampusDijkstra.run();
                            break;

                        case 2:
                            CampusBellmanFord.run();
                            break;

                        case 3:
                            CampusFloydWarshall.run();
                            break;

                        case 4:
                            CampusTopologicalSort.run();
                            break;
                    }
                    break;

                case 5:

                    System.out.println("\n----- FACILITY USAGE RANKING -----");
                    System.out.println("1. Sort Booking Records");
                    System.out.println("2. Rank Facilities By Usage");
                    System.out.println("3. Most Demanded Resources");
                    System.out.println("4. Sort Facility IDs");
                    System.out.println("5. Back");

                    int rankingChoice = s.nextInt();

                    switch(rankingChoice)
                    {
                        case 1:
                            FacilityMergeSort.run();
                            break;

                        case 2:
                            FacilityQuickSort.run();
                            break;

                        case 3:
                            FacilityHeapSort.run();
                            break;

                        case 4:
                            FacilityCountingSort.run();
                            break;
                    }
                    break;

                case 6:

                    System.out.println("\n----- RESOURCE OPTIMIZATION -----");
                    System.out.println("1. Classroom Scheduling");
                    System.out.println("2. Infrastructure Investment");
                    System.out.println("3. Facility Demand Analysis");
                    System.out.println("4. Back");

                    int optimizationChoice = s.nextInt();

                    switch(optimizationChoice)
                    {
                        case 1:
                            ClassroomActivitySelection.run();
                            break;

                        case 2:
                            CampusKnapsack.run();
                            break;

                        case 3:
                            FacilityDemandLIS.run();
                            break;
                    }
                    break;

                case 7:
                    System.out.println("Thank You For Using CampusFlow");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}