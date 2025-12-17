package ChapterFour.PopulationGrowth;

public class PopulationGrowth {
    public static void main (String [] args){

        int year =1;
        long population = 8_000_000_000L;
        double growthRate = 0.011;



        System.out.printf("%-6s %-25s  %-25s%n" , "Year", "Anticipated Population", "Increased Population");

        while(year <= 75){
            long anticipatedPopulation = (long)(population * (1 + growthRate));
            long increasedPopulation = anticipatedPopulation - population;


            System.out.printf(" %-6d %-25d %-25d%n ", year, population,  increasedPopulation);

            population = anticipatedPopulation;







            year++;

        }

    }
}
