public class HealthProfileTest {
	public static void main(String[] args){
	
	HealthProfile healthProfile = new HealthProfile ( "Femi", "Ademola","Male","1/06/1990", 1990, 06 , 1,50,10);
	
	System.out.printf("First Name is %s%n Last Name is %s%n the date of brith is %s%n the maximum heart rate is %d%n Heartrate range is: %f - %f%n Body Mass Index is %f%n", healthProfile.getFirstName(), healthProfile.getLastName(), healthProfile.getDateOfBirth(), healthProfile.maxHeartRate(), healthProfile.lowerTargetHeartRate(),healthProfile.upperTargetHeartRate(), healthProfile.bodyMass());

	

}
}