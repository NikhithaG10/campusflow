package campusflow.co6;

import java.util.Scanner;

public class CampusKnapsack
{
    public static void run()
    {
        int n,i,j,temp,budget;

        double ratioTemp;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Number Of Projects:");
        n = s.nextInt();

        int projectBenefit[] = new int[n];
        int projectCost[] = new int[n];

        double ratio[] = new double[n];

        System.out.println("Enter Project Benefits:");

        for(i=0;i<n;i++)
        {
            projectBenefit[i] = s.nextInt();
        }

        System.out.println("Enter Project Costs:");

        for(i=0;i<n;i++)
        {
            projectCost[i] = s.nextInt();
        }

        for(i=0;i<n;i++)
        {
            ratio[i] =
                    (double)projectBenefit[i]
                    / projectCost[i];
        }

        System.out.println("Enter Budget:");

        budget = s.nextInt();

        for(i=0;i<n;i++)
        {
            for(j=0;j<n-i-1;j++)
            {
                if(ratio[j] < ratio[j+1])
                {
                    temp = projectBenefit[j];
                    projectBenefit[j] =
                            projectBenefit[j+1];
                    projectBenefit[j+1] = temp;

                    temp = projectCost[j];
                    projectCost[j] =
                            projectCost[j+1];
                    projectCost[j+1] = temp;

                    ratioTemp = ratio[j];
                    ratio[j] = ratio[j+1];
                    ratio[j+1] = ratioTemp;
                }
            }
        }

        double totalBenefit = 0;

        for(i=0;i<n;i++)
        {
            if(budget >= projectCost[i])
            {
                totalBenefit += projectBenefit[i];
                budget -= projectCost[i];
            }
            else
            {
                totalBenefit +=
                        budget * ratio[i];
                break;
            }
        }

        System.out.println(
                "Maximum Benefit = "
                + totalBenefit);
    }
}