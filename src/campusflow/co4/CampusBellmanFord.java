package campusflow.co4;

import java.util.Scanner;

public class CampusBellmanFord
{
    public static void run()
    {
        int i,j,k,n,startBuilding;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Buildings:");
        n = s.nextInt();

        int campusGraph[][] = new int[n][n];

        System.out.println("Enter Distance Matrix:");

        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
                campusGraph[i][j] = s.nextInt();
            }
        }

        int distance[] = new int[n];

        for(i=0;i<n;i++)
        {
            distance[i] = 999;
        }

        System.out.println("Enter Source Building:");
        startBuilding = s.nextInt();

        distance[startBuilding] = 0;

        for(i=0;i<n-1;i++)
        {
            for(j=0;j<n;j++)
            {
                for(k=0;k<n;k++)
                {
                    if(campusGraph[j][k] != 0
                            && distance[j] != 999)
                    {
                        if(distance[j]
                                + campusGraph[j][k]
                                < distance[k])
                        {
                            distance[k] =
                                    distance[j]
                                    + campusGraph[j][k];
                        }
                    }
                }
            }
        }

        boolean negativeCycle = false;

        for(j=0;j<n;j++)
        {
            for(k=0;k<n;k++)
            {
                if(campusGraph[j][k] != 0
                        && distance[j] != 999)
                {
                    if(distance[j]
                            + campusGraph[j][k]
                            < distance[k])
                    {
                        negativeCycle = true;
                    }
                }
            }
        }

        if(negativeCycle)
        {
            System.out.println("Negative Cycle Exists");
        }
        else
        {
            for(i=0;i<n;i++)
            {
                System.out.println(
                        startBuilding +
                        " --> " +
                        i +
                        " = " +
                        distance[i]);
            }
        }
    }
}