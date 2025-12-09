package oops;

public class Raperclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =100; //4 byes 4 * 8 32 bit
		Integer i =new Integer(n);
		System.out.println(i.doubleValue());
		System.out.println(i.MAX_VALUE);
		System.out.println(i.MIN_VALUE);
		
		char ch ='a';
		char ch1 ='8';
		System.out.println(Character.isAlphabetic(ch));
		System.out.println(Character.isDigit(ch1));
		System.out.println(Character.isLetter(ch1));
		
		String x ="##$$@@abdn54";
		int co =0;
		for(char c : x.toCharArray()) {
			if(Character.isAlphabetic(c) || Character.isDigit(c)) { //isLetterOrDigit()
				continue;
			}
			else {
				co++;
			}
			
		}
		System.out.println(co);
		

	}

}
