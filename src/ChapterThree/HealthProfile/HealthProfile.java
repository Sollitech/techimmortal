public class HealthProfile {
	private String firstName;
	private String lastName;
	private String gender; 
	private String dateOfBirth;
	private int yearOfBirth;
	private int monthOfBirth;
	private int dayOfBirth; 
	private double height;
	private double weight;
	
public HealthProfile (String firstName, String lastName, String gender, String dateOfBirth, int yearOfBirth, int monthOfBirth, int dayOfBirth, double height, double weight){
	this.firstName = firstName;
	this.lastName = lastName;
	this.gender = gender;
	this.dateOfBirth = dateOfBirth;
	this.yearOfBirth = yearOfBirth;
	this.height= height;
	this.weight = weight;

}
public void setFirstName(String firstname){
	this.firstName = firstName;
}
public String getFirstName(){
	return this.firstName;
}

public void setLastName(String lastname){
	this.lastName = lastName;
}
public String getLastName(){
	return this.lastName;
}

public void setGender(String gender){
	this.gender = gender;
}
public String getGender(){
	return this.gender;
}


public void setDateOfBirth(String dateOfBirth){
	this.dateOfBirth = dateOfBirth;
}
public String getDateOfBirth(){
	return this.dateOfBirth;
}

public void setYearOfBirth(int yearOfBirth){
	this.yearOfBirth = yearOfBirth;
}
public int setYearOfBirth(){
	return this.yearOfBirth;
}

public void setMonthOfBirth(int monthOfBirth){
	this.monthOfBirth = monthOfBirth;
}
public int setMonthOfBirth(){
	return this.monthOfBirth;
}
public void setDayOfBirth(int dayOfBirth){
	this.dayOfBirth = dayOfBirth;
}
public int getDayOfBirth(){
	return this.dayOfBirth;
}


public void setHeight(double height){
	this.height = height;
}
public double getHeight(){
	return this.height;
}

public void setWeight(double weight){
	this.height = weight;
}
public double getWeight(){
	return this.weight;
}
public int personAge(){
return 2025 - yearOfBirth;
}

public int maxHeartRate(){
	return 220 - personAge();
}

public double upperTargetHeartRate()
{
	return maxHeartRate() * 0.85;
}
public double lowerTargetHeartRate(){
return maxHeartRate() * 0.5;
}

public double bodyMass(){
	return (weight * 703)/height*height;
}



	
}