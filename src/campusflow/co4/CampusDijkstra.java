package campusflow.co4;

import java.util.Scanner;

public class CampusDijkstra
{
    public static void run()
    {
        int n,i,j,startBuilding;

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
        boolean visited[] = new boolean[n];

        for(i=0;i<n;i++)
        {
            distance[i] = 999;
            visited[i] = false;
        }

        System.out.println("Enter Source Building:");
        startBuilding = s.nextInt();

        distance[startBuilding] = 0;

        for(i=0;i<n;i++)
        {
            int min = 999;
            int u = -1;

            for(j=0;j<n;j++)
            {
                if(!visited[j] && distance[j] < min)
                {
                    min = distance[j];
                    u = j;
                }
            }

            visited[u] = true;

            for(j=0;j<n;j++)
            {
                if(!visited[j]
                        && campusGraph[u][j] != 0)
                {
                    if(distance[u] + campusGraph[u][j]
                            < distance[j])
                    {
                        distance[j] =
                                distance[u]
                                + campusGraph[u][j];
                    }
                }
            }
        }

        System.out.println("Shortest Distances");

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