package campusflow.co5;

import java.util.Scanner;

public class FacilityHeapSort
{
    static void heapify(int resourceRequests[],
                        int n,
                        int i)
    {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if(left < n &&
           resourceRequests[left] > resourceRequests[largest])
        {
            largest = left;
        }

        if(right < n &&
           resourceRequests[right] > resourceRequests[largest])
        {
            largest = right;
        }

        if(largest != i)
        {
            int temp = resourceRequests[i];
            resourceRequests[i] = resourceRequests[largest];
            resourceRequests[largest] = temp;

            heapify(resourceRequests, n, largest);
        }
    }

    public static void run()
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Resources:");
        int n = s.nextInt();

        int resourceRequests[] = new int[n];

        System.out.println("Enter Resource Request Counts:");

        for(int i = 0; i < n; i++)
        {
            resourceRequests[i] = s.nextInt();
        }

        for(int i = n / 2 - 1; i >= 0; i--)
        {
            heapify(resourceRequests, n, i);
        }

        for(int i = n - 1; i > 0; i--)
        {
            int temp = resourceRequests[0];
            resourceRequests[0] = resourceRequests[i];
            resourceRequests[i] = temp;

            heapify(resourceRequests, i, 0);
        }

        System.out.println("\nMost Demanded Resources");

        for(int i = n - 1; i >= 0; i--)
        {
            System.out.println(resourceRequests[i]);
        }
    }
}