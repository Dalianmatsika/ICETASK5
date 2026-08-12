public class HomeMakeover{

    public static void main(String[] args) {
        // Single-dimensional array for months
        String[] months = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN"};

        // Two-dimensional array for makeover counts: [Months][Bathrooms, Kitchens, Garden]
        int[][] makeovers = {
                {8, 2, 5}, // JAN
                {7, 4, 5}, // FEB
                {5, 5, 2}, // MAR
                {2, 2, 3}, // APR
                {7, 7, 9}, // MAY
                {7, 8, 5}  // JUN
        };

        // Header decoration
        System.out.println("------------------------------------------------------------");
        System.out.println("HOME MAKEOVER REPORT");
        System.out.println("------------------------------------------------------------");

        // Column headers formatted with print widths
        System.out.printf("%-12s%-16s%-16s%-16s%n", "", "Bathrooms", "Kitchens", "Garden");

        // Display monthly detailed makeover data
        for (int i = 0; i < months.length; i++) {
            System.out.printf("%-12s%-16d%-16d%-16d%n",
                    months[i],
                    makeovers[i][0],
                    makeovers[i][1],
                    makeovers[i][2]);
        }

        // Section break
        System.out.println("------------------------------------------------------------");
        System.out.println("MONTHLY TOTALS");
        System.out.println("------------------------------------------------------------");

        // Calculate and display monthly totals with star condition
        for (int i = 0; i < months.length; i++) {
            int monthlyTotal = 0;

            // Sum values across columns for the current month
            for (int j = 0; j < makeovers[i].length; j++) {
                monthlyTotal += makeovers[i][j];
            }

            // Determine if stars should be printed
            String stars = (monthlyTotal >= 15) ? "***" : "";

            System.out.printf("%-12s%-8d%s%n", months[i], monthlyTotal, stars);
        }

        System.out.println("------------------------------------------------------------");
    }
}