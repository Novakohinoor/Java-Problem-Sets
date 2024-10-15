package ProblemSet_5a;

public class RainfallYear {
private int year;
private double[] rainfallMonths;
public RainfallYear(int year) {
	this.year = year;
	rainfallMonths = new double[12]; //initialized
}
public double calculateMeanRainfall() {
	double output = 0;
	for (int i = 0; i < rainfallMonths.length; i++) {
		output += rainfallMonths[i];
	}
	return output / rainfallMonths.length;
}
public double calculateHighestRainfall() { //linear search for highest value
	double output = 0;
	for (int i = 0; i < rainfallMonths.length; i++) {
		if (rainfallMonths[i] > output) {
		  output = rainfallMonths[i];
		}
}
	return output;
}
public void enterData(double[] rainfall) {
	rainfallMonths = rainfall;
}
public double getRainfallMonth(String month) {
	switch (month) {
	case "JANUARY":
		return rainfallMonths[0];
	case "FEBRUARY":
		return rainfallMonths[1];
	case "MARCH":
		return rainfallMonths[2];
	case "APRIL":
		return rainfallMonths[3];
	case "MAY":
		return rainfallMonths[4];
	case "JUNE":
		return rainfallMonths[5];
	case "JULY":
		return rainfallMonths[6];
	case "AUGUST":
		return rainfallMonths[7];
	case "SEPTEMBER":
		return rainfallMonths[8];
	case "OCTOBER":
		return rainfallMonths[9];
	case "NOVEMBER":
		return rainfallMonths[10];
	case "DECEMBER":
		return rainfallMonths[11];
		default :
		return 0;
	}
}
public int getYear() {
	return year;
}
}
