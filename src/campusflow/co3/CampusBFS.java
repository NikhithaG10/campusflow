package campusflow.co3;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CampusBFS
{
    public static void run()
    {
        int i,j,n,startBuilding;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Buildings:");
        n = s.nextInt();

        int campusGraph[][] = new int[n][n];

        System.out.println("Enter Adjacency Matrix:");

        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
                campusGraph[i][j] = s.nextInt();
            }
        }

        boolean visited[] = new boolean[n];

        System.out.println("Enter Starting Building:");
        startBuilding = s.nextInt();

        visited[startBuilding] = true;

        Queue<Integer> queue = new LinkedList<>();

        queue.add(startBuilding);

        System.out.println("BFS Traversal:");

        while(!queue.isEmpty())
        {
            int building = queue.remove();

            System.out.print(building + " -> ");

            for(i=0;i<n;i++)
            {
                if(!visited[i] &&
                   campusGraph[building][i] != 0)
                {
                    visited[i] = true;

                    queue.add(i);
                }
            }
        }

        System.out.println("END");
    }
}