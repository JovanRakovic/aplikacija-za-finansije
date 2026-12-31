public class TransactionInfo{
	public int year, month, day, toYear, toMonth, toDay;
	public double 		amount;
	public Currency 	currency;
	public Repetition 	repetition;
	public String 		category;
	
	public TransactionInfo(int y, int m, int d, double a, Currency c, Repetition r, int toY, int toM, int toD, String cat) {
		year 	 	= y;
		month 	 	= m;
		day 	 	= d;
		amount 		= a;
		currency 	= c;
		repetition 	= r;
		toYear 		= toY;
		toMonth		= toM;
		toDay		= toD;
		category 	= cat;
	}
}