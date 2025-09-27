

public class HeartRatesTest {
	public static void main(String[] args){
	
	HeartRates heartrates = new HeartRates( "Fola", "Odunsi","1/06/1990", 1990, 06 , 1);
	
	System.out.printf("First Name is %s%n Last Name is %s%n the date of brith is %s%n the maximum heart rate is %d%n Heartrate range is: %f - %f%n", heartrates.getFirstName(), heartrates.getLastName(), heartrates.getDateOfBirth(), heartrates.maxHeartRate(), heartrates.lowerTargetHeartRate(), heartrates.upperTargetHeartRate());

	

}
}