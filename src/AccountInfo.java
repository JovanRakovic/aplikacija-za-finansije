import java.util.ArrayList;

public class AccountInfo {
	private String name;
	private ArrayList<String> categories;
	private ArrayList<TransactionInfo> transactions;
	
	public AccountInfo(String name) {
		this.name = name;
		categories = new ArrayList<String>();
		transactions = new ArrayList<TransactionInfo>();
		
		transactions.add(new TransactionInfo(2026, 11, 15, 1000.0, Currency.DOLAR, Repetition.ONCE, 0, 0, 0, "Gas"));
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
		for(int i = 0; i < transactions.size()+1; i++) {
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
		
		return (TransactionInfo[]) trans.toArray();
	}
	
	public TransactionInfo[]  GetTransactionsForSelectedDay(){
		boolean ind = false;
		ArrayList<TransactionInfo> trans = new ArrayList<TransactionInfo>();
		
		int year 	= CalendarManager.GetYear();
		int month 	= CalendarManager.GetMonth();
		int day		= CalendarManager.GetDay();
		
		for(TransactionInfo t : transactions) {
			if(t.year == year && t.month == month && t.day == day) {
				ind = true;
				trans.add(t);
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
}
