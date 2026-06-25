package campusflow.co2;

import java.util.Scanner;

public class FacilitySegmentTree
{
    static int tree[] = new int[100];

    static void build(int usage[], int node, int start, int end)
    {
        int mid;

        if(start == end)
        {
            tree[node] = usage[start];
        }
        else
        {
            mid = (start + end) / 2;

            build(usage, 2 * node + 1, start, mid);
            build(usage, 2 * node + 2, mid + 1, end);

            tree[node] = tree[2 * node + 1]
                       + tree[2 * node + 2];
        }
    }

    static int getUsage(int node,
                        int start,
                        int end,
                        int left,
                        int right)
    {
        int mid;

        if(start > right || end < left)
        {
            return 0;
        }

        if(start >= left && end <= right)
        {
            return tree[node];
        }

        mid = (start + end) / 2;

        return getUsage(2 * node + 1,
                        start,
                        mid,
                        left,
                        right)
             +
               getUsage(2 * node + 2,
                        mid + 1,
                        end,
                        left,
                        right);
    }

    public static void run()
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Days:");
        int n = s.nextInt();

        int facilityUsage[] = new int[n];

        System.out.println("Enter Usage Count:");

        for(int i=0;i<n;i++)
        {
            facilityUsage[i] = s.nextInt();
        }

        build(facilityUsage,0,0,n-1);

        System.out.println("Enter Start Day Index:");
        int left = s.nextInt();

        System.out.println("Enter End Day Index:");
        int right = s.nextInt();

        System.out.println("Total Facility Usage = "
                + getUsage(0,0,n-1,left,right));
    }
}