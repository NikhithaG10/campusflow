package campusflow.co5;

import java.util.Scanner;

public class FacilityQuickSort
{
    static void quickSort(int facilityUsage[],
                          int first,
                          int last)
    {
        int pivot;
        int i;
        int j;
        int temp;

        if(first < last)
        {
            pivot = first;
            i = first;
            j = last;

            while(i < j)
            {
                while(facilityUsage[i] <= facilityUsage[pivot]
                        && i < last)
                {
                    i++;
                }

                while(facilityUsage[j] >
                        facilityUsage[pivot])
                {
                    j--;
                }

                if(i < j)
                {
                    temp = facilityUsage[i];
                    facilityUsage[i] = facilityUsage[j];
                    facilityUsage[j] = temp;
                }
            }

            temp = facilityUsage[pivot];
            facilityUsage[pivot] = facilityUsage[j];
            facilityUsage[j] = temp;

            quickSort(facilityUsage,first,j-1);
            quickSort(facilityUsage,j+1,last);
        }
    }

    public static void run()
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Facilities:");
        int n = s.nextInt();

        int facilityUsage[] = new int[n];

        System.out.println("Enter Usage Counts:");

        for(int i=0;i<n;i++)
        {
            facilityUsage[i] = s.nextInt();
        }

        quickSort(facilityUsage,0,n-1);

        System.out.println("Facility Usage Ranking");

        for(int i=n-1;i>=0;i--)
        {
            System.out.println(facilityUsage[i]);
        }
    }
}