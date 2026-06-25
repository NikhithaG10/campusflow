package campusflow.co6;

import java.util.Scanner;

public class ClassroomActivitySelection
{
    public static void run()
    {
        int n,i,j;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Classes:");
        n = s.nextInt();

        int classStart[] = new int[n];
        int classEnd[] = new int[n];

        System.out.println("Enter Class Start Times:");

        for(i=0;i<n;i++)
        {
            classStart[i] = s.nextInt();
        }

        System.out.println("Enter Class End Times:");

        for(i=0;i<n;i++)
        {
            classEnd[i] = s.nextInt();
        }

        i = 0;

        System.out.println("Selected Classes");

        System.out.println("Class " + (i+1));

        for(j=1;j<n;j++)
        {
            if(classStart[j] >= classEnd[i])
            {
                System.out.println("Class " + (j+1));
                i = j;
            }
        }
    }
}