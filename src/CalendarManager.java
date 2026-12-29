import java.util.Calendar;

public class CalendarManager {
	private static Calendar c;
	
	public static void Setup() {
		c = Calendar.getInstance();
	}
	
	public static void SetYearAndMonth(int year, int month) {
		c.set(year, month, 1);
	}
	
	public static void MonthOffset(int amount) {
		c.add(Calendar.MONTH, amount);
	}
	
	public static int GetMonthLength() {
		return c.getActualMaximum(Calendar.DAY_OF_MONTH);
	}
	
	public static int GetFirstDayOfMonth() {
		return c.get(Calendar.DAY_OF_WEEK);
	}
	
	public static int GetYear() {
		return c.get(Calendar.YEAR);
	}
	
	public static int GetMonth() {
		return c.get(Calendar.MONTH);
	}
}
