package campusflow.co4;

import java.util.Scanner;
import java.util.Stack;

public class CampusTopologicalSort
{
    static int n;
    static int campusGraph[][];
    static boolean visited[];

    static Stack<Integer> stack =
            new Stack<Integer>();

    static void topo(int vertex)
    {
        visited[vertex] = true;

        for(int i=0;i<n;i++)
        {
            if(campusGraph[vertex][i] != 0
                    && !visited[i])
            {
                topo(i);
            }
        }

        stack.push(vertex);
    }

    public static void run()
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Tasks:");
        n = s.nextInt();

        campusGraph = new int[n][n];
        visited = new boolean[n];

        System.out.println("Enter Dependency Matrix:");

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                campusGraph[i][j] = s.nextInt();
            }
        }

        for(int i=0;i<n;i++)
        {
            if(!visited[i])
            {
                topo(i);
            }
        }

        System.out.println("Maintenance Schedule");

        while(!stack.isEmpty())
        {
            System.out.print(
                    stack.pop() + " ");
        }

        System.out.println();
    }
}