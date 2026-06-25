package campusflow.co1;

import java.util.Scanner;

class FacilityNode
{
    int facilityId;
    FacilityNode left;
    FacilityNode right;
}

public class FacilityBST
{
    static FacilityNode root = null;
    static FacilityNode ptr, pre;

    static Scanner s = new Scanner(System.in);

    public static void addFacility()
    {
        FacilityNode newnode = new FacilityNode();

        System.out.println("Enter Facility ID:");
        int facilityId = s.nextInt();

        newnode.facilityId = facilityId;
        newnode.left = null;
        newnode.right = null;

        if(root == null)
        {
            root = newnode;
        }
        else
        {
            ptr = root;

            while(ptr != null)
            {
                pre = ptr;

                if(facilityId < ptr.facilityId)
                {
                    ptr = ptr.left;
                }
                else
                {
                    ptr = ptr.right;
                }
            }

            if(facilityId < pre.facilityId)
            {
                pre.left = newnode;
            }
            else
            {
                pre.right = newnode;
            }
        }
    }

    public static void searchFacility()
    {
        System.out.println("Enter Facility ID to Search:");
        int facilityId = s.nextInt();

        ptr = root;

        while(ptr != null)
        {
            if(ptr.facilityId == facilityId)
            {
                System.out.println("Facility Found");
                return;
            }

            if(facilityId < ptr.facilityId)
            {
                ptr = ptr.left;
            }
            else
            {
                ptr = ptr.right;
            }
        }

        System.out.println("Facility Not Found");
    }

    public static void inorder(FacilityNode ptr)
    {
        if(ptr != null)
        {
            inorder(ptr.left);
            System.out.println(ptr.facilityId);
            inorder(ptr.right);
        }
    }

    public static void maximumFacility()
    {
        ptr = root;

        while(ptr.right != null)
        {
            ptr = ptr.right;
        }

        System.out.println("Highest Facility ID = " + ptr.facilityId);
    }

    public static void minimumFacility()
    {
        ptr = root;

        while(ptr.left != null)
        {
            ptr = ptr.left;
        }

        System.out.println("Lowest Facility ID = " + ptr.facilityId);
    }

    public static void menu()
    {
        int ch;

        while(true)
        {
            System.out.println("\n----- Facility BST -----");
            System.out.println("1.Add Facility");
            System.out.println("2.Search Facility");
            System.out.println("3.Display Facilities");
            System.out.println("4.Maximum Facility ID");
            System.out.println("5.Minimum Facility ID");
            System.out.println("6.Back");

            ch = s.nextInt();

            switch(ch)
            {
                case 1:
                    addFacility();
                    break;

                case 2:
                    searchFacility();
                    break;

                case 3:
                    inorder(root);
                    break;

                case 4:
                    maximumFacility();
                    break;

                case 5:
                    minimumFacility();
                    break;

                default:
                    return;
            }
        }
    }
}