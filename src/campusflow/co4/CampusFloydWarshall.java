package campusflow.co4;

import java.util.Scanner;

public class CampusFloydWarshall
{
    public static void run()
    {
        int i,j,k,n;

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

        for(k=0;k<n;k++)
        {
            for(i=0;i<n;i++)
            {
                for(j=0;j<n;j++)
                {
                    if(campusGraph[i][k] != 999
                            && campusGraph[k][j] != 999)
                    {
                        if(campusGraph[i][k]
                                + campusGraph[k][j]
                                < campusGraph[i][j])
                        {
                            campusGraph[i][j] =
                                    campusGraph[i][k]
                                    + campusGraph[k][j];
                        }
                    }
                }
            }
        }

        System.out.println("All Building Shortest Paths");

        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
                System.out.print(
                        campusGraph[i][j] + " ");
            }

            System.out.println();
        }
    }
}