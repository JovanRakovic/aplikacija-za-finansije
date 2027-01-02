import java.util.ArrayList;

public class AccountInfo {
	private String name;
	private ArrayList<String> categories;
	private ArrayList<TransactionInfo> transactions;
	
	public AccountInfo(String name) {
		this.name = name;
		categories = new ArrayList<String>();
		transactions = new ArrayList<TransactionInfo>();
		
		categories.add("Namirnice");
		categories.add("Kirija");
		categories.add("Struja");
		categories.add("Pet Rock");
	}
	
	public String GetName() {
		return name;
	}
	
	public void AddTransaction(int y, int m, int d, double a, Currency c, Repetition r, int toY, int toM, int toD, String cat) {
		TransactionInfo transaction = new TransactionInfo(y, m, d, a, c, r, toY, toM, toD, cat);
		if(transactions.size() == 0) {
			transactions.add(transaction);
			return;
		}
		
		int j = -1;
		for(int i = 0; i < transactions.size(); i++) {
			TransactionInfo temp = transactions.get(i);
			if(   temp.year == y && temp.month == m && temp.day >= d
			   || temp.year == y && temp.month > m
			   || temp.year >= y){
				j = i;
				break;
			}
		}
		
		if(j == -1)
			j = transactions.size()-1;
		
		transactions.add(j, transaction);
	}
	
	public TransactionInfo[] GetTransactionsForSelectedMonth(){
		boolean ind = false;
		ArrayList<TransactionInfo> trans = new ArrayList<TransactionInfo>();
		
		int year 	= CalendarManager.GetYear();
		int month 	= CalendarManager.GetMonth();
		
		for(TransactionInfo t : transactions) {
			if(t.year == year && t.month == month) {
				ind = true;
				trans.add(t);
			}
			else if(ind)
				break;
		}
		
		TransactionInfo[] t = new TransactionInfo[trans.size()];
		t = trans.toArray(t);
		return t;
	}
	
	public TransactionInfo[]  GetTransactionsForSelectedDay(){
		boolean ind = false;
		ArrayList<TransactionInfo> trans = new ArrayList<TransactionInfo>();
		
		int year 	= CalendarManager.GetYear();
		int month 	= CalendarManager.GetMonth();
		int day		= CalendarManager.GetDay();
		
		for(TransactionInfo t : transactions) {
			if(     t.year == year && t.month == month && t.day == day
				|| t.repetition != Repetition.ONCE 
				&& (t.year < year || t.year == year && (t.month < month || t.month == month && t.day < day))
				&& (t.toYear > year || t.toYear == year && (t.toMonth > month || t.toMonth == month && t.toDay >= day))) {
				switch(t.repetition) {
					case ONCE:
						ind = true;
						trans.add(t);
						break;
					case DAILY:
						trans.add(t);
						break;
					case WEEKLY:
						if(CalendarManager.GetDayOfCurrentWeek() == CalendarManager.GetDayOfWeekFromDate(t.year, t.month, t.day)) 
							trans.add(t);
						break;
					case MONTHLY:
						if(day == ((t.day > CalendarManager.GetMonthLength())? CalendarManager.GetMonthLength() : t.day))
							trans.add(t);
						break;
					case YEARLY:
						if(month == t.month && day == ((t.day > CalendarManager.GetMonthLength())? CalendarManager.GetMonthLength() : t.day))
							trans.add(t);
						break;
				}
			}
			else if(ind)
				break;
		}
		
		TransactionInfo[] toReturn = new TransactionInfo[trans.size()];
		toReturn = trans.toArray(toReturn);
		
		return toReturn;
	}
	
	public void RemoveTransaction(TransactionInfo t) {
		transactions.remove(t);
	}
	
	public void AddCategory(String cat) {
		categories.add(cat);
	}
	
	public void RemoveCategory(String cat) {
		categories.remove(cat);
	}
	
	public String[] GetCategories() {
		if(categories.size() == 0)
			return null;
		
		String cats[] = new String[categories.size()];
		cats = categories.toArray(cats);
		return cats;
	}
}
