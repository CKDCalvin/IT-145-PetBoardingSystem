/*
** 
** IT-145 4-3 Assignment, Project One
** Pet.java 
** 
** Calvin Kugonza
** Southern New Hampshire University
** IT-145-X3344 Found in App Development 23EW3
** Dr. Vivian Lyon
** February 01, 2024
**
*/

public class petClass {

	//private attributes
	private String petType;
	private String petName;
	private int petAge;
	private int dogSpace;
	private int catSpace;
	private int daysStay;
	private double amountDue;
	
	//Constructors
	public petClass() {
		petType = "None";
		petName = "NoName";
		petAge = -1;
		daysStay = -1;
	}
	
	//mutators
	public void setPetType(String catOrDog) {
		petType = catOrDog;
	}
	
	public void setPetName(String petsName) {
		petName = petsName;
	}
	public void setPetAge(int petsAge) {
		petAge = petsAge;
	}
	
	public void setDogSpace(int numOfDogSpace) {
		dogSpace = numOfDogSpace;
	}
	
	public void setCatSpace(int numOfCatSpace) {
		catSpace = numOfCatSpace;
	}
	
	public void setDaysStay(int numOfDaysStay) {
		daysStay = numOfDaysStay;
	}
	
	public void setAmountDue(double totalAmountDue) {
		amountDue = totalAmountDue;
	}
	
	//Access
	public String getPetType() {
		return petType;
	}
	
	public String getPetName() {
		return petName;
	}
	
	public int getPetAge() {
		return petAge;
	}
	
	public int getDogSpace() {
		return dogSpace;
	}
	
	public int getCatSpace() {
		return catSpace;
	}
	
	public int getDaysStay() {
		return daysStay;
	}
	
	public double getAmountDue() {
		return amountDue;
	}
}
