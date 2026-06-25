package campusflow.co3;

import java.util.Scanner;
import java.util.Stack;

public class CampusDFS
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

        Stack<Integer> stack = new Stack<>();

        stack.push(startBuilding);

        visited[startBuilding] = true;

        System.out.println("DFS Traversal:");

        while(!stack.isEmpty())
        {
            int building = stack.pop();

            System.out.print(building + " -> ");

            for(i=n-1;i>=0;i--)
            {
                if(!visited[i] &&
                   campusGraph[building][i] != 0)
                {
                    visited[i] = true;

                    stack.push(i);
                }
            }
        }

        System.out.println("END");
    }
}