/*

3.	(a)	A person wants to determine the most expensive computer keyboard and USB drive that can be purchased with a give budget. Given price lists for keyboards and USB drives and a budget, find the cost to buy them. If it is not possible to buy both items, return -1. Example b=60 keyboards = [40,50,60] drives = [5,8,12] The person can buy a keyboards = 50 drives=5 Total=55, or a keyboards = 50 drives=8 Total=58. Write a program to choose the latter as the more expensive option and return 58.
 
	[(CO2)(Apply/IOCQ)]

*/

public class ExpensivePurchase {

    public static void main(String[] args) {

        int budget = 60;

        int keyboards[] = {40, 50, 60};

        int drives[] = {5, 8, 12};

        int maxCost = -1;

        for(int i = 0; i < keyboards.length; i++) {

            for(int j = 0; j < drives.length; j++) {

                int currentCost = keyboards[i] + drives[j];

                // If within budget and higher than current maxCost, update
                if(currentCost <= budget && currentCost > maxCost) {
                    maxCost = currentCost;
                }
            }
        }

        System.out.println(maxCost);
    }
}