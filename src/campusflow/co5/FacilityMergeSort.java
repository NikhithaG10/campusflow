package campusflow.co5;

import java.util.Scanner;

public class FacilityMergeSort
{
    static void merge(int bookingRecords[],
                      int left,
                      int mid,
                      int right)
    {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int leftArray[] = new int[n1];
        int rightArray[] = new int[n2];

        for(int i=0;i<n1;i++)
        {
            leftArray[i] = bookingRecords[left+i];
        }

        for(int j=0;j<n2;j++)
        {
            rightArray[j] = bookingRecords[mid+1+j];
        }

        int i=0,j=0,k=left;

        while(i<n1 && j<n2)
        {
            if(leftArray[i] <= rightArray[j])
            {
                bookingRecords[k] = leftArray[i];
                i++;
            }
            else
            {
                bookingRecords[k] = rightArray[j];
                j++;
            }
            k++;
        }

        while(i<n1)
        {
            bookingRecords[k] = leftArray[i];
            i++;
            k++;
        }

        while(j<n2)
        {
            bookingRecords[k] = rightArray[j];
            j++;
            k++;
        }
    }

    static void mergeSort(int bookingRecords[],
                          int left,
                          int right)
    {
        if(left < right)
        {
            int mid = (left + right)/2;

            mergeSort(bookingRecords,left,mid);
            mergeSort(bookingRecords,mid+1,right);

            merge(bookingRecords,left,mid,right);
        }
    }

    public static void run()
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Booking Records:");
        int n = s.nextInt();

        int bookingRecords[] = new int[n];

        System.out.println("Enter Booking Counts:");

        for(int i=0;i<n;i++)
        {
            bookingRecords[i] = s.nextInt();
        }

        mergeSort(bookingRecords,0,n-1);

        System.out.println("Sorted Booking Records");

        for(int i=0;i<n;i++)
        {
            System.out.println(bookingRecords[i]);
        }
    }
}