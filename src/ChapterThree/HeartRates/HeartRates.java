public class HeartRates{

private String firstName;
private String lastName;
private String dateOfBirth;
private int yearOfBirth;
private int monthOfBirth;
private int dayOfBirth; 

public HeartRates( String firstName, String lastName, String dateOfBirth, int yearOfBirth, int montOfBirth, int dayOfBirth){
	this.firstName = firstName;
	this.lastName = lastName;
	this.dateOfBirth = dateOfBirth;
	this.yearOfBirth = yearOfBirth;
	this.monthOfBirth = monthOfBirth;
	this.dayOfBirth = dayOfBirth;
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
}

