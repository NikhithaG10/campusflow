package campusflow.co2;

import java.util.Scanner;

public class FacilityFenwickTree
{
    static int bit[] = new int[100];
    static int n;

    static void update(int i,int value)
    {
        while(i <= n)
        {
            bit[i] = bit[i] + value;

            i = i + (i & -i);
        }
    }

    static int prefixSum(int i)
    {
        int sum = 0;

        while(i > 0)
        {
            sum = sum + bit[i];

            i = i - (i & -i);
        }

        return sum;
    }

    static int rangeSum(int left,int right)
    {
        return prefixSum(right)
                - prefixSum(left - 1);
    }

    public static void run()
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Facilities:");
        n = s.nextInt();

        int facilityBookings[] = new int[n];

        System.out.println("Enter Booking Counts:");

        for(int i=0;i<n;i++)
        {
            facilityBookings[i] = s.nextInt();

            update(i + 1,
                   facilityBookings[i]);
        }

        System.out.println("Enter Left Index:");
        int left = s.nextInt();

        System.out.println("Enter Right Index:");
        int right = s.nextInt();

        System.out.println("Total Bookings = "
                + rangeSum(left,right));
    }
}