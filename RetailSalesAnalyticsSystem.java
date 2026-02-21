import java.util.Scanner;

public class RetailSalesAnalyticsSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("----- MODULE 1: PRODUCT-WISE SALES ANALYSIS -----");
        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        int[] productSales = new int[days];
        int total = 0;
        int maxSale;
        int minSale;

        System.out.println("Enter sales for " + days + " days:");

        for (int i = 0; i < days; i++)
 	{
            productSales[i] = sc.nextInt();
            total += productSales[i];
        }

        maxSale = productSales[0];
        minSale = productSales[0];

        for (int i = 1; i < days; i++) 
	{
            if (productSales[i] > maxSale) 
	    {
                maxSale = productSales[i];
            }

            if (productSales[i] < minSale)
 	    {
                minSale = productSales[i];
            }
        }

        double average = (double) total / days;

        System.out.println("Total Sales  : " + total);
        System.out.println("Average Sales: " + average);
        System.out.println("Highest Sale : " + maxSale);
        System.out.println("Lowest Sale  : " + minSale);
        System.out.println("\n----- MODULE 2: STORE-WISE SALES ANALYSIS -----");
        System.out.print("Enter number of products: ");

        int products = sc.nextInt();
        System.out.print("Enter number of days: ");
        int storeDays = sc.nextInt();
        int[][] storeSales = new int[products][storeDays];
        System.out.println("Enter sales data (Product -> Days):");

        for (int i = 0; i < products; i++)
	{
            System.out.println("Product " + (i + 1) + ":");

            for (int j = 0; j < storeDays; j++) 
	    {
                storeSales[i][j] = sc.nextInt();
            }
        }

        int bestProduct = 0;
        int maxProductTotal = 0;

        System.out.println("\nProduct-wise Total Sales:");

        for (int i = 0; i < products; i++) 
	{
            int productTotal = 0;

            for (int j = 0; j < storeDays; j++) 
	    {
                productTotal += storeSales[i][j];
            }

            System.out.println("Product " + (i + 1) + ": " + productTotal);

            if (productTotal > maxProductTotal) 
	    {
                maxProductTotal = productTotal;
                bestProduct = i;
            }
        }

        System.out.println("Best Selling Product: Product " + (bestProduct + 1));
        System.out.println("\n----- MODULE 3: BRANCH-WISE SALES ANALYSIS -----");
        System.out.print("Enter number of branches: ");

        int branches = sc.nextInt();
        int[][][] branchSales = new int[branches][products][storeDays];
        System.out.println("Enter sales data (Branch -> Product -> Day):");

        for (int b = 0; b < branches; b++)
       {
            System.out.println("Branch " + (b + 1) + ":");

            for (int p = 0; p < products; p++)
	    {
                System.out.println(" Product " + (p + 1) + ":");

                for (int d = 0; d < storeDays; d++) 
		{
                    branchSales[b][p][d] = sc.nextInt();
                }
            }
        }

        int topBranch = 0;
        int maxBranchTotal = 0;

        System.out.println("\nBranch-wise Total Sales:");

        for (int b = 0; b < branches; b++) 
	{
            int branchTotal = 0;

            for (int p = 0; p < products; p++)
           {
                for (int d = 0; d < storeDays; d++)
               {
                    branchTotal += branchSales[b][p][d];
                }
            }

            System.out.println("Branch " + (b + 1) + ": " + branchTotal);

            if (branchTotal > maxBranchTotal) 
	    {
                maxBranchTotal = branchTotal;
                topBranch = b;
            }
        }

        System.out.println("Top Performing Branch: Branch " + (topBranch + 1));
        System.out.println("\n----- RETAIL SALES ANALYTICS COMPLETED -----");
        sc.close();
    }
}