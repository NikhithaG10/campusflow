package campusflow.co6;

import java.util.Scanner;

public class FacilityDemandLIS
{
    public static void run()
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Months:");

        int n = s.nextInt();

        int facilityDemand[] = new int[n];

        System.out.println("Enter Monthly Demand:");

        for(int i=0;i<n;i++)
        {
            facilityDemand[i] = s.nextInt();
        }

        int lis[] = new int[n];

        for(int i=0;i<n;i++)
        {
            lis[i] = 1;
        }

        for(int i=1;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(facilityDemand[i]
                        > facilityDemand[j]
                        &&
                        lis[i] < lis[j] + 1)
                {
                    lis[i] = lis[j] + 1;
                }
            }
        }

        int max = lis[0];

        for(int i=1;i<n;i++)
        {
            if(lis[i] > max)
            {
                max = lis[i];
            }
        }

        System.out.println(
                "Longest Increasing Demand Trend = "
                + max);
    }
}