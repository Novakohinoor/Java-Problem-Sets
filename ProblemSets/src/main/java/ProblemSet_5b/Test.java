package ProblemSet_5b;


import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String accountNum = "G5555-7878-2245";
		String regex = "G\\d{4}-\\d{4}-\\d{4}";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(accountNum);
	    if(matcher.matches()) {
	      System.out.println("Match found");
	    } else {
	      System.out.println("Match not found");
	    }
	}

}
