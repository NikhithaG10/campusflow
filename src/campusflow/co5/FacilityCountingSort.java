package campusflow.co5;

import java.util.Scanner;

public class FacilityCountingSort
{
    public static void run()
    {
        int n,i,max;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Facility IDs:");
        n = s.nextInt();

        int facilityIds[] = new int[n];

        System.out.println("Enter Facility IDs:");

        for(i=0;i<n;i++)
        {
            facilityIds[i] = s.nextInt();
        }

        max = facilityIds[0];

        for(i=1;i<n;i++)
        {
            if(facilityIds[i] > max)
            {
                max = facilityIds[i];
            }
        }

        int count[] = new int[max+1];

        for(i=0;i<n;i++)
        {
            count[facilityIds[i]]++;
        }

        int k=0;

        for(i=0;i<=max;i++)
        {
            while(count[i] > 0)
            {
                facilityIds[k] = i;
                k++;
                count[i]--;
            }
        }

        System.out.println("Sorted Facility IDs");

        for(i=0;i<n;i++)
        {
            System.out.println(facilityIds[i]);
        }
    }
}