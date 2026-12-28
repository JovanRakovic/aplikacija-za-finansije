import java.io.File;
import java.io.IOException;

import javax.swing.JOptionPane;

public class DataManager {

	private static BalanceDisplay balanceDisp;
	private static AccountDisplay accDisp;

	private static double currentBalance;
	private static File[] listOfFiles;
	private static String currentAcc;
	
	private static String dbPath;
	private static File dbFolder;
	
	public static void Setup(BalanceDisplay bd, AccountDisplay ad) {
		balanceDisp = bd;
		accDisp = ad;
		
		dbPath = System.getProperty("user.dir") + File.separator + "db";
		dbFolder = new File(dbPath);
		if(!dbFolder.exists())
			dbFolder.mkdir();
		
		BuildAccountList();
	}
	
	public static void LoadTestData() {
		currentBalance = 1000.5;
		BalanceUpdate();
	}
	
	private static void BalanceUpdate() {
		balanceDisp.Update(currentBalance);
	}
	
	public static void BuildAccountList(){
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
			
			String accNames[] = new String[listOfFiles.length];
			for(int i = 0; i < accNames.length; i++) {
				String temp = listOfFiles[i].getName();
				accNames[i] = temp.substring(0, temp.length() - 4);
			}
			
			accDisp.Update(accNames);
		}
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

            if (f.createNewFile()) 
            	BuildAccountList();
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
			BuildAccountList();
		}
		else
			JOptionPane.showMessageDialog(null, "Taj nalog ne postoji", "Brisanje naloga", JOptionPane.ERROR_MESSAGE); 
	}
	
	public static void SetCurrentAccount(String name) {
		currentAcc = name;
	}
}

