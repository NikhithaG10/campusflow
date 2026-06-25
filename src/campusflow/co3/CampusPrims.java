package campusflow.co3;

import java.util.Scanner;

public class CampusPrims
{
    public static void run()
    {
        int n,i,j;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Buildings:");
        n = s.nextInt();

        int campusGraph[][] = new int[n][n];

        System.out.println("Enter Cost Matrix:");

        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
                campusGraph[i][j] = s.nextInt();
            }
        }

        boolean visited[] = new boolean[n];

        visited[0] = true;

        int minimumCost = 0;
        int edges = 0;

        System.out.println("Selected Network Connections:");

        while(edges < n-1)
        {
            int min = 999;
            int source = -1;
            int destination = -1;

            for(i=0;i<n;i++)
            {
                if(visited[i])
                {
                    for(j=0;j<n;j++)
                    {
                        if(!visited[j]
                           && campusGraph[i][j] != 0
                           && campusGraph[i][j] < min)
                        {
                            min = campusGraph[i][j];

                            source = i;
                            destination = j;
                        }
                    }
                }
            }

            visited[destination] = true;

            minimumCost += min;

            edges++;

            System.out.println(
                    source + " --> "
                  + destination + " = "
                  + min);
        }

        System.out.println(
                "Total Network Cost = "
                + minimumCost);
    }
}