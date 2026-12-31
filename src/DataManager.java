import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class DataManager {
	private static String dbPath;
	private static File dbFolder;

	private static ArrayList<AccountInfo> accounts;
	private static File[] listOfFiles;
	private static String currentAcc;
	private static double currentBalance;
	
	public static void Setup() {
		
		dbPath = System.getProperty("user.dir") + File.separator + "db";
		dbFolder = new File(dbPath);
		if(!dbFolder.exists())
			dbFolder.mkdir();
		
		accounts = new ArrayList<AccountInfo>();
		LoadDataFromFiles();
	}
	
	public static void LoadTestData() {
		currentBalance = 1000.5;
		BalanceUpdate();
	}
	
	public static double GetCurrentBalance() {
		return currentBalance;
	}
	
	private static void BalanceUpdate() {
		Updater.Update();
	}

	private static void UpdateFileList() {
		File[] contents = dbFolder.listFiles();
		if(contents != null) {
			byte counter = 0;
			for (int i = 0; i < contents.length; i++)
				if (contents[i].isFile())
						counter++;
			
			listOfFiles = new File[counter];
			for (int i = 0, j = 0; i < contents.length; i++) {
				if (!contents[i].isFile())
						continue;
				
				listOfFiles[j] = contents[i];
				j++;
			}
		}
	}
	
	public static void LoadDataFromFiles() {
		UpdateFileList();
	
		for(int i = 0; i < listOfFiles.length; i++) {
			String temp = listOfFiles[i].getName();
			accounts.add(new AccountInfo(temp.substring(0, temp.length() - 4)));
		}
		
		Updater.Update();
	}
	
	public static String[] GetAccountNames(){
		String accNames[] = new String[accounts.size()];
		for(int i = 0; i < accNames.length; i++) {
			accNames[i] = accounts.get(i).GetName();
		}
		
		return accNames;
	}
	
	public static void CreateAccount(String name) {
		name = name.trim();
		String errorMsgTitle = "Kreiranje naloga";
		if(name == null || name.length() == 0) {
			JOptionPane.showMessageDialog(null, "Morate dati naziv nalogu", errorMsgTitle, JOptionPane.ERROR_MESSAGE);
			return;
		}
		try {
			File f = new File(dbPath + File.separator + name + ".txt");

            if (f.createNewFile()) {
            	UpdateFileList();
            	accounts.add(new AccountInfo(name));
            	Updater.Update();
        	}
            else 
    			JOptionPane.showMessageDialog(null, "Taj nalog vec postoji", errorMsgTitle, JOptionPane.ERROR_MESSAGE); 
            
		}catch(IOException e){
			JOptionPane.showMessageDialog(null, "Problem pri kreiranju naloga: " + e.getMessage(), errorMsgTitle, JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public static void DeleteAccount() {
		if(currentAcc == null)
			return;
		
		File f = new File(dbPath + File.separator + currentAcc + ".txt");
		if(f.exists()) {
			f.delete();
        	UpdateFileList();
        	
        	accounts.remove(GetIndexForCurrentAccount());
        	
        	if(accounts.size() == 0)
        		currentAcc = null;
        	else
        		currentAcc = accounts.get(0).GetName();
			Updater.Update();
		}
		else
			JOptionPane.showMessageDialog(null, "Taj nalog ne postoji", "Brisanje naloga", JOptionPane.ERROR_MESSAGE); 
	}
	
	public void AddTransaction(int y, int m, int d, double a, Currency c, Repetition r, int toY, int toM, int toD, String cat) {
		if(currentAcc == null) {
			JOptionPane.showMessageDialog(null, "Morate napraviti nalog prvo", "Kreiranje tranzakcije", JOptionPane.ERROR_MESSAGE); 
			return;
		}
		
		accounts.get(GetIndexForCurrentAccount()).AddTransaction(y, m, d, a, c, r, toY, toM, toD, cat);;
	}
	
	public void RemoveTransaction(TransactionInfo t) {
		if(currentAcc == null)
			return;
		
		accounts.get(GetIndexForCurrentAccount()).RemoveTransaction(t);
	}
	
	public static void SetCurrentAccount(String name) {
		currentAcc = name;
	}
	
	public static TransactionInfo[] GetTransactionsForSelectedMonth(){
		if(currentAcc == null)
			return null;
		
		return accounts.get(GetIndexForCurrentAccount()).GetTransactionsForSelectedMonth();
	}
	
	public static TransactionInfo[] GetTransactionsForSelectedDay(){
		if(currentAcc == null)
			return null;
		
		return accounts.get(GetIndexForCurrentAccount()).GetTransactionsForSelectedDay();
	}
	
	private static int GetIndexForCurrentAccount() {
		int i;
		for(i = 0; i < accounts.size(); i++)
			if(accounts.get(i).GetName().equals(currentAcc))
				return i;
		return -1;
	}
}

